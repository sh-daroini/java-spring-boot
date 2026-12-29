package spdasar.sp2.service;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import spdasar.sp2.repository.CustomerRepository;

@Component
public class CustomerService {
  @Getter
  @Autowired
  private CustomerRepository customerRepository;
}
