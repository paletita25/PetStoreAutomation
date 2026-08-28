package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "usernames")
    public Object[][] getData(){
        return new Object[][]{{"username1"}, {"username2"}, {"username3"}};
    }
}
