package com.ecom.service;

import com.ecom.entity.CartEntity;
import com.ecom.entity.CartItem;
import com.ecom.entity.ProductEntity;
import com.ecom.exceptions.ApiGenericException;
import com.ecom.exceptions.ResourceNotFoundException;
import com.ecom.payload.CartDto;
import com.ecom.payload.ProductDto;
import com.ecom.repositories.CartItemRepository;
import com.ecom.repositories.CartRepository;
import com.ecom.repositories.ProductRepository;
import com.ecom.util.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements  CartService
{
    @Autowired
    private CartRepository cartrepo;

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private  CartItemRepository cartItemRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CartDto addProductToCart(Long productId, Integer quantity)
    {
        // step-1 = creating cart / using existing cart

          CartEntity cart = createCart();

        //check if product is present with the productid

        String s=""+productId;
        ProductEntity product = productRepository.findById(productId)
                                          .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", s));


        // create  a cartitem / check if product is already present inside cart/cartitem

        CartItem cartitem =cartItemRepository.findCartItemByProductIdAndCartId(cart.getCartId(), productId);

        if(cartitem != null) // means there is already a product in the cart
        {
            throw new ApiGenericException(product.getProductName()+" is already present in the users cart");
        }

        //check if product quantity ==0

        if(product.getQuantity()==0)
        {
            throw new ApiGenericException(product.getProductName() +" is out of stock");
        }

        //check if product quantity < customer asked quanity

        if (product.getQuantity()<quantity)
        {
            throw new ApiGenericException(" please select the product less than or equal to "+product.getProductId());
        }

        // creating a new cartitem

        CartItem newcartitem = new CartItem();

        newcartitem.setCart(cart);
        newcartitem.setProduct(product);
        newcartitem.setDiscount(product.getDiscount());
        newcartitem.setProductPrice(product.getPrice());
        newcartitem.setQuantity(3);
        cartItemRepository.save(newcartitem);

        //add product to cart

        cart.setCartitems(newcartitem);
        cart.setTotalPrice(cart.getTotalPrice() + (product.getSpecialPrice() * quantity));

        //save cart

        cartrepo.save(cart);

        //convert cart to cartdto

        CartDto cartdto = modelMapper.map(cart , CartDto.class);
        // return cartdto

        return cartdto;

    }

    private CartEntity createCart() {
        CartEntity userCart  = cartrepo.findByUser_Email(authUtil.loggedInEmail());
        if(userCart != null){
            return userCart;
        }

        CartEntity cart = new CartEntity();
        cart.setTotalPrice(0.00);
        cart.setUser(authUtil.loggedInUser());
        CartEntity newCart =  cartrepo.save(cart);

        return newCart;
    }

    @Override
    public List<CartDto> getAllCarts()
    {
        List<CartEntity> carts = cartrepo.findAll();

        if (carts.size() == 0) {
            throw new ApiGenericException("No cart exists");
        }

        List<CartDto> cartdto = carts.stream()
                                        .map(cart -> modelMapper.map(cart , CartDto.class))
                                        .toList();

        return cartdto;
    }

    @Override
    public CartDto getCart(String emailId, Long cartId)
    {
        CartEntity cart = cartrepo.findCartByUserEmailAndCartId(emailId, cartId);
        if(cart == null)
        {
            throw new ResourceNotFoundException("cart","cartId",""+cartId);
        }
        CartDto cartdto = modelMapper.map(cart ,CartDto.class);

        return cartdto;

    }

    @Override
    public CartDto updateProductQuantityInCart(Long productId, Integer userQuantity)
    {
//        ProductEntity product = productRepository.findById(productId)
//                            .orElseThrow(() -> new ResourceNotFoundException("product is not found with the " , "productId = " , ""+productId));
//        String email = authUtil.loggedInEmail();
//        CartEntity cart = cartrepo.findByUser_Email(email);
//        CartItem cartitem = cartItemRepository.findCartItemByProductIdAndCartId(productId , cart.getCartId());
//        cartitem.setQuantity(quantity);
//        cart.setTotalPrice(cart.getTotalPrice() + (product.getSpecialPrice() * quantity));
//        cart.setCartitems(cartitem);


        /*
           1.get the logged in users email/id
           2.get the user cart using email/id
           3.extract cartid from cart
           4.check if product is available for user asked product
           5. check if product quantity ==0
           6.check if product quantity < user aked quantity
           7. fetch cartitem using productid , userid
           8.check if cartitem == null
           10.check if userquantity == 0 then delete the product from cart
           11.add all the details to the cartitem
           12.save cartitem to cartrepository
           13.retrieve the cart from the cartrepository
           14.convert cart --> cartdto
           15 return cartdto

         */

        String email = authUtil.loggedInEmail();
        CartEntity cart = cartrepo.findByUser_Email(email);

        Long cartId = cart.getCartId();

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("product","productId",""+productId));

        if(product.getQuantity()==0)
        {
            throw new ApiGenericException(product.getProductName()+" with productid "+productId +" is out of stock");
        }

        if(product.getQuantity()<userQuantity)
        {
            throw  new ApiGenericException("please select quantity less than or equal to"+product.getQuantity());
        }

        CartItem cartitem = cartItemRepository.findCartItemByProductIdAndCartId(productId , cartId);

        if(cartitem == null)
        {
            throw new ApiGenericException("product is not available in the cart"+product.getProductId()+" "+product.getProductName());
        }

        if(userQuantity<0)
        {
           throw new ApiGenericException("please select the product quantity > 0");
        }

        int newProductQuantity = cartitem.getQuantity()+userQuantity;

        if(userQuantity==0)
        {
            // deleting product from cart
        }
        else
        {
               cartitem.setQuantity(newProductQuantity);
               cartitem.setProductPrice(product.getSpecialPrice());
               cartitem.setDiscount(product.getDiscount());
               cart.setTotalPrice(newProductQuantity*cartitem.getProductPrice());
               cartItemRepository.save(cartitem);
               cartrepo.save(cart);
        }
        /*
            if(updatedItem.getQuantity() == 0){
                cartItemRepository.deleteById(updatedItem.getCartItemId());
            }
         */
        Optional<CartEntity> optionalcart = cartrepo.findById(cartId);
        CartEntity updatedCart = optionalcart.get();

        CartDto cartdto = modelMapper.map(updatedCart , CartDto.class);

        return cartdto;


    }

    @Override
    @Transactional
    public String deleteProductFromCart(Long cartId, Long productId)
    {
        /*
         1.check if  cart is present with cartid
         2. get cartitem with the cartid , productid
         3.check if product is present in the cart/cartitem
         4.from the total cart price remove the products price user want to delete
         5.return string
         */
        CartEntity cart = cartrepo.findById(cartId)
                .orElseThrow(() ->new ResourceNotFoundException("cart","cartid",""+cartId));

        CartItem cartitem = cartItemRepository.findCartItemByProductIdAndCartId(cartId,productId);

        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("product"," productId ",""+productId));

        if(cartitem == null)
        {
            throw new ApiGenericException(product.getProductName() +"is not present in the cart so there is no need to delete");
        }

        cart.setTotalPrice( cart.getTotalPrice() - cartitem.getQuantity() * cartitem.getQuantity() );

        cartrepo.save(cart);

        return product.getProductName() +" is deleted from the cart";
    }
}
