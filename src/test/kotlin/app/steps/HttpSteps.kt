package app.steps

import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import org.junit.jupiter.api.Assertions.assertEquals
import org.springframework.beans.factory.annotation.Value
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

class HttpSteps {
    @field:Value("\${local.server.port}")
    private var port: Int = 0

    private val client = HttpClient.newHttpClient()
    private var response: HttpResponse<String>? = null

    @When("I call GET {word}")
    fun callGet(path: String) {
        val request = HttpRequest.newBuilder(URI.create("http://localhost:$port$path")).GET().build()
        response = client.send(request, HttpResponse.BodyHandlers.ofString())
    }

    @Then("the response status is {int}")
    fun responseStatusIs(status: Int) {
        assertEquals(status, response?.statusCode())
    }
}
