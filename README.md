# Sistema de Cálculo Matemático Distribuído com Kafka

Sistema distribuído de processamento de operações matemáticas utilizando Apache Kafka como middleware de mensageria. O projeto demonstra uma arquitetura producer-consumer com cluster Kafka de 3 brokers, processamento paralelo de mensagens e monitoramento via Kafka UI.

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 21** - Linguagem de programação
- **Spring Boot 3.5.8** - Framework de aplicação
- **Spring Kafka** - Integração com Apache Kafka
- **Maven** - Gerenciador de dependências

### Infraestrutura
- **Apache Kafka 7.5.0** - Plataforma de streaming distribuído
- **Apache Zookeeper** - Coordenação do cluster Kafka
- **Kafbat UI** - Interface web para monitoramento do Kafka
- **Docker & Docker Compose** - Containerização e orquestração

### Configurações do Cluster
- **3 Brokers Kafka** (kafka1, kafka2, kafka3)
- **Fator de Replicação**: 2
- **Número de Partições**: 5
- **Auto Leader Rebalance**: Habilitado

## 📨 Estrutura de Mensagens

### Entidade: MathCalculation

A entidade que trafega pelo Kafka é um Java Record simples:

```java
public record MathCalculation(
    double number1,      // Primeiro número da operação
    double number2,      // Segundo número da operação
    String operation     // Operação: "+", "-", "*", "/"
) {}
```

### Producer - Entrada de Dados

**Módulo**: `producer`  
**Porta**: 8080  
**Tópico Kafka**: `math-topic`

O producer gera automaticamente operações matemáticas aleatórias ao iniciar:

**Exemplo de mensagem produzida:**
```json
{
  "number1": 45.3287,
  "number2": 78.9124,
  "operation": "+"
}
```

**Operações suportadas:**
- `+` - Adição
- `-` - Subtração
- `*` - Multiplicação
- `/` - Divisão

**Características:**
- Serialização: JSON (JsonSerializer)
- Chave: UUID aleatório
- Timeout: 5000ms para confirmação

### Consumers - Processamento

Os consumers processam as mensagens do tópico `math-topic` de forma paralela.

#### Consumer 1
**Porta**: 8081  
**Group ID**: `consumer1-group`

#### Consumer 2
**Porta**: 8082  
**Group ID**: `consumer2-group`

**Características dos Consumers:**
- Deserialização: JSON (JsonDeserializer)
- Auto-offset-reset: `earliest`
- Retry Policy com backoff exponencial:
  - Delay inicial: 15 segundos
  - Multiplicador: 2.0
  - Delay máximo: 54 segundos

**Exemplo de saída processada:**
```
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
Consumer 1 - Key: 3f8a9c2d-4b5e-6a7c-8d9e-0f1a2b3c4d5e
RESULT: 45.32870 + 78.91240 = 124.24110
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
```

## 🔧 Como Rodar o Projeto

### Pré-requisitos

- Git
- Docker
- Docker Compose
- 8GB de RAM disponível (recomendado)

### Passo 1: Clonar o Repositório

```bash
git clone https://github.com/chat-projeto-final/modulo4
cd modulo4
```

### Passo 2: Iniciar a Aplicação

Execute o comando abaixo para construir as imagens Docker e iniciar todos os serviços:

```bash
docker compose up --build
```

Este comando irá:
1. ✅ Construir as imagens do producer, consumer1 e consumer2
2. ✅ Baixar as imagens do Kafka, Zookeeper e Kafka UI
3. ✅ Iniciar o cluster Kafka (3 brokers)
4. ✅ Criar o tópico `math-topic` com 5 partições e replicação 2
5. ✅ Iniciar o producer que gerará operações matemáticas
6. ✅ Iniciar os consumers que processarão as mensagens

### Passo 3: Verificar os Logs

#### Logs do Consumer 1

```bash
docker logs -f consumer1
```

**Saída esperada:**
```
Starting Consumer1Application...
Kafka consumer started successfully
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
Consumer 1 - Key: 3f8a9c2d-4b5e-6a7c-8d9e-0f1a2b3c4d5e
RESULT: 45.32870 + 78.91240 = 124.24110
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
```

#### Logs do Consumer 2

```bash
docker logs -f consumer2
```

**Saída esperada:**
```
Starting Consumer2Application...
Kafka consumer started successfully
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
Consumer 2 - Key: 7a2b3c4d-5e6f-7g8h-9i0j-1k2l3m4n5o6p
RESULT: 23.45120 * 67.89340 = 1591.82891
=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=
```

#### Logs de Todos os Consumers Simultaneamente

```bash
docker compose logs -f consumer1 consumer2
```

### Passo 4: Acessar o Kafka UI

Abra seu navegador e acesse:

```
http://localhost:9000
```

O **Kafbat Kafka UI** permite:
- 📊 Visualizar o cluster Kafka (brokers, tópicos, partições)
- 📨 Monitorar mensagens em tempo real
- 👥 Visualizar grupos de consumidores e seus offsets
- 📈 Acompanhar métricas de throughput
- 🔍 Inspecionar mensagens individuais

**Principais funcionalidades:**
1. **Topics** → Visualize o tópico `math-topic`, suas 5 partições e mensagens
2. **Consumers** → Monitore os grupos `consumer1-group` e `consumer2-group`
3. **Brokers** → Verifique a saúde dos 3 brokers do cluster
4. **Messages** → Inspecione o conteúdo das mensagens JSON
