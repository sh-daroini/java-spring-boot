package spdasar.sp2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import spdasar.sp2.repository.CategoryRepository;
import spdasar.sp2.repository.CustomerRepository;
import spdasar.sp2.repository.ProductRepository;
import spdasar.sp2.service.CategoryService;
import spdasar.sp2.service.CustomerService;
import spdasar.sp2.service.ProductService;

public class ComponentTest {
  private ConfigurableApplicationContext applicationContext;

  @BeforeEach
  void setUp() {
    applicationContext = new AnnotationConfigApplicationContext(ComponentConfiguration.class);
    applicationContext.registerShutdownHook();
  }

  @Test
  void testService() {
    ProductService productService1 = applicationContext.getBean(ProductService.class);
    ProductService productService2 = applicationContext.getBean("productService", ProductService.class);

    Assertions.assertSame(productService1, productService2);
  }

  @Test
  void testConstructorDI() {
    ProductService productService = applicationContext.getBean(ProductService.class);
    ProductRepository productRepository = applicationContext.getBean(ProductRepository.class);

    Assertions.assertSame(productRepository, productService.getProductRepository());
  }

  @Test
  void testSetterDI() {
    CategoryService categoryService = applicationContext.getBean(CategoryService.class);
    CategoryRepository categoryRepository = applicationContext.getBean(CategoryRepository.class);

    Assertions.assertSame(categoryRepository, categoryService.getCategoryRepository());
  }

  @Test
  void testFieldDI() {
    CustomerService customerService = applicationContext.getBean(CustomerService.class);
    CustomerRepository customerRepository = applicationContext.getBean(CustomerRepository.class);

    Assertions.assertSame(customerRepository, customerService.getCustomerRepository());
  }
}
