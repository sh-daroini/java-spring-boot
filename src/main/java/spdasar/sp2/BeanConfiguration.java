package spdasar.sp2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import spdasar.sp2.data.Foo;

@Slf4j
@Configuration
public class BeanConfiguration {

  @Bean
  public Foo foo() {
    log.info("Bean foo created");
    return new Foo();
  }

}
