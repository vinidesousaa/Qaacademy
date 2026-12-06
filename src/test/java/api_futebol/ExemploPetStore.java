package api_futebol;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;
import io.restassured.http.ContentType;

public class ExemploPetStore {

@Test
public void AdicionarNovoUsuario() {
String bodyUser  =
"""
        [
        {
        "id": 1910,
                "username": "Qa academy",
                "firstName": "Qa",
                "lastName": "academy",
                "email": "qaacademi@1234.com",
                "password": "123456",
                "phone": "11912345678",
                "userStatus": 3
                }
                ]
}""";

    String url = "https://petstore.swagger.io/v2/user/createWithList";

    RestAssured.given()
            .log().all()
            .contentType(ContentType.JSON)
            .body(bodyUser)
            .when()
            .post(url)
            .then()
            .log().all()
            .assertThat()
            .statusCode(200);


}
}
