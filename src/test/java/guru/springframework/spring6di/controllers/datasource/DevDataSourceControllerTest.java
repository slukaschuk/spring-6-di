package guru.springframework.spring6di.controllers.datasource;

import guru.springframework.spring6di.controllers.DataSourceController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("DEV")
@SpringBootTest
class DevDataSourceControllerTest {

    @Autowired
    DataSourceController dataSourceController;

    @Test
    void getDataSourceInfo() {
        var dataSourceInfo = dataSourceController.getDataSourceInfo();
        System.out.println("DataSourceInfo:" + dataSourceInfo);
        Assertions.assertEquals("DEV DB", dataSourceInfo);
        Assertions.assertNotEquals("PROD DB", dataSourceInfo);
    }
}