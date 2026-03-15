# ENCURTADOR DE URL

Encurtador de URL desenvolvido utilizando Java e Spring

## Requisitos do projeto


- O encurtador de URLs recebe uma URL longa como parâmetro inicial.

- O encurtamento será composto por um mínimo de 05 e um máximo de 10 caracteres.

- Apenas letras e números são permitidos no encurtamento.

- A URL encurtada será salva no banco de dados com um prazo de validade (você pode escolher a duração desejada).

- Ao receber uma chamada para a URL encurtada https://xxx.com/DXB6V, você deve fazer o redirecionamento para a URL original salva no banco de dados. Caso a URL não seja encontrada no banco, retorne o código de status HTTP 404 (Not Found).
    
Link original do desafio: https://www.matheusleandro.com.br/desafios/crie-um-encurtador-de-urls

## Arquitetura 

![img.png](src/main/resources/static/img.png)

O cliente envia uma requisição HTTP passando a URL que deseja encurtar.

O Controller recebe a requisição e envia um objeto de transferência de dados (DTO) para a camada de Service.

A camada Service aplica a regra de negócio, instanciando uma entidade, chamando o método de encurtar e enviando-a para o
Repository persistir no banco de dados.

Para esse projeto, optei por usar um objeto de dados rico, ou seja, os métodos de criar a URL encurtada e atribui-la para
a entidade ficam a cargo da própria entidade URL.

Caso ocorra alguma exceção, a classe CustomExceptionHandler intercepta e retorna uma resposta de erro adequada.

## Processamento para encurtar a URL

O encurtamento da URL foi feito utilizando o algoritmo Base62, que usa 62 caracteres [0-9, a-z,A-Z] para cifrar uma string.

Para permitir que dois usuários diferentes encurtem a mesma  URL sem conflito, utilizei uma aleatorização, com RandomSecure,
para selecionar caracteres aleatórios da cifra em Base62 gerada antes de salvar no banco.

## Como utilizar

- Encurtar uma URL: 
POST http://localhost:8080/shorten-url

        body    {
        "url": "https://verylongurltobeshorten.domain/morecontenttoshort"
        }

    Retorna a URL encurtada no corpo da resposta.

* Para acessar o site original, basta acessar localhost:8080/hashEncurtado.

## Tecnologias usadas
- Java Spring MVC
- Spring Data JPA
- H2 (Banco in memory)

## Pontos passíveis de melhoria

- Inclusão de uma lógica de cache para evitar consultas desnecessárias no banco;
- Dockerização da aplicação