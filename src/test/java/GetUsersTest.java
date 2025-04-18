import org.testng.annotations.Test;
import steps.GetUsersStep;
import utils.WireMockConnection;

import static data.Constants.getUsers;

public class GetUsersTest extends WireMockConnection {
    GetUsersStep step;
    GetUsersTest(){
        step=new GetUsersStep();
    }

    @Test(description = "get request მა უნდა დააბრუნოს 200 status code")
    public void getRequestShouldReturnSuccessResponseCode(){
        stubForSuccessResponse();
        step.getUsers(getUsers)
                .then()
                .statusCode(200);
    }

    @Test(description = "get request მა უნდა დააბრუნოს 500 status code")
    public void getRequestShouldReturnInternalServerErrorResponseCode(){
        stubForServerErrorResponse();
        step.getUsers(getUsers)
                .then()
                .statusCode(500);
    }
}
