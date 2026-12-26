package spdasar.sp2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import spdasar.sp2.data.Foo;

@Slf4j
@Configuration
public class ScopeConfiguration {

  @Bean
  @Scope("prototype")
  public Foo foo() {
    log.info("create -- ScopeConfiguration.foo()");
    return new Foo();
  }
}
