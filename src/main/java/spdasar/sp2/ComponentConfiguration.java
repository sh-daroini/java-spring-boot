package spdasar.sp2;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
        "spdasar.sp2.service",
        "spdasar.sp2.repository"
})
public class ComponentConfiguration {
}
