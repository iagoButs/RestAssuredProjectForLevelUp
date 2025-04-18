package utils;

import org.testng.annotations.BeforeSuite;
import static com.github.tomakehurst.wiremock.client.WireMock.*;


public class WireMockConnection {

    @BeforeSuite
    public void connectToServer(){
        configureFor("localhost", 8080);
    }

    public void stubForSuccessResponse(){
        stubFor(get(urlEqualTo("/users"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")));
    }

    public void stubForServerErrorResponse(){
        stubFor(get(urlEqualTo("/users"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("Internal Server Error")));
    }


}
