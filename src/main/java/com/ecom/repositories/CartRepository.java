package com.ecom.repositories;

import com.ecom.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<CartEntity, Long>
{

    //CartEntity findCartByEmail(String s);

    // Option 2 - use derived query
    CartEntity findByUser_Email(String email);

    //CartEntity findCartByEmailAndCartId(String emailId, Long cartId);

    CartEntity findCartByUserEmailAndCartId(String emailId, Long cartId);
}
