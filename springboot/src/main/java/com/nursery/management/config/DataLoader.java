package com.nursery.management.config;

import com.nursery.management.model.AppUser;
import com.nursery.management.model.Customer;
import com.nursery.management.repository.UserRepository;
import com.nursery.management.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

        @Autowired
        private UserRepository userRepository;

        @Autowired
        private CustomerRepository customerRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Override
        public void run(String... args) throws Exception {
                if (userRepository.count() == 0) {
                        // ... existing users ...
                        AppUser admin = AppUser.builder()
                                        .username("admin")
                                        .password(passwordEncoder.encode("admin123"))
                                        .role("ADMIN")
                                        .fullName("System Administrator")
                                        .build();
                        userRepository.save(admin);

                        AppUser staff = AppUser.builder()
                                        .username("staff")
                                        .password(passwordEncoder.encode("staff123"))
                                        .role("STAFF")
                                        .fullName("Nursery Staff")
                                        .build();
                        userRepository.save(staff);
                }

                if (customerRepository.count() == 0) {
                        // ... existing customers ...
                        customerRepository.save(
                                        new Customer("John Doe", "1234567890", "123 Maple St", "john@example.com"));
                        customerRepository.save(
                                        new Customer("Jane Smith", "0987654321", "456 Oak Ave", "jane@example.com"));
                }
        }
}
