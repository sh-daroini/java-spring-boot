package spdasar.sp2.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import spdasar.sp2.data.Bar;

@Configuration
public class BarConfiguration {

  @Bean
  public Bar bar() {
    return new Bar();
  }
}
