package org.example.kunuz1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
 
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false, unique = true)
    private String content;
    @Column(nullable = false)
    private Integer shared_count;
    @Column(nullable = false)
    private String image_id;
    @ManyToMany
    private List<Region> region;
    @ManyToMany
    private List<Category> category;
    @Column(nullable = false)
    private Integer moderatorid;
    @Column(nullable = false)
    private Integer publisher_id;
    @CreatedDate
    private LocalDateTime created_date;
    @CreatedDate
    private LocalDateTime publisher_date;
    private boolean visible;
    @Column(nullable = false)
    private Integer visible_count;


}
