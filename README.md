# Desafio Multi-Framework: Node.js e Spring Boot

Este repositório foi feito para a atividade de backend frameworks, tem como objetivo usar na prática a Arquitetura em Camadas (MVC) e o Bootstrap de projetos back-end utilizando dois dos principais frameworks: Express (Node.js) e Spring Boot (Java). 

*Aluno: Silvan Guilherme de Barros Souza*

## 📂 Estrutura do Repositório

- `/node-express`: Projeto iniciado com Node.js e Express.
- `/java-springboot`: Projeto iniciado com Java + Spring Boot + Maven.

## ⚖️ Comparação entre os Frameworks: Node.js/Express vs Java/Spring Boot

1. **Facilidade de Configuração Inicial (Bootstrap):**
   - **Node.js:** Extremamente flexível e rápido. Com um simples `npm init` e a instalação manual das bibliotecas (como o Express), o desenvolvedor tem total liberdade para ditar a estrutura de pastas do zero.
   - **Spring Boot:** Requer uma configuração inicial mais "opiniosa". Através do Spring Initializr, o projeto já nasce com uma estrutura de diretórios padronizada e robusta, pronta para aplicações de larga escala, poupando tempo na configuração de ferramentas complexas.

2. **Verbosidade do Código:**
   - **Node.js (JavaScript/TypeScript):** Menos verboso. A criação de rotas e controladores exige menos linhas de código e menos boilerplate.
   - **Spring Boot (Java):** Mais verboso, exigindo a tipagem forte e a utilização constante de *Annotations* (como `@RestController`, `@Service`). Porém, essa verbosidade gera previsibilidade e facilita a manutenção a longo prazo.

3. **Gestão de Dependências:**
   - **Node.js:** Utiliza o `npm` (ou yarn/pnpm). As dependências ficam no `package.json` e o `node_modules` gerencia os pacotes locais de forma mais direta.
   - **Spring Boot:** Utiliza o `Maven` (ou Gradle). Gerenciado pelo arquivo `pom.xml`, que não só lida com as dependências, mas também com o ciclo de build da aplicação, sendo uma ferramenta mais abrangente que o npm.

## 🏗️ Explicação da Arquitetura em Camadas (Padrão MVC)

Em ambos os projetos, eu adotei os princípios da arquitetura em camadas para separar as responsabilidades e manter o código organizado:

- **Routes (ou Controllers principais):** São a porta de entrada da aplicação. Eles recebem as requisições HTTP (GET, POST) dos usuarios e repassam a instrução para o controlador certo.
- **Controllers:** Responsáveis por organizar o que deve ser feito. Eles pegam os dados da requisição, chamam a camada de serviço ou modelo para aplicar a regra de negócio, e devolvem a resposta final.
- **Services (Regras de Negócio):** Camada intermediária usada no Java (e também no Node) para colocar a lógica da aplicação (cálculos, validações) sem desorganizar o Controller.
- **Models:** Representam as entidades da aplicação como o Usuario e são responsáveis por definir a estrutura dos dados e se comunicar diretamente com o Banco de Dados.

O fluxo básico é: O cliente faz uma requisição; a Rota mapeia; O Controller aciona o Service/Model; O Model processa os dados; O Controller devolve a Resposta ao cliente.

---

## 🎯 Critérios de Avaliação Atendidos

- **Organização do Git:** Uso correto de commits e estrutura de diretórios para separar os dois ecossistemas.
- **Conformidade Arquitetural:** As pastas criadas (`models`, `controllers`, `routes`/`services`) refletem corretamente a arquitetura em camadas estudada na Unidade I.
- **Capacidade Analítica:** Análise técnica e comparativa descrita neste documento abordando inicialização, verbosidade e dependências.