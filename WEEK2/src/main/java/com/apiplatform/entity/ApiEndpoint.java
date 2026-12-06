package com.apiplatform.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "api_endpoints",
    uniqueConstraints = @UniqueConstraint(columnNames = {"api_id", "path", "http_method"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiEndpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "api_id", nullable = false)
    private Api api;

    @Column(nullable = false, length = 500)
    private String path;

    @Column(name = "http_method", nullable = false, length = 10)
    private String httpMethod;

    @Column(columnDefinition = "TEXT")
    private String description;
}
