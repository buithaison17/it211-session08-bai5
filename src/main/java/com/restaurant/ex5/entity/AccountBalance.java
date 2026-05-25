package com.restaurant.ex5.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountBalance {

    @Id
    private String username;

    private Double cashAvailable;
}