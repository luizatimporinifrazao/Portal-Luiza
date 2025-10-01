import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;



public class Server {
    public static void main(String[] args) throws Exception {
        // escuta em todas as interfaces de redes.
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0);

        //rotas fixas
        servidor.createContext("/Jogos",troca->enviarResposta(troca,"<h1> Jogos </h1> <h3> <ul>Minecraft</ul> <ul>Call Of Duty</ul> <ul>FNAF</ul> <ul>Skull Girls</ul> </h3> "));
        servidor.createContext("/Series",troca->enviarResposta(troca,"<h1> Séries <h1> <h3><ul>Stranger Things</ul> <ul>Supernatural</ul> <ul>Cobra Kai</ul></h3>"));
        servidor.createContext("/Musicas",troca->enviarResposta(troca,"<h1> Musicas <h1> <h3> <ul>blitzkrieg bop</ul> <ul>poison heart</ul> <ul>Survive</ul> <ul>No Longer You</ul> <ul>Ska</ul> <ul>Psycho Killer</ul> <ul> Born To Lose</ul> </h3>"));


        servidor.createContext("/index",troca-> {
            String html= """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                        <style>
                            body{
                                text-align: center;
                                background:linear-gradient(218deg,  rgb(86, 1, 136),  rgb(108, 0, 129) )
                            }
                            h1 {
                                color: rgb(212, 0, 255);
                                background-color: black;
                            }
                    
                            .botao {
                                display: inline-block;
                                margin: 15px;
                                padding: 15px;
                                background-color: rgb(172, 119, 233);
                                color: rgb(8, 2, 97);
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px  rgba(184, 7, 190, 0.459);
                            }
                            .botao:hover{
                                background-color: rgb(235, 17, 255);
                                box-shadow: 0 4px 10px  rgba(247, 0, 255, 0.671);
                            }
                        </style>
                    
                    </head>
                    <body>
                        <h1>Bem vindo ao portal da Luiza</h1>
                    
                        <a class="botao" href="/Jogos">Jogos</a>
                        <a class="botao"  href="/Musicas">Musicas</a>
                        <a class="botao" href="Series"> Séries</a>
                        
                    </body>
                    </html>
                    """;
            enviarResposta(troca,html);
                });




        //rotas dinamicas                   /boas-vindas?nome=Luiza
        servidor.createContext("/boas-vindas?nome=Luiza",troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome = " ," ");
            String resposta = "seja bem vindo " + nome;
            enviarResposta(troca, resposta);
        });

        servidor.start();

        while (true){
            Thread.sleep(1000);
        }

    }

    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta) throws java.io.IOException{
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);
        //confirmação de que deu certo(200) e o tamanho da mensagem(length)

        troca.getResponseHeaders().set("Content-Type" , "text/html; charset=UTF-8");
        troca.sendResponseHeaders(200,bytes.length);
        //envia para o cliente o resultado
        try (OutputStream os = troca.getResponseBody()){
            os.write(bytes);
        }
    }
}