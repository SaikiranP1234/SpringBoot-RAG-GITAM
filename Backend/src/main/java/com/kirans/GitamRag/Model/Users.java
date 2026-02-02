package com.kirans.GitamRag.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Users {
    @Id
    private String username;
    private String password;


    }

