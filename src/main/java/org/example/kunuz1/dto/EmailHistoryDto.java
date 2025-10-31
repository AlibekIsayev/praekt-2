package org.example.kunuz1.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmailHistoryDto {

    private String messange;
    @Column(nullable = false, unique = true)
    private String email;

    public String getMessage() {


    }
}
