package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.ContaRequest;
import com.projeto.devjr.projetodevjr.api.request.ContaStatusRequest;
import com.projeto.devjr.projetodevjr.api.response.ContaResponse;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.enums.StatusConta;
import com.projeto.devjr.projetodevjr.exception.NotFoundException;
import com.projeto.devjr.projetodevjr.exception.StatusNotFoundException;
import com.projeto.devjr.projetodevjr.mapper.ContaMapper;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.repository.ContaRepository;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ContaService {
    private final ContaRepository contaRepository;
    private final UserService userService;

    public ContaService(ContaRepository contaRepository, UserService userService) {
        this.contaRepository = contaRepository;
        this.userService = userService;
    }

    public List<ContaResponse> getAllContas() {

        log.info("Buscando todas as contas");

        List<ContaEntity> contas = contaRepository.findAll();

        return contas.stream()
                .map(ContaMapper::toContaResponse)
                .toList();
    }

    public ContaEntity getContaById(String id) {
        log.info("Buscando conta por Id: " + id);
        return contaRepository.findById(id).orElseThrow(() -> new NotFoundException(id));

    }

    public void deleteConta(String id) {

        log.info("Iniciando busca de conta para excluir");

        contaRepository.deleteById(id);
        log.info("Conta do id {} excluida com sucesso", id);
    }

    public ContaResponse getDadosGeraisContasByConta(String id) {
        log.info("Iniciando busca de dados gerais da conta pelo Id: {} ", id);
        var conta = getContaById(id);
        return ContaMapper.toContaResponse(conta);
    }

    public ContaResponse updateStatusConta(ContaStatusRequest contaStatusRequest, String id) {
        log.info("Iniciando atualização do statusConta");
        ContaEntity conta = getContaById(id);
        if (isPossuiContaEncerrada(List.of(conta))) {
            throw new StatusNotFoundException(conta.getNumeroConta(), conta.getNumeroConta());
        }
        conta.setStatusConta(contaStatusRequest.getStatusConta());
        ContaEntity savedStatusConta = contaRepository.save(conta);
        log.info("Atualização do status da conta {} realizado com sucesso.", conta.getNumeroConta());
        return ContaMapper.toContaResponse(savedStatusConta);

    }

    public ContaResponse createConta(ContaRequest contaRequest) {
        log.info("Iniciando criação de conta");
        validarElegibilidadeAberturaConta(contaRequest);
        ContaEntity conta = ContaMapper.toContaRequest(contaRequest);
        ContaEntity contaSalva = contaRepository.save(conta);
        log.info("Conta [{}] criada com sucesso.", contaRequest);
        return ContaMapper.toContaResponse(contaSalva);
    }

    protected void validarElegibilidadeAberturaConta(ContaRequest contaRequest) {
        String id = contaRequest.getUsuarioId();
        validaRequestPossuiUsuarioId(id);
        validaIdadeUsuario(id);
        var contas = getContasDoUsuario(id);
        boolean usuarioPossuiOutrasContas = verificaExistenciaConta(contas);
        if (usuarioPossuiOutrasContas) {
            validarPossibilidadeDeAberturaDeNovaConta(contas);
        }
    }

    private void validaIdadeUsuario(String usuarioId) {
        UserResponse user = userService.userById(usuarioId);
        LocalDate dataAtual = LocalDate.now();
        LocalDate dataNascimento = user.getBirthDate();

        int idade = Period.between(dataNascimento, dataAtual).getYears();

        if (idade < 18) {
            throw new ValidationException("Usuário deve ter mais que 18 anos de idade.");
        }
    }

    protected void validaRequestPossuiUsuarioId(String id) {

        if (id == null || id.isEmpty()) {
            throw new ValidationException("ID do usuário é obrigatório para criar uma conta");
        }
    }

    public boolean verificaExistenciaConta(List<ContaEntity> listasContas) {
        return !listasContas.isEmpty();
    }

    protected void validarPossibilidadeDeAberturaDeNovaConta(List<ContaEntity> listContasAnteriores) {

        boolean possuiConta = isPossuiContaAberta(listContasAnteriores);

        if (possuiConta) {
            throw new ValidationException("Usuario já possui conta Ativa, não é possivel abrir uma nova conta.");
        }
    }

    public List<ContaEntity> getContasDoUsuario(String usuarioId) {
        return contaRepository.findContaEntityByUsuarioId(usuarioId);

    }

    protected boolean isPossuiContaEncerrada(List<ContaEntity> contasAnteriores) {
        return contasAnteriores.stream()
                .anyMatch(conta -> StatusConta.ENCERRADA.equals(conta.getStatusConta()));
    }

    protected static boolean isPossuiContaAberta(List<ContaEntity> contasAnteriores) {
        return contasAnteriores.stream()
                .anyMatch(conta -> StatusConta.ENCERRADA != conta.getStatusConta());
    }

    public ContaEntity getContaByNumeroConta(String numeroConta) {
        log.info("Buscando conta com número: {}", numeroConta);

        ContaEntity conta = contaRepository.findContaEntityByNumeroConta(numeroConta);

        if (conta == null) {
            log.warn("Conta não encontrada para o número: {}", numeroConta);
            throw new NotFoundException("Conta não encontrada");
        }

        log.info("Conta encontrada: {}", numeroConta);

        return conta;
    }

    public ContaEntity buscarContaValida(String numeroConta) {
        ContaEntity conta = getContaByNumeroConta(numeroConta);

        return Optional.of(conta).filter(conta1 -> StatusConta.ATIVA.equals(conta1.getStatusConta()))
                .orElseThrow(() -> new StatusNotFoundException(numeroConta, conta.getStatusConta().name()));
    }

}
