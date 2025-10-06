package com.codingshuttle.projects.airbnb.entity;

import com.codingshuttle.projects.airbnb.enums.Roles;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name="user_table")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;


    private String name;

    @ElementCollection(fetch=FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<Roles> role;
}


// @ElementCollection(fetch=FetchType.EAGER) this will create other table with roles , one to many mapping