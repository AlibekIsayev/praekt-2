package org.example.kunuz1.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Attach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String original_name;

    @Column(nullable = false)
    private String path;

    @Column(nullable = false)
    private String size;

    @Column(nullable = false)
    private String extension;

    @CreatedDate
    private LocalDateTime created_date = LocalDateTime.now();
}
