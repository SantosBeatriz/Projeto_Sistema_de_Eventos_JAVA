# Sistema de Cadastro e Notificação de Eventos

Este projeto é um sistema de console em Java para cadastro, consulta e notificação de eventos que ocorrem na cidade do estudante.

## Funcionalidades
- Cadastro de usuário (nome, email, endereço)
- Cadastro de eventos (nome, endereço, categoria, horário, descrição)
- Categorias de eventos: Festa, Esportivo, Show, Cultural, Outro
- Consulta de eventos cadastrados
- Participação e cancelamento em eventos
- Visualização dos eventos que o usuário está participando
- Ordenação dos eventos por horário
- Identificação de eventos ocorrendo no momento
- Listagem de eventos já ocorridos
- Persistência dos eventos em arquivo `events.data`
- Carregamento automático dos eventos ao iniciar o sistema

## Como executar
1. Compile os arquivos Java:
   ```sh
   javac src/*.java
   ```
2. Execute o sistema:
   ```sh
   java -cp src Main
   ```

## Estrutura do projeto
- `src/Main.java`: ponto de entrada do sistema
- `src/Usuario.java`: classe do usuário
- `src/Evento.java`: classe do evento
- `src/Categoria.java`: enum de categorias
- `src/SistemaEventos.java`: lógica principal do sistema
- `events.data`: arquivo de persistência dos eventos

## Requisitos
- Java 8 ou superior
- Console (terminal)

## Observações
- O sistema segue o paradigma orientado a objetos
- O uso de padrões arquiteturais como MVC é encorajado
- O projeto pode ser versionado com GIT
