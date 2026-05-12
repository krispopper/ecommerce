package com.kristian.eccomerce.demo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kristian.eccomerce.demo.domain.entities.User;

@Repository
public interface UsersRepository extends JpaRepository<User, Long>{

}
