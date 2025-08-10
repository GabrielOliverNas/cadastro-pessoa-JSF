# Cadastro de Endereço e Pessoa

Projeto Java Web usando JSF (PrimeFaces) para cadastro de pessoas e seus endereços.

## Tecnologias usadas

- Java < 11
- Jakarta EE 9 (Javax) / JSF (PrimeFaces) 8
- Maven
- NetBeans IDE
- Banco de dados (PostgreSQL)
- Servidor de aplicação WildFly

## Como rodar

1. Clone o repositório:

2. Inicie a base de dados no docker:
- no diretorio de download do projeto abra o terminal
- docker compose up
- acesse o pgAdmin na porta (para validar se o DB está ativo) `http://localhost:5050/`
- login: admin@admin.com (definido no docker compose)
- senha: admin (definido no docker compose)
- Servers >> Cadastro >> Databases >> Schemas >> Public >> Tables >> (endereco, pessoa, pessoa_endereco)

3. Observe se a IDE está com JDK 11, tem utilização de lambdas e uma JDK maior gera executaveis diferentes
- caso não tenha instalado a versão JDK 11 (https://docs.aws.amazon.com/corretto/latest/corretto-11-ug/downloads-list.html)
- defina o path no windows
- Ou no Linux rode `sudo update-alternatives --config java` e selecione a versão 11

4. Valide se o projeto está configurado com a JDK 11 ANTES de executar o clean install (Netbeans)
- Botão direito no projeto e propriedades
- Run >> Compile
- Defina a JDK 11

5. Use o Servidor WildFly 23 (Deixei no diretorio pra facilitar):
5. (A): Cria o servidor em sua IDE ou no terminal no meu caso rodo no LINUX pelo terminal: 
- cd <path_download_projeto>/wildfly-23.0.0.Final/bin
- ./standalone.sh (Já está configurado no standalone.xml para conexão com o BD no Docker)

7. Se estiver no windows (Netbeans):
- Defina o servidor em (Servers >> Add Server >> WildFly >> <path_download_projeto>/wildfly-23.0.0.Final >> Defina usuario e senha (admin, admin) >> OK)

8. Observe se a IDE e o SERVIDOR estão com JDK 11 (Caso não estiver vai dar ruim)

10. Rode clean install no projeto (Linux)
- <path_download_projeto> rode `clean install -U`

11. Windows (Pela proria IDE)

9. Inicia o servidor wildfly com a JDK 11:
- Acesse o portal ADM com Login e senha Definidos no momento da criação do servidor (admin, admin) `http://localhost:9990/console/index.html`
- Deployments >> start >> Canto superior esquerdo tem um '+' >> Upload Deployment >> Choose a file >> <path_download_projeto>/target/CadastroPessoas1-v1.SNAPSHOT.war >> Next >> Finish >> (Nesse momento eu rezo) >> View Deploy >> Context Root /CadastroPessoas1-v1.SNAPSHOT
- Geralmente abre automatico o link, mas caso não `http://127.0.0.1:8080/CadastroPessoas1-v1.SNAPSHOT/`

