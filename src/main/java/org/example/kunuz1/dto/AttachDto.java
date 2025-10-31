package org.example.kunuz1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttachDto {

    private String original_name;

    @Column(nullable = false)
    private String path;

    @Column(nullable = false)
    private String size;

    @Column(nullable = false)
    private String extension;
}
