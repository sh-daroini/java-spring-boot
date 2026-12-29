package spdasar.sp2;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import spdasar.sp2.configuration.BarConfiguration;
import spdasar.sp2.configuration.FooConfiguration;

@Configuration
@Import({
        FooConfiguration.class,
        BarConfiguration.class
})
public class MainConfiguration {
}
