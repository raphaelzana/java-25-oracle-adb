# Java 25 + Oracle Autonomous Database (Template)

Este repositório é um template minimalista para projetos Java que desejam:
- Validar a conectividade com um Oracle Autonomous Database (ADB).
- Demonstrar um fluxo de build e testes via Maven.

Ele serve como ponto de partida para criar aplicações que se conectam ao Oracle ADB, oferecendo uma estrutura simples para você adaptar conforme sua necessidade.

## Requisitos

- Java SDK 25
- Maven 3.9+ (ou usar os wrappers `mvnw` / `mvnw.cmd`)
- Credenciais e parâmetros de conexão do Oracle Autonomous Database (por exemplo: wallet, usuário, senha e service name)

## Configuração

1. Garanta que as variáveis de ambiente e/ou arquivos de configuração necessários para acessar o Oracle ADB estejam disponíveis localmente (incluindo o Wallet, se aplicável).
2. Ajuste a configuração de conexão conforme sua política interna de segurança (por exemplo, variáveis de ambiente, arquivos `.properties`, ou `application.yml`).
3. Caso utilize Wallet, assegure-se de que o diretório esteja acessível pela aplicação em tempo de execução.

Observação: este projeto é apenas um template de exemplo; adapte os nomes de propriedades, localização do Wallet e demais parâmetros às suas práticas de deploy.

## Build e Testes

- Compilar e executar testes:
  ```bash
  mvn clean package
  ```
  ou, com o wrapper:
  ```bash
  ./mvnw clean package
  ```

O comando acima executa:
- Limpeza do diretório de build anterior
- Compilação do código-fonte
- Execução da suíte de testes
- Empacotamento do artefato

## Execução

Após o build, você pode iniciar a aplicação (ajuste conforme seu empacotamento):

```bash 
mvn spring-boot:run
``` 
ou
```bash
java -jar target/*.jar
```

Certifique-se de que as configurações de conexão ao Oracle ADB estejam corretas antes de executar.

## Observações Importantes

- Este projeto não pretende ser uma referência completa de segurança, performance ou melhores práticas de produção. Ele existe para acelerar o “primeiro passo” com Oracle ADB.
- Remova quaisquer credenciais sensíveis do repositório e use mecanismos seguros para gerenciá-las (por exemplo, variáveis de ambiente, cofres de segredos, ou serviços KMS).

## Licença

Distribuído sob a licença incluída no repositório. Verifique o arquivo `LICENSE` para mais detalhes.
