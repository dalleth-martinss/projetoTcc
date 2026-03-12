package com.projeto.devjr.projetodevjr.repository;

import com.projeto.devjr.projetodevjr.api.request.ExtratoCriteriaRequest;
import com.projeto.devjr.projetodevjr.model.TransacaoEntity;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


@Slf4j
@Component
public class TransacaoRepositoryCustomImpl implements TransacaoRepositoryCustom {

    private final MongoTemplate mongoTemplate;

    public TransacaoRepositoryCustomImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public BigDecimal calcularSaldoAtual(String contaId) {
        log.info("Calculando saldo atual para conta [{}]", contaId);

        try {
            Aggregation aggregation = Aggregation.newAggregation(
                    Aggregation.match(Criteria.where("contaId").is(contaId)),
                    Aggregation.group("contaId")
                            .sum(ConditionalOperators.when(ComparisonOperators.Eq.valueOf("$tipoTransacao").equalToValue("DEPOSITO"))
                                .then(ConvertOperators.ToDecimal.toDecimal("$valorTransacao"))
                                .otherwise(
                                    ArithmeticOperators.Multiply.valueOf(
                                    ConvertOperators.ToDecimal.toDecimal("$valorTransacao")
                                    ).multiplyBy(-1))
                            ).as("saldoAtual")
            );

            AggregationResults<Document> results = mongoTemplate.aggregate(
                    aggregation, "transacoes", Document.class);

            Document result = results.getUniqueMappedResult();

            if (result == null) {
                log.warn("Nenhuma transação encontrada para conta [{}], retornando saldo zero.", contaId);
                return BigDecimal.ZERO;
            }

            Number saldoCalculado = (Number) result.get("saldoAtual");

            BigDecimal saldo = saldoCalculado != null ?
                    new BigDecimal(saldoCalculado.toString()) : BigDecimal.ZERO;

            log.info("Saldo atual calculado para conta [{}]: [{}]", contaId, saldo);

            return saldo;

        } catch (Exception e) {
            log.error("Erro ao calcular saldo para conta [{}]: {}", contaId, e.getMessage(), e);
            return BigDecimal.ZERO;
        }
    }

    @Override
    public List<TransacaoEntity> findByCriteria(String contaId, ExtratoCriteriaRequest extratoCriteriaRequest) {

        Sort.Direction direction = getSortDirection(extratoCriteriaRequest.getOrdem());

        Criteria criteria = buildCriteria(contaId, extratoCriteriaRequest);
        Query query = Query.query(criteria).with(Sort.by(direction, "dataTransacao"));

        return mongoTemplate.find(query, TransacaoEntity.class);
    }

    private Sort.Direction getSortDirection(String direction) {
        return "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
    }

    private Criteria buildCriteria(String contaId, ExtratoCriteriaRequest extratoCriteriaRequest) {
        List<Criteria> criterios = new ArrayList<>();

        criterios.add(Criteria.where("contaId").is(contaId));

        LocalDate dataInicio = extratoCriteriaRequest.getDataInicio();
        LocalDate dataFim = extratoCriteriaRequest.getDataFim();

        if (dataInicio != null || dataFim != null) {
            Criteria dataCriteria = Criteria.where("dataTransacao");

            if (dataInicio != null) {
                dataCriteria = dataCriteria.gte(dataInicio.atStartOfDay());
            }

            if (dataFim != null) {
                dataCriteria = dataCriteria.lte(dataFim.atTime(LocalTime.MAX));
            }

            criterios.add(dataCriteria);
        }

        if (extratoCriteriaRequest.getTipoTransacao() != null) {
            criterios.add(Criteria.where("tipoTransacao").is(extratoCriteriaRequest.getTipoTransacao()));
        }

        return new Criteria().andOperator(criterios.toArray(new Criteria[0]));
    }

}

