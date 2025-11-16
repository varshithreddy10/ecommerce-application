package com.ecom.repositories;

import com.ecom.entity.Address;
import com.ecom.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AddressRepository extends JpaRepository<Address , Long>
{

    Address findByUsers(UserEntity user);

//    // or custom query
//    @Query("SELECT a FROM Address a WHERE a.user.userId = :userId")
//    Address findByUserId(@Param("userId") Long userId);
}
