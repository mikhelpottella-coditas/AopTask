package com.task.aoptask.controller;

import com.task.aoptask.dto.RequestOrderbyUser;
import com.task.aoptask.entity.Customer;
import com.task.aoptask.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/register")
    public Customer registerCustomer(@RequestBody Customer customer) {
        return customerService.registerCustomer(customer);
    }

    @PatchMapping("/createOrder/{id}")
    public void createOrder(@PathVariable Long id, @RequestBody RequestOrderbyUser orderbyUser){
         customerService.createOrder(id,orderbyUser);
    }


    @PatchMapping("/cancleOrder/{id}/{orderId}")
    public void cancleOrder(@PathVariable Long id,@PathVariable Long orderId){
        customerService.cancleOrder(id,orderId);
    }
}
