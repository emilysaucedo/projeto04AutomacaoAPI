package petstore;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.is;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import com.google.gson.Gson;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestStore {
    String uri = "https://petstore.swagger.io/v2/store/order";
    String contentType = "application/json";
    static int id = 5678;

    public String lerJson(String caminhoJson) throws IOException{
        return new String(Files.readAllBytes(Paths.get(caminhoJson)));
    }

    @Test @Order(1)
    public void PostOrder() throws IOException{
        String jsonBody = lerJson("data/order.json");

        given()
            .contentType(contentType)
            .body(jsonBody)
            .when()
        .post(uri)
            .then()
            .log().all()
            .statusCode(200)
            .body("id", is(5678))
            .body("status", is("approved"));
    }
    
    @Test @Order(2)
    public void GetOrder(){
        given()
            .contentType(contentType)
            .log().all()
            .when()
            .get(uri + "/" + id)
            .then()
            .log().all()
            .statusCode(200)
            .body("id", is(id))
            .body("status", is("approved"));
    }
}