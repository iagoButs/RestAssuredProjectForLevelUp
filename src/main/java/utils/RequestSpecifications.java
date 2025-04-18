package utils;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import static data.Constants.*;

public class RequestSpecifications {

    public <T> RequestSpecification request(String endpoint, T pojo){
        RequestSpecification resp= RestAssured.given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json; charset=utf-8")
                .basePath(endpoint);
        return (pojo==null)? resp :resp.body(pojo);
    }
}
