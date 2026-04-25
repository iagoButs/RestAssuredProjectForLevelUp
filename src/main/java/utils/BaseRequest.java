package utils;

import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public abstract class BaseRequest <R>{
    protected final String url;
    protected final Method method;
    protected Response response;
    public BaseRequest(String host, String endpoint, Method method){
        this.url = host + endpoint;
        this.method = method;
    }

    public R sendRequest(RequestSpecification specification){
        this.response = given()
                .when()
                .spec(specification)
                .request(this.method, this.url)
                .then()
                .extract().response();
        return (R)this;
    }
}
