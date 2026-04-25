import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utils.DockerController;

import static utils.StubsForNegativeCases.getUserStubsForNegativeCases;
import static utils.StubsForPositiveCases.stubGetAllUsers;


public class BaseTest {
    protected String baseUrl;


    @BeforeSuite
    public void initialisation() {
        DockerController.startWireMock();
        this.baseUrl = DockerController.getBaseUrl();
        stubGetAllUsers();
        getUserStubsForNegativeCases();
    }

    @AfterSuite
    public void tearDown(){
        DockerController.stopWireMock();
    }
}
