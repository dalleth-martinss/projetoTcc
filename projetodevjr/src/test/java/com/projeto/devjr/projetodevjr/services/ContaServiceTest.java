package com.projeto.devjr.projetodevjr.services;

import com.projeto.devjr.projetodevjr.api.request.ContaRequest;
import com.projeto.devjr.projetodevjr.api.request.ContaStatusRequest;
import com.projeto.devjr.projetodevjr.api.response.ContaResponse;
import com.projeto.devjr.projetodevjr.api.response.UserResponse;
import com.projeto.devjr.projetodevjr.enums.StatusConta;
import com.projeto.devjr.projetodevjr.enums.TipoConta;
import com.projeto.devjr.projetodevjr.exception.NotFoundException;
import com.projeto.devjr.projetodevjr.mapper.ContaMapper;
import com.projeto.devjr.projetodevjr.model.ContaEntity;
import com.projeto.devjr.projetodevjr.model.UserEntity;
import com.projeto.devjr.projetodevjr.repository.ContaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContaServiceTest {

    @Mock
    private ContaRepository contaRepository;


    @Mock
    private UserService userService;
    @Mock
    private ContaMapper contaMapper = new ContaMapper();

    @InjectMocks
    private ContaService contaService;


    private ContaEntity contaEntity1;
    private ContaEntity contaEntity2;
    private List<ContaEntity> contasLista;

    private LocalDateTime dataFixa;

    @BeforeEach
    void setUp() {
        dataFixa = LocalDateTime.of(2024, 1, 15, 10, 30, 0);
        contaEntity1 = ContaEntity.builder()
                .id("1")
                .numeroConta("123456789")
                .agencia("0001")
                .dataCriacao(dataFixa)
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .usuarioId("111")
                .build();

        contaEntity2 = ContaEntity.builder()
                .id("2")
                .numeroConta("123336789")
                .agencia("0001")
                .dataCriacao(dataFixa)
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .usuarioId("222")
                .build();
        contasLista = List.of(contaEntity1, contaEntity2);


    }


    @Test
    void shouldReturnContaListWhenFindAll() {
        when(contaRepository.findAll()).thenReturn(contasLista);

        List<ContaResponse> contas = contaService.getAllContas();

        Assertions.assertEquals(2, contas.size());
        Assertions.assertEquals("123456789", contas.get(0).getNumeroConta());
        Assertions.assertEquals("0001", contas.get(0).getAgencia());
        Assertions.assertEquals("111", contas.get(0).getUsuarioId());
        Assertions.assertEquals(TipoConta.CONTA_CORRENTE, contas.get(0).getTipoConta());
        assertNotNull(contas.get(0).getId());
        assertNotNull(contas.get(1).getId());

        verify(contaRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnContaByIdWhenFindById() {

        when(contaRepository.findById("1")).thenReturn(java.util.Optional.of(contaEntity1));

        ContaEntity conta = contaService.getContaById("1");

        assertNotNull(conta);
        Assertions.assertEquals("123456789", conta.getNumeroConta());
        Assertions.assertEquals("0001", conta.getAgencia());
        Assertions.assertEquals("111", conta.getUsuarioId());
        Assertions.assertEquals(TipoConta.CONTA_CORRENTE, conta.getTipoConta());
        assertNotNull(conta.getId());

        verify(contaRepository, times(1)).findById("1");

    }

    @Test
    void shouldDeleteContaWhenContaExist() {

        contaService.deleteConta("1");
        verify(contaRepository, times(1)).deleteById("1");
    }

    @Test
    void shouldgetDadosGeraisContasByConta() {
        when(contaRepository.findById("1")).thenReturn(Optional.of(contaEntity1));
        contaService.getDadosGeraisContasByConta("1");
        verify(contaRepository, times(1)).findById("1");

    }

    @Test
    void shouldUpdateStatusContaWhenContaExist() {

        String contaId = "1";
        ContaStatusRequest request = new ContaStatusRequest(StatusConta.INATIVA);

        when(contaRepository.findById(contaId)).thenReturn(Optional.of(contaEntity1));

        ContaEntity contaAtualizada = ContaEntity.builder()
                .id("1")
                .numeroConta("123456789")
                .agencia("0001")
                .dataCriacao(dataFixa)
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .usuarioId("111")
                .statusConta(StatusConta.INATIVA)
                .build();

        when(contaRepository.save(any(ContaEntity.class))).thenReturn(contaAtualizada);


        ContaResponse response = contaService.updateStatusConta(request, contaId);


        assertThat(response).isNotNull();
        assertThat(response.getStatusConta()).isEqualTo(StatusConta.INATIVA);

        verify(contaRepository).findById(contaId);
        verify(contaRepository).save(any(ContaEntity.class));

    }

    @Test
    void shouldSaveContaWithCorrectStatusWhenUpdating() {

        String contaId = "1";
        ContaStatusRequest request = new ContaStatusRequest(StatusConta.PENDENTE);

        when(contaRepository.findById(contaId)).thenReturn(Optional.of(contaEntity1));
        when(contaRepository.save(any(ContaEntity.class))).thenReturn(contaEntity1);

        contaService.updateStatusConta(request, contaId);

        ArgumentCaptor<ContaEntity> contaCaptor = ArgumentCaptor.forClass(ContaEntity.class);
        verify(contaRepository).save(contaCaptor.capture());

        ContaEntity contaSalva = contaCaptor.getValue();
        assertThat(contaSalva.getStatusConta()).isEqualTo(StatusConta.PENDENTE);
        assertThat(contaSalva.getId()).isEqualTo("1");
    }

    @Test
    void shouldUpdateStatusToEncerradaWhenContaIsAtiva() {

        String contaId = "1";
        ContaStatusRequest request = new ContaStatusRequest(StatusConta.ENCERRADA);

        when(contaRepository.findById(contaId)).thenReturn(Optional.of(contaEntity1));

        ContaEntity contaEncerrada = ContaEntity.builder()
                .id("1")
                .numeroConta("123456789")
                .agencia("0001")
                .dataCriacao(dataFixa)
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .usuarioId("111")
                .statusConta(StatusConta.ENCERRADA)
                .build();

        when(contaRepository.save(any(ContaEntity.class))).thenReturn(contaEncerrada);

        ContaResponse response = contaService.updateStatusConta(request, contaId);

        assertThat(response).isNotNull();
        assertThat(response.getStatusConta()).isEqualTo(StatusConta.ENCERRADA);

        verify(contaRepository).save(any(ContaEntity.class));
    }

    @Test
    void shouldThrowExceptionWhenUpdatingStatusContaNotFound() {
        String contaId = "1";

        ContaStatusRequest request = new ContaStatusRequest(StatusConta.ENCERRADA);

        when(contaRepository.findById(contaId)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> contaService.updateStatusConta(request, contaId));

        verify(contaRepository, times(1)).findById(contaId);
        verify(contaRepository, times(0)).save(any(ContaEntity.class));


    }

    @Test
    void shouldCreateContaWhenUserElegivel() {
        ContaRequest contaRequest = ContaRequest.builder()
                .usuarioId("333")
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .build();
        ContaEntity contaEntity = ContaEntity.builder()
                .id("1")
                .usuarioId("333")
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .dataCriacao(dataFixa)
                .numeroConta("123456")
                .agencia("0001")
                .statusConta(StatusConta.ATIVA)
                .build();
        UserResponse userResponse = UserResponse.builder()
                .id("333")
                .birthDate(LocalDate.now().minusYears(19))
                .build();

        Mockito.when(userService.userById("333")).thenReturn(userResponse);
        Mockito.when(contaRepository.findContaEntityByUsuarioId("333")).thenReturn(List.of());
        Mockito.when(contaRepository.save(any())).thenReturn(contaEntity);

        var result = contaService.createConta(contaRequest);


        Assertions.assertNotNull(result);
        Assertions.assertEquals(contaRequest.getUsuarioId(), result.getUsuarioId());
        Assertions.assertEquals(StatusConta.ATIVA, result.getStatusConta());

        Mockito.verify(userService, times(1)).userById(anyString());
        Mockito.verify(contaRepository, times(1)).findContaEntityByUsuarioId(anyString());
        Mockito.verify(contaRepository, times(1)).save(any());
    }

    @Test
    void shouldThrowsExceptionWhenUserNotExist(){

        ContaRequest contaRequest = ContaRequest.builder()
                .usuarioId("444")
                .tipoConta(TipoConta.CONTA_CORRENTE)
                .build();

        Mockito.when(userService.userById("444")).thenThrow(new NotFoundException("Usuário não encontrado"));
        Assertions.assertThrows(NotFoundException.class, () -> contaService.createConta(contaRequest));

        Mockito.verify(userService, times(1)).userById("444");

    }
}

