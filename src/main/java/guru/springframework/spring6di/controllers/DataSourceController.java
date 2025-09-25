package guru.springframework.spring6di.controllers;

import guru.springframework.spring6di.services.datasource.DataSourceInformer;
import org.springframework.stereotype.Component;

@Component
public class DataSourceController {

    private final DataSourceInformer dataSourceInformer;

    public DataSourceController(DataSourceInformer dataSourceInformer) {
        this.dataSourceInformer = dataSourceInformer;
    }

    public String getDataSourceInfo(){
        return dataSourceInformer.getDataSourceInfo();
    }
}
