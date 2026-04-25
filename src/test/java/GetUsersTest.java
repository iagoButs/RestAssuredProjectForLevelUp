import clients.UserClient;
import dataprovider.UsersDataProvider;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestResultListener;

import java.util.Map;

import static utils.StubsForNegativeCases.stubGetUsersServerError;


@Listeners(TestResultListener.class)
public class GetUsersTest extends BaseTest {
    UserClient userClient;


    @BeforeClass
    public void init(){
        userClient = new UserClient(this.baseUrl);
    }


    @Test(dataProvider = "getAllUsersAndCheckPagination", dataProviderClass = UsersDataProvider.class)
    public void testGetAllUsersAndCheckPagination(String testCaseName, Map<String, String> queryParams, int statusCode, int page, int size, int total ){
        userClient.getUsers(queryParams)
                .verifyStatusCode(statusCode)
                .verifySchema("schemas/user-list-schema.json")
                .verifyPagination(page, size, total)
                .verifyListSize();
    }

    @Test(dataProvider = "filterDataTroughAgeAndGender", dataProviderClass = UsersDataProvider.class)
    public void testFilterDataTroughAgeAndGender(String testCaseName, Map<String, String> queryParams, int statusCode){
        userClient.getUsers(queryParams)
                .verifyStatusCode(statusCode)
                .verifySchema("schemas/user-list-schema.json")
                .verifyFiltersBAgeAndGender(queryParams);
    }

    @Test(dataProvider = "sortDataByAge", dataProviderClass = UsersDataProvider.class)
    public void TestSortDataByAge(String testCaseName, Map<String, String> queryParams, int statusCode){
        userClient.getUsers(queryParams)
                .verifyStatusCode(statusCode)
                .verifySchema("schemas/user-list-schema.json")
                .verifySorting(queryParams)
                .verifyListSize();
    }

    @Test(dataProvider = "sortDataByAge", dataProviderClass = UsersDataProvider.class)
    public void testSortDataByAge(String testCaseName, Map<String, String> queryParams, int statusCode){
        userClient.getUsers(queryParams)
                .verifyStatusCode(statusCode)
                .verifySchema("schemas/user-list-schema.json")
                .verifySorting(queryParams)
                .verifyListSize();
    }

    @Test(dataProvider = "negativeCases", dataProviderClass = UsersDataProvider.class)
    public void testNegativeCases(String testCaseName, Map<String, String> queryParams, int statusCode, String errorMessage){
        userClient.getUsers(queryParams)
                .verifyStatusCode(statusCode)
                .verifyErrorMessage(errorMessage);
    }

    @Test(description = "testInternalServerError_Negative", priority = 6)
    public void internalServerErrorTest(){
        stubGetUsersServerError();
        userClient.getUsers(Map.of())
                .verifyStatusCode(500)
                .verifyErrorMessage("Internal Server Error");

        System.out.println("DB PATH: " + new java.io.File("test_results.db").getAbsolutePath());
    }


}
