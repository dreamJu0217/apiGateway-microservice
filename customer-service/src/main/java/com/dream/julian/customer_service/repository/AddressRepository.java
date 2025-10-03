package com.dream.julian.customer_service.repository;

import com.dream.julian.customer_service.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
