package com.ecom.service;

import com.ecom.entity.*;
import com.ecom.exceptions.ApiGenericException;
import com.ecom.exceptions.ResourceNotFoundException;
import com.ecom.payload.OrderDto;
import com.ecom.payload.requirementsForOrderPlacingDto;
import com.ecom.repositories.*;
import com.ecom.util.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService
{
    @Autowired
    private AuthUtil authutil;

    @Autowired
    private CartRepository cartrepo;

    @Autowired
    private AddressRepository addressrepo;

    @Autowired
    private PaymentRepository paymentrepo;

    @Autowired
    private OrderItemRepository orderitemrepo;

    @Autowired
    private OrderRepository orderrepo;

    @Autowired
    private ProductRepository productrepo;

    @Autowired
    private CartService cartservice;

    @Autowired
    private ModelMapper modelmapper;

    @Override
    public OrderDto placeorder(requirementsForOrderPlacingDto requirmentsdto)
    {


        //1. get the user by using loggedin user and email using loggedin useremail
        UserEntity user = authutil.loggedInUser();
        String email = authutil.loggedInEmail();  //user.getEmail();

        //3. get the cart using the email of the user
        CartEntity cart = cartrepo.findByUser_Email(email);

        // 4. fetch the addressId from the requerementsDto using addressId fetch the address object from addressrepo
        Long addressId = requirmentsdto.getAddressId();
        Address address = addressrepo.findById(addressId)
                .orElseThrow(()-> new ResourceNotFoundException("address","addressId",""+addressId));

       // 5. create a new order object using all the details leave setting payment , orderitems for later
        Order neworder = new Order();
        neworder.setAddress(address);
        neworder.setEmail(email);
        neworder.setTotalAmount(cart.getTotalPrice());
        neworder.setOrderStatus("ORDER ACCEPTED");

       // 6. extract all the payment details from requirementsDto and strore them in respective strings
        String pgpaymentId = requirmentsdto.getPgPaymentId();
        String pgName = requirmentsdto.getPgName();
        String pgresponseMessage = requirmentsdto.getPgResponseMessage();
        String paymentMethod = requirmentsdto.getPaymentMethod();
        String status = requirmentsdto.getPgStatus();

     // create a new payment object
        PaymentEntity payment = new PaymentEntity();
        payment.setPaymentMethod(paymentMethod);
        payment.setPgPaymentId(pgpaymentId);
        payment.setPgName(pgName);
        payment.setPgResponseMessage(pgresponseMessage);
        payment.setPgStatus(status);


        //set payment in order and order in payment
        neworder.setPayment(payment);
        payment.setOrder(neworder);

        //save order in orderrepo , payment in paymentrepo
        Order savedorder = orderrepo.save(neworder);
        PaymentEntity savedpayment = paymentrepo.save(payment);


        //fetching the cartitems from the cart
        List<CartItem> cartitems = cart.getCartitem();
        if (cartitems.isEmpty()) {
            throw new ApiGenericException("Cart is empty");
        }

        // creating new List<orderitems>
        List<OrderItemEntity> orderItemsList = new ArrayList<>();

        // converting all the cartitems into orderitems each cartitem --> orderitem

        for(CartItem individualCartItem : cartitems)
        {
            // fetching all the details in the individualCartItem and storing them in respective variables
            Integer quantity      = individualCartItem.getQuantity();
            double price          = individualCartItem.getProductPrice();
            double discount       = individualCartItem.getDiscount();
            ProductEntity product = individualCartItem.getProduct();

            // creating new orderItementity object
            OrderItemEntity orderitem = new OrderItemEntity();

            // setting the fetched details of individualCartItem in the orderitem
            orderitem.setDiscount(discount);
            orderitem.setProduct(product);
            orderitem.setQuantity(quantity);
            orderitem.setOrderedProductPrice(price);

            //set which order does this orderitem belong to many-to-one relation
            orderitem.setOrder(savedorder);

            //add the details filled orderitem in the list<OrderItemEntity>
            orderItemsList.add(orderitem);

        }

        // saving the list<OrderItemEntity>/orderitems in the orderitemrepo
        List<OrderItemEntity> savedorderitems = orderitemrepo.saveAll(orderItemsList);

        // saving the all the orderitems in the order object and saving the order in orderrepo
        savedorder.setOrderItems(savedorderitems);
        orderrepo.save(savedorder);

        // updating the stock in product using the cartitems
        cartitems.stream()
                .forEach( individualCartItem ->
                            {
                                // fetching the quantity , to which product object to reduce the quantity
                                Integer quantityOrdered = individualCartItem.getQuantity();
                                ProductEntity product = individualCartItem.getProduct();

                                // reducing the quantity from the product object and saving product in productrepo
                                Integer existingProductQuantity = product.getQuantity();
                                product.setQuantity(existingProductQuantity-quantityOrdered);
                                productrepo.save(product);
                            }
                );

        // emptying the cart deleting all the products from the cart
        cartitems.stream()
                .forEach(individualCartItem ->
                            {
                                // getting cartid , productid
                                Long productId = individualCartItem.getProduct().getProductId();
                                Long cartId = cart.getCartId();

                                // deleting each individualCartItem from cart
                                cartservice.deleteProductFromCart(cartId,productId);


                            }
                        );

        // converting the OrderEntity to OrderDto
        OrderDto orderdto = modelmapper.map(savedorder,OrderDto.class);

        return orderdto;
    }
     /*
             steps
             1. get the user by using loggedin user
             2. get the user email using loggedin user email
             3. get the cart using the email of the user
             4. fetch the addressId from the requerementsDto using addressId fetch the address object from addressrepo
             5. create a new order object using all the details leave setting payment , orderitems for later
             6. extract all the payment details from requirementsDto and strore them in respective strings
             7. now save order in payment and payment in order
             8.save order in orderrepo payment in paymentrepo
             9.fetch the cartitems from the cart
             10.
         */
}
