package dataprovider;

import org.testng.annotations.DataProvider;

import java.util.Map;

public class UsersDataProvider {
    @DataProvider(name = "filterDataTroughAgeAndGender")
    public Object[][] filterDataTroughAgeAndGender() {
        return new Object[][]{
                {"testFilterByAge_Positive", Map.of("age", "30"), 200},
                {"testFilterByGender_Positive",  Map.of("gender", "male"), 200 },
                { "testFilterByAgeAndGender_Positive", Map.of("age", "25", "gender", "female"), 200 }
        };
    }

    @DataProvider(name = "sortDataByAge")
    public Object[][] sortDataByAge() {
        return new Object[][]{
                {"testSortUsersByAgeAsc_Positive", Map.of("sortBy", "age", "order", "asc"), 200},
                {"testSortUsersByAgeDesc_Positive",  Map.of("sortBy", "age", "order", "desc"), 200 },
        };
    }

    @DataProvider(name = "getAllUsersAndCheckPagination")
    public Object[][] getAllUsersAndCheckPagination() {
        return new Object[][]{
                {"testGetAllUsers_Positive", Map.of(), 200, 1, 2, 3},
                {"testPagination_Positive",  Map.of("page", "1", "size", "1"), 200, 1, 1, 3 },
                { "testFilterWithPagination_Positive", Map.of("age", "30", "page", "1", "size", "1"), 200, 1, 1, 1 }
        };
    }

    @DataProvider(name = "negativeCases")
    public Object[][] negativeCases() {
        return new Object[][]{
                {"testInvalidAge_Negative", Map.of( "age", "-1"), 400, "Invalid age value"},
                {"testInvalidGender_Negative", Map.of( "gender", "unknown"), 422, "Unprocessable Entity"},
                {"testInvalidSortField_Negative", Map.of( "sortBy", "kaci"), 400, "Invalid sortBy parameter"},
                {"testInvalidPagination_Negative", Map.of( "page", "0"), 400, "Page index must be greater than 0"},
        };
    }

}
