package org.northernarc.springdata.repository;

import org.northernarc.springdata.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
