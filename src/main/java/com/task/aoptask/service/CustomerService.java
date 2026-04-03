package com.task.aoptask.service;

import com.task.aoptask.dao.CustomerRepo;
import com.task.aoptask.dao.OrderRepo;
import com.task.aoptask.dao.ProductRepo;
import com.task.aoptask.dto.RequestOrderbyUser;
import com.task.aoptask.entity.Customer;
import com.task.aoptask.entity.Orders;
import com.task.aoptask.entity.Products;
import com.task.aoptask.entity.User;
import com.task.aoptask.exception.CustomException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.task.aoptask.Role.CUSTOMER;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final  UserService userService;
    private final CustomerRepo customerRepo;
    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;


    public Customer registerCustomer(Customer customer) {
        customer.getUser().setRole(CUSTOMER);
        customerRepo.save(customer);
        return customer;
    }

    public void createOrder(Long id, RequestOrderbyUser orderbyUser) {

        Customer customer = customerRepo.findById(id).orElseThrow();
        Orders orders = orderbyUser.getOrders();


        List<Products> products = orders.getProducts();
        products.forEach(p->{
            productRepo.save(p);
        });

        orderRepo.save(orders);
        customer.addOrder(orders);
        customerRepo.save(customer);
    }

    public void cancleOrder(Long id, Long orderId) {


        Customer customer = customerRepo.findById(id).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"user not found"));

        Orders orders = orderRepo.findById(orderId).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"order not found"));

        customer.setOrders(null);

        orderRepo.delete(orders);

    }
}
