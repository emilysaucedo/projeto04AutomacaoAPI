//Pacote
package petstore;

//Imports
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.containsString;
import java.beans.Transient;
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
public class TestPet {
    String uri = "https://petstore.swagger.io/v2/pet";
    String contentType = "application/json";
    static String petName = "Bichento";
    static int petId = 114167;
    static String categoryName = "cat";
    static String tag0Name = "vacinado";
    static String tag1Name = "vermifugado";
    static String status = "available";
    static String updateStatus = "sold";


    //Funções de apoio
    public String lerJson(String caminhoJson) throws IOException{
        return new String(Files.readAllBytes(Paths.get(caminhoJson)));
    }

    //Funções
    //Cadastrar animal
    @Test @Order(1)
    public void PostPet() throws IOException{
        String jsonBody = lerJson("data/pet.json");

        given()
            .contentType(contentType)
            .body(jsonBody)
            .when()
        .post(uri)
            .then()
            .log().all()
            .statusCode(200)
            .body("name", is(petName));
    }

    @Test @Order(2)
    public void GetPet(){
        given()
            .contentType(contentType)
            .log().all()
            .header("", "api_key: " + TestUser.login()) //Passar o token autenticação no cabeçalho 
            .when()
        .get(uri + "/" + petId)
            .then()
            .log().all()
            .statusCode(200)
            .body("name", is(petName))
            .body("id", is(petId))
            .body("category.name", is (categoryName))
            .body("tags[0].name", is(tag0Name));
    }

    @Test @Order(3)
    public void PutPet() throws IOException{
        String jsonBody = lerJson( "data/putpet.json");

        given()
            .contentType(contentType) 
            .log().all() 
            .body(jsonBody) 
        .when()
            .put(uri)
        .then()
            .log().all() //Exibir a resposta
            .statusCode(200) //Status code esperado, comunicação
            .body("name", is(petName))
            .body("id", is(petId))
            .body("category.name", is (categoryName))
            .body("tags[0].name", is(tag0Name))
            .body("status", is(updateStatus));
    }

}