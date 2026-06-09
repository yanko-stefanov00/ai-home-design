package com.homeai.interior_ai.user;

import jakarta.persistence.*;

import lombok.*;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
public class User {

    @Id

    @GeneratedValue

    private UUID id;

    private String email;

    private String passwordHash;

    private String plan;

}
