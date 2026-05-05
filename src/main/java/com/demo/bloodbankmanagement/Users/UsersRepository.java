package com.demo.bloodbankmanagement.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users,Integer>{
	
    @Query("SELECT u FROM Users u WHERE u.username = :input OR u.mail = :input OR CAST(u.phonenumber AS string)= :input")
    Users findByIdentifier(@Param("input") String input);
    
}
