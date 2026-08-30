package ExercicioApis;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class CoinGeckoApi {
    public static void main(String[] args)  throws IOException, InterruptedException {
        //https://api.coingecko.com/api/v3/simple/price?vs_currencies=usd&ids=bitcoin&x_cg_demo_api_key=CG-aL8sxoh4z9a5XJLzppxv7559
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome da cripto");
        String cripto =sc.nextLine();
        String chaveApi= "chaveAPI" //insira sua chave aq ;
        String endereco = "https://api.coingecko.com/api/v3/simple/price?vs_currencies=usd&ids="+cripto+"&x_cg_demo_api_key="+chaveApi;



        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(System.out::println)
                .join();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
    }
}
