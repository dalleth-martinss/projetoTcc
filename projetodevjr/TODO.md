# Sistema Bancário - Conta Corrente

## Entity User
- id : String;
- name : String;
- email : String;
- phone : String;
- cpf : String;
- gender : String;
- birthDate : LocalDate;

## Entity Conta
- user_id: Long (FK para usuário);
- numero_conta: String (único);
- data_criacao: LocalDateTime;
- status: StatusConta (ATIVA, INATIVA);
- situacao_conta: SituacaoConta (LIBERADA, BLOQUEADA);


## Entity Transacao

- id: Long (PK);
- conta_id: Long (FK para conta);
- tipo_transacao: TipoTransacao;
- valor_transacao: BigDecimal;
- descricao: String;
- data_transacao: LocalDateTime;
- saldo_anterior: BigDecimal;
- saldo_posterior: BigDecimal;
- conta_origem_id: Long (nullable - para transferências);
- conta_destino_id: Long (nullable - para transferências);

## Enums

- TipoTransferencia (DEPOSITO, SAQUE, TRANSFERENCIA);
- StatusConta (ATIVA, INATIVA);
- SituacaoConta (LIBERADA, BLOQUEADA);

## Funcionalidades Essenciais

1. Gestão de contas

- Criar user: Cadastro de novo user;
- Consultar user: Buscar dados pelo user por ID;
- Consultar user: Buscar todos os users;
- Altera os dados do user: Busca por ID e faz as alterações;
- Deletar user : Busca o user pelo ID e exclui;

2. Gestão de Contas
 
- Criar conta: Cadastro de nova conta para usuário maior de idade;
- Consultar conta: Buscar dados da conta por ID;
- Alterar status: Ativar/Inativar conta;
- Alterar situação: Liberar/Bloquear conta;
- Encerrar conta: Finalizar conta (saldo deve ser zero);

3. Operações Financeiras

- Depositar: Adicionar valor ao saldo da conta;
- Sacar: Retirar valor do saldo (verificar disponibilidade);
- Transferir: Mover valor entre contas do sistema;
- Consultar saldo: Verificar saldo atual da conta;

## Regras de Negócio

Validações de Conta

- ✅ Usuário deve ser maior de idade (18+ anos);
- ✅ Usuário pode ter apenas uma conta ATIVA por vez;
- ✅ Nova conta só pode ser criada após encerramento da anterior;
- ✅ Conta inativa não pode realizar operações financeiras;
- ✅ Conta bloqueada não pode realizar operações financeiras;

## Validações de Transações

- ✅ Saque: Verificar saldo suficiente;
- ✅ Transferência: Verificar saldo suficiente na conta origem;
- ✅ Transferência: Conta destino deve existir e estar ativa;
- ✅ Valores devem ser positivos e maiores que zero;
- ✅ Registrar saldo anterior e posterior em cada transação;

## Validações de Dados

- ✅ CPF deve ser único no sistema;
- ✅ Número da conta deve ser único;
- ✅ Email deve ter formato válido;
- ✅ Campos obrigatórios não podem ser nulos/vazios;

## Endpoints da API
Gestão de Usuários;

- POST   /api/users;
- GET    /api/users;
- GET    /api/users{id};        
- PUT    /api/users/{id};
- DELETE /api/users/{id};


Gestão de Contas

- POST   /contas    
- GET    /contas
- GET    /contas/{id}           
- GET    /contas/{id}/saldo     
- PATCH  /contas/{id}/status    
- PATCH  /contas/{id}/situacao  
- DELETE /contas/{id}           

## Operações Financeiras
- POST   /contas/{id}/deposito    
- POST   /contas/{id}/deposito       
- POST   /transferencias           

