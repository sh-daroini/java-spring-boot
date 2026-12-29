package spdasar.sp2;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
        "spdasar.sp2.configuration"
})
public class ScanConfiguration {
}
