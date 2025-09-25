package guru.springframework.spring6di.services.datasource;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("QA")
@Service
public class QaDataSourceInformer implements DataSourceInformer {

    @Override
    public String getDataSourceInfo() {
        return "QA DB";
    }
}
