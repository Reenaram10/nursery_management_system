package com.nursery.management.service;

import com.nursery.management.model.AppUser;
import com.nursery.management.model.Customer;
import com.nursery.management.repository.UserRepository;
import com.nursery.management.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public AppUser registerUser(AppUser user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        AppUser savedUser = userRepository.save(user);

        if ("CUSTOMER".equalsIgnoreCase(user.getRole())) {
            Customer customer = new Customer();
            customer.setName(user.getFullName());
            customer.setContact(user.getContact());
            customer.setAddress(user.getAddress());
            customer.setEmail(user.getEmail());
            customerRepository.save(customer);
        }

        return savedUser;
    }

    public List<AppUser> getAllUsers() {
        return userRepository.findAll();
    }
}
