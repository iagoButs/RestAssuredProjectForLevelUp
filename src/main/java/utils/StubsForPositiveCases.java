package utils;

import static com.github.tomakehurst.wiremock.client.WireMock.*;


public class StubsForPositiveCases {


    public static void stubGetAllUsers() {
        stubFor(get(urlPathEqualTo("/users"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 2, "total": 3,
                              "data": [
                                { "id": 1, "name": "Alice", "age": 30, "gender": "female" },
                                { "id": 2, "name": "Bob", "age": 25, "gender": "male" }
                              ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("age", equalTo("30"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 1, "total": 1,
                              "data": [ { "id": 1, "name": "Alice", "age": 30, "gender": "female" } ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("gender", equalTo("male"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 1, "total": 1,
                              "data": [ { "id": 2, "name": "Bob", "age": 25, "gender": "male" } ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("age", equalTo("25"))
                .withQueryParam("gender", equalTo("female"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 1, "total": 1,
                              "data": [ { "id": 1, "name": "Alice", "age": 25, "gender": "female" } ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("sortBy", equalTo("age"))
                .withQueryParam("order", equalTo("asc"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 2, "total": 3,
                              "data": [
                                { "id": 2, "name": "Bob", "age": 25, "gender": "male" },
                                { "id": 1, "name": "Alice", "age": 30, "gender": "female" }
                              ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("sortBy", equalTo("age"))
                .withQueryParam("order", equalTo("desc"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 2, "total": 3,
                              "data": [
                                { "id": 1, "name": "Alice", "age": 30, "gender": "female" },
                                { "id": 2, "name": "Bob", "age": 25,"gender": "male" }
                              ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("page", equalTo("1"))
                .withQueryParam("size", equalTo("1"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 1, "total": 3,
                              "data": [ { "id": 1, "name": "Alice", "age": 30 ,"gender": "female"} ]
                            }
                            """)));

        stubFor(get(urlPathEqualTo("/users"))
                .withQueryParam("age", equalTo("30"))
                .withQueryParam("page", equalTo("1"))
                .withQueryParam("size", equalTo("1"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                            {
                              "page": 1, "size": 1, "total": 1,
                              "data": [ { "id": 1, "name": "Alice", "age": 30,"gender": "female" } ]
                            }
                            """)));
    }

}
