package com.aababou.FoodApp.auth_users.entity;

/*
author otman
    */

import com.aababou.FoodApp.cart.entity.Cart;
import com.aababou.FoodApp.order.entity.Order;
import com.aababou.FoodApp.payment.entity.Payment;
import com.aababou.FoodApp.review.entity.Review;
import com.aababou.FoodApp.roles.entity.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Password is Required")
    private String password;
    private String phoneNumber;

    private  String profileUrl;
    private String address;
    private boolean isActive;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
          name ="users_role",
          joinColumns = @JoinColumn(name = "user_id"),
          inverseJoinColumns = @JoinColumn(name = "role_id")

  )
   private List<Role> roles;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
  private List<Order> orders;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Review> reviews;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Payment> payments;

  @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Cart cart;

  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;




    /*
    Why Builder
    insteaed of
    User user = new User()

    User user = User.builder().
            name()
            .email()
            .build();

    * */
}
