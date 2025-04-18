package steps;

import io.restassured.response.Response;
import utils.RequestSpecifications;

public class GetUsersStep extends RequestSpecifications {

    public Response getUsers(String endpoint){
        return request(endpoint, null).get();
    }
}
