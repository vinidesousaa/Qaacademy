import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class TesteprimeiraAPI {

    @Test
    public void testeComSucessoPrimeiraAPI() {
        String url = "http://localhost:8080/api/primeiraApi";
        RestAssured.given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200);
    }

    @Test
    public void V1_testeComSucessoPrimeiraAPIV1() {

        String url = "http://localhost:8080/api/primeiraApiV1";
        String textoQueryParam = "teste";
        RestAssured.given()
                .queryParam("palavra",textoQueryParam)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textoQueryParam));
    }

    @Test
    public void V2_testeComSucessoPrimeiraAPIV2() {

        String textPathParam = "teste2";
        String url = "http://localhost:8080/api/primeiraApiV2/"+textPathParam;

        RestAssured.given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(textPathParam));
    }
    @Test
    public void V3_testeParouimpar() {
        String url = "http://localhost:8080/exercicios/parOuImpar";
        String msgResponseBody = "O numero 2 é par";

        RestAssured.given()
                .queryParam("numero",2)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString(msgResponseBody));
    }

    @Test
    public void V4_testeCalcularSalario() {

        String pathParamSalario = "3000";
        String url = "http://localhost:8080/exercicios/calculaSalario/"+pathParamSalario;


        RestAssured.given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.containsString("Salario bruto = 3000.0"))
                .body(Matchers.containsString("Salario liquido = 2050.6516"))
                .body(Matchers.containsString("INSS =  854.1484000000002"))
                .body(Matchers.containsString("Imposto de Renda = 95.19999999999999"));
    }

    @Test
    public void V5_testeCPF() {
        String url = "http://localhost:8080/exercicios/validarCpf";

        String cpf = "65672436005";

        RestAssured.given()
                .queryParam("cpf",cpf)
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body(Matchers.equalTo("CPF Valido"));
    }

}