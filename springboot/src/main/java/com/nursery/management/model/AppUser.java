package com.nursery.management.model;

import jakarta.persistence.*;

@Entity
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;
    private String password;
    private String role;
    private String fullName;
    private String contact;
    private String address;
    private String email;

    public AppUser() {
    }

    public AppUser(String username, String password, String role, String fullName, String contact, String address,
            String email) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
        this.contact = contact;
        this.address = address;
        this.email = email;
    }

    public static AppUserBuilder builder() {
        return new AppUserBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static class AppUserBuilder {
        private String username;
        private String password;
        private String role;
        private String fullName;
        private String contact;
        private String address;
        private String email;

        public AppUserBuilder username(String username) {
            this.username = username;
            return this;
        }

        public AppUserBuilder password(String password) {
            this.password = password;
            return this;
        }

        public AppUserBuilder role(String role) {
            this.role = role;
            return this;
        }

        public AppUserBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public AppUserBuilder contact(String contact) {
            this.contact = contact;
            return this;
        }

        public AppUserBuilder address(String address) {
            this.address = address;
            return this;
        }

        public AppUserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public AppUser build() {
            return new AppUser(username, password, role, fullName, contact, address, email);
        }
    }
}
