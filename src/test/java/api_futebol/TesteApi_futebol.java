package api_futebol;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class TesteApi_futebol
{
    @Test
    public void TesteApi_futebol() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos";

        RestAssured.given()
                .log().all()
                .header("Authorization","Bearer test_d068e87f9939271da780c4949856a0")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Campeonato Brasileiro 2025"));
    }

    @Test
    public void exemploExtracaodeInformacaojson() {

        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";

        String primeiroColocado = RestAssured.given()
                .log().all()
                .header("Authorization","Bearer test_d068e87f9939271da780c4949856a0")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .path("[0].time.nome_popular");

        System.out.println("0 Primeiro colocado é: "+primeiroColocado);
    }

    @Test
    public void Exerciciotabelacampeonatov1() {

        Response response;

        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";


        response = RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer live_369a3475ba039356ce2add7815da12")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .response();

        String primeiroColocado, segundoColocado, terceiroColocado, quartoColocado;

        primeiroColocado = response.path("[0].time.nome_popular");
        segundoColocado = response.path("[1].time.nome_popular");
        terceiroColocado = response.path("[2].time.nome_popular");
        quartoColocado = response.path("[3].time.nome_popular");

        System.out.println("O Primeiro colocado é: " + primeiroColocado);
        System.out.println("O Segundo colocado é: " + segundoColocado);
        System.out.println("O Terceiro colocado é: " + terceiroColocado);
        System.out.println("O Quarto colocado é: " + quartoColocado);
    }
    @Test
    public void exemploExtracaoDeInformacoesUtilizandoResponseJsonPath() {

        Response response;

        String url = "https://api.api-futebol.com.br/v1/campeonatos/10/tabela";


        response = RestAssured.given()
                .log().all()
                .header("Authorization", "Bearer live_369a3475ba039356ce2add7815da12")
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract()
                .response();

        String primeiroColocado, segundoColocado, terceiroColocado, quartoColocado;

        primeiroColocado = response.path("[0].time.nome_popular");
        segundoColocado = response.path("[1].time.nome_popular");
        terceiroColocado = response.path("[2].time.nome_popular");
        quartoColocado = response.path("[3].time.nome_popular");

        System.out.println("O Primeiro colocado é: " + primeiroColocado);
        System.out.println("O Segundo colocado é: " + segundoColocado);
        System.out.println("O Terceiro colocado é: " + terceiroColocado);
        System.out.println("O Quarto colocado é: " + quartoColocado);
    }

}


