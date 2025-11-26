import io.restassured.RestAssured
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MyApiTest {
    @Test
    fun `deve retornar sucesso na API`() {
        val response = RestAssured
            .given()
            .get("jsonplaceholder.typicode.com")
            .then()
            .statusCode(200)
            .extract()
            .response()

        assertEquals(200, response.statusCode)
        assertEquals(1, response.path("userId"))
    }
}
