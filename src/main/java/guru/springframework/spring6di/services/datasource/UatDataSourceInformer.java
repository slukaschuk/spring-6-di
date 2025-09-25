package guru.springframework.spring6di.services.datasource;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("UAT")
@Service("uatDataSourceInformer")
public class UatDataSourceInformer implements DataSourceInformer {

    @Override
    public String getDataSourceInfo() {
        return "UAT DB";
    }
}
