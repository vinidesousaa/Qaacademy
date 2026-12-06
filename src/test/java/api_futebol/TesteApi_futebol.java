package api_futebol;

import io.restassured.RestAssured;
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
}
