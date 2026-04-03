package com.task.aoptask.entity;

import com.task.aoptask.Role;
import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;
    @Column(unique = true, nullable = false)
    private String password;

    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
    private Customer customer;

    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
    private Admin admin;

    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
    private Administrator administrator;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;


}
