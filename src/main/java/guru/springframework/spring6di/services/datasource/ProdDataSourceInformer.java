package guru.springframework.spring6di.services.datasource;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("PROD")
@Service("prodDataSourceInformer")
public class ProdDataSourceInformer implements DataSourceInformer {

    @Override
    public String getDataSourceInfo() {
        return "PROD DB";
    }
}
