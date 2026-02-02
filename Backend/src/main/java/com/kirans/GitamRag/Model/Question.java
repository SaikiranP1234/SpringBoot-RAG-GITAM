package com.kirans.GitamRag.Model;

import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Question {
    private String username;
    private int chatId;
    private boolean ragMode;
    private String question;

}
