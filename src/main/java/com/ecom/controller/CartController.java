package com.ecom.controller;

import com.ecom.entity.CartEntity;
import com.ecom.payload.CartDto;

import com.ecom.repositories.CartRepository;
import com.ecom.service.CartService;
import com.ecom.util.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.bind.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CartController
{
    @Autowired
    private CartService cartService;

    @Autowired
    private AuthUtil authutil;

    @Autowired
    private CartRepository cartrepo;

    @Autowired
    private ModelMapper modelmapper;

    @PostMapping("/carts/products/{productId}/quantity/{quantity}")
    public ResponseEntity<CartDto> addProductToCart(@PathVariable Long productId , @PathVariable Integer quantity)
    {
        CartDto cartDTO = cartService.addProductToCart(productId, quantity);
        return new ResponseEntity<>(cartDTO ,HttpStatus.OK);
    }

    @GetMapping("/carts/getusercart")
    public ResponseEntity<CartDto> getCart()
    {
        String email = authutil.loggedInEmail();
        CartEntity cartentity = cartrepo.findByUser_Email(email);
        CartDto cartdto = modelmapper.map(cartentity , CartDto.class);
        return new ResponseEntity<>(cartdto ,HttpStatus.OK);
    }

    @GetMapping("/carts/getallusers/carts")
    public ResponseEntity<List<CartDto>> getAllUsersCarts()
    {
        List<CartDto> cartdtos = cartService.getAllCarts();
        return new ResponseEntity<>(cartdtos,HttpStatus.FOUND);
    }





}
