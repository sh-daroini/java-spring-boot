package spdasar.sp2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import spdasar.sp2.data.Bar;
import spdasar.sp2.data.Foo;

@Configuration
public class BarConfiguration {

  @Bean
  public Bar bar() {
    return new Bar();
  }
}
