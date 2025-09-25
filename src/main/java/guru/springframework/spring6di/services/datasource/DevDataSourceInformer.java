package guru.springframework.spring6di.services.datasource;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"DEV", "default"})
@Service("devDataSourceInformer")
public class DevDataSourceInformer implements DataSourceInformer {

    @Override
    public String getDataSourceInfo() {
        return "DEV DB";
    }
}
