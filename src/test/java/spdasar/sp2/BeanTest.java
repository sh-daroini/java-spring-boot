package spdasar.sp2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import spdasar.sp2.data.Foo;

public class BeanTest {

  @Test
  public void testCreateBean() {
    ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfiguration.class);

    Assertions.assertNotNull(context);
  }

  @Test
  public void testGetBean() {
    ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfiguration.class);

    Foo foo1 = context.getBean(Foo.class);
    Foo foo2 = context.getBean(Foo.class);

    Assertions.assertSame(foo1, foo2);
  }
}
