package com.springsecurity.Entity;


import jakarta.persistence.*;
import lombok.Data;

import javax.management.relation.Role;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

@Entity
@Table(name = "customers")
@Data
public class CustomerEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private BigInteger id;

    private String email;

    @Column(name = "pwd")
    private String password;

    /*
    @Column(name = "rol")
    private String role;
    */

    @OneToMany(fetch=FetchType.EAGER)
    @JoinColumn(name = "id_customer")
    private List<RoleEntity> roles;

}
