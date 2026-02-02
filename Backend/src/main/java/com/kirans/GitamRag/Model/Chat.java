package com.kirans.GitamRag.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Chat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    private Users user;
    private String chatName;
}
