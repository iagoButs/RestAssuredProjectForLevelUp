package utils;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class StubsForNegativeCases {

    public static void getUserStubsForNegativeCases() {
        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("age", equalTo("-1"))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                {
                                    "error": "Invalid age value"
                                }
                                """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("gender", equalTo("unknown"))
                .willReturn(aResponse()
                        .withStatus(422)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                        {
                          "error": "Unprocessable Entity",
                          "message": "Unknown gender type"
                        }
                        """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("sortBy", matching("^(?!age|name|id).*$"))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                {
                                    "error": "Invalid sortBy parameter"
                                }
                                """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("page", equalTo("0"))
                .willReturn(aResponse()
                        .withStatus(400)
                        .withBody("""
                                {
                                    "error": "Page index must be greater than 0"
                                }
                                """)));
    }

    public static void stubGetUsersServerError() {
        stubFor(get(urlPathEqualTo("/users"))
                .atPriority(1)
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                {
                                    "error": "Internal Server Error"
                                }
                                """)));
    }
}
