package clients;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.Method;
import models.User;
import models.UserListResponse;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.BaseRequest;
import java.util.Comparator;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserClient extends BaseRequest<UserClient> {
    public UserClient(String host) {
        super(host, "/users", Method.GET);
    }

    public UserClient getUsers(Map<String, String> queryParams) {
        var spec = new RequestSpecBuilder()
                .addHeader("Accept", "application/json")
                .addHeader("Content-Type", "application/json")
                .addQueryParams(queryParams)
                .build();

        return sendRequest(spec);
    }

    public UserClient verifySorting(Map<String, String> sortParams) {
        var data = this.response.as(UserListResponse.class).data();

        String sortBy = sortParams.get("sortBy");
        String order = sortParams.get("order");

        if ("age".equalsIgnoreCase(sortBy)) {
            var ages = data.stream().map(User::age).toList();

            if ("asc".equalsIgnoreCase(order)) {
                assertThat(ages)
                        .as("Checking ASC sorting for age")
                        .isSorted();
            } else {
                assertThat(ages)
                        .as("Checking DESC sorting for age")
                        .isSortedAccordingTo(Comparator.reverseOrder());
            }
        }
        return this;
    }

    public UserClient verifyErrorMessage(String errorMessage){
        this.response.then().log().all();
        Assert.assertEquals(this.response.then().extract().jsonPath().get("error"), errorMessage);
        return this;
    }

    public UserClient verifyListSize(){
        var userList = this.response.as(UserListResponse.class);
        Assert.assertEquals(userList.data().size(), userList.size());
        return this;
    }

    public UserClient verifySchema(String schemaPath) {
        this.response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(schemaPath));
        return this;
    }

    public UserClient verifyStatusCode(int statusCode) {
        this.response.then().statusCode(statusCode);
        return this;
    }

    public UserClient verifyFiltersBAgeAndGender(Map<String, String> expectedFilters) {
        UserListResponse record = this.response.as(UserListResponse.class);
        SoftAssert softAssert = new SoftAssert();

        for (var user : record.data()) {
            expectedFilters.forEach((key, value) -> {
                switch (key) {
                    case "age" ->
                            softAssert.assertEquals(String.valueOf(user.age()), value,
                                    "[User ID: " + user.id() + "] Age mismatch!");
                    case "gender" ->
                            softAssert.assertEquals(user.gender(), value,
                                    "[User ID: " + user.id() + "] Gender mismatch!");
                }
            });
        }

        softAssert.assertAll();
        return this;
    }


    public UserClient verifyPagination(int page, int size, int total){
        var userLis = this.response.as(UserListResponse.class);
        Assert.assertEquals(userLis.page(), page);
        Assert.assertEquals(userLis.size(), size);
        Assert.assertEquals(userLis.total(), total);
        return this;
    }
}
