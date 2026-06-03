## Questão 1 – Diagnóstico de cookie HttpOnly em aplicação Jakarta EE
Durante a autenticação, o servidor cria o cookie JSESSIONID para identificar a sessão do usuário. O fato de o cookie não aparecer ao executar o comando "document.cookie" não significa que a sessão não foi criada.
Isso ocorre porque o cookie foi configurado com o atributo HttpOnly, que impede seu acesso através de JavaScript. Essa é uma medida de segurança utilizada para reduzir riscos de ataques que tentam capturar cookies de sessão.
Além disso:
- HttpOnly: impede acesso ao cookie via JavaScript.
- Secure: permite o envio do cookie apenas por conexões HTTPS.
- Path=/loja: restringe o envio do cookie apenas para URLs pertencentes ao contexto "/loja".
Para verificar se a sessão está funcionando corretamente, pode-se armazenar um atributo na sessão e recuperá-lo em uma requisição posterior. Caso o valor seja recuperado corretamente, a sessão está ativa.
Também é possível utilizar as ferramentas de desenvolvedor do navegador (DevTools), verificando os cookies armazenados e os cabeçalhos das requisições na aba Network.

## Questão 2 – Planejamento de autenticação e logout seguro
A implementação proposta apresenta problemas de segurança, pois armazena diretamente informações do usuário em um cookie persistente sem proteção adequada.
Uma solução mais segura consiste em utilizar sessões HTTP para armazenar as informações do usuário autenticado. Após o login, uma sessão é criada e os dados do usuário são armazenados no servidor.
O cookie JSESSIONID é utilizado apenas para identificar a sessão, sem armazenar informações sensíveis.
No processo de logout, é necessário:
1. Invalidar a sessão ativa.
2. Remover cookies relacionados à autenticação.
3. Redirecionar o usuário para a página de login.
Essa abordagem aumenta a segurança da aplicação e evita acessos indevidos após o encerramento da sessão.

## Questão 3 – Implementação de preferências de usuário com cookies
Para armazenar a preferência de idioma do usuário, a utilização de cookies persistentes é uma solução adequada.
Quando o usuário escolhe um idioma, a aplicação cria um cookie contendo a preferência selecionada e define um tempo de validade, por exemplo, 30 dias.
Em visitas futuras, o navegador envia automaticamente esse cookie ao servidor. A aplicação lê seu valor e exibe o conteúdo no idioma correspondente.
Exemplos:
- pt → Português
- en → Inglês
- es → Espanhol
Dessa forma, o usuário não precisa selecionar novamente seu idioma a cada acesso.

## Questões Teóricas

## 1.
Alternativa correta: c
Armazenar pequenas informações no navegador do usuário para que possam ser reutilizadas em requisições futuras.

## 2.
Alternativa correta: c
A sessão HTTP associada ao usuário é o mecanismo mais adequado para armazenar temporariamente os itens do carrinho durante a navegação.

## 3.
Alternativa correta: c
O HTTP é considerado um protocolo stateless (sem estado).

## 4.
Alternativa correta: b
método utilizado para enviar um cookie ao navegador é:
response.addCookie(cookie);

## 5.
Alternativa correta: c
Armazenar a preferência em um cookie persistente.
## Justificativa
O cookie persistente permanece armazenado no navegador mesmo após seu fechamento, permitindo recuperar a preferência do usuário em acessos futuros.

## 6.
Alternativa correta: d
I. Cada usuário normalmente possui sua própria sessão.
II. Os dados da sessão são armazenados no servidor.
III. A sessão pode ser encerrada automaticamente após um período de inatividade.
Todas as afirmações estão corretas.

## 7.
Alternativa correta: c
Permitir a identificação e manutenção do contexto do usuário entre múltiplas requisições.


## 8.
Alternativa correta: b
Os cookies são enviados automaticamente junto às requisições, desde que respeitem as regras de domínio, caminho e validade.

## 9.
Alternativa correta: c
Informações armazenadas no cliente podem ser visualizadas, modificadas ou utilizadas indevidamente, comprometendo a segurança da aplicação.

## 10.
Para manter o usuário autenticado durante a navegação entre as páginas da aplicação, o mecanismo mais adequado é a utilização de sessões HTTP. Já para lembrar a preferência de tema (claro ou escuro) mesmo após o fechamento do navegador, o mais adequado é utilizar cookies persistentes.
As sessões HTTP armazenam informações no servidor. Cada usuário recebe um identificador único de sessão, normalmente associado ao cookie JSESSIONID, permitindo que o sistema reconheça o usuário em diferentes requisições. Esse mecanismo é ideal para autenticação porque os dados sensíveis permanecem protegidos no servidor.
Os cookies são armazenados no navegador do cliente. Eles são adequados para guardar preferências simples, como idioma ou tema visual, pois permanecem disponíveis mesmo após o fechamento do navegador quando configurados como persistentes.
A sessão é mais adequada para autenticação porque oferece maior segurança e controle dos dados do usuário. Já os cookies persistentes são mais adequados para armazenar preferências, pois mantêm essas informações entre diferentes acessos.
Em relação à segurança, recomenda-se utilizar cookies com os atributos HttpOnly e Secure sempre que possível. Informações sensíveis, como senhas, CPF e permissões de acesso, não devem ser armazenadas em cookies, devendo permanecer protegidas no servidor.

## Declaração de Uso de IA
Esta atividade contou com o uso de Inteligência Artificial (ChatGPT) como ferramenta de apoio para estudo, compreensão dos conceitos de Cookies, Sessões HTTP, Servlets, JSP e boas práticas de desenvolvimento Java Web.
Todo o conteúdo foi revisado, compreendido e adaptado pelos integrantes antes da entrega.