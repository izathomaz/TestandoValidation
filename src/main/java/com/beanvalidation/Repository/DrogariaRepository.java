package com.beanvalidation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.beanvalidation.Entities.Drogaria;

@Repository
public interface DrogariaRepository extends JpaRepository<Drogaria, Long> {

}
