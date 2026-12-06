import io.restassured.RestAssured;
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
}