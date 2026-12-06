package com.apiplatform.entity;

import com.apiplatform.enums.RateLimitAlgorithm;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rate_limit_policies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RateLimitPolicy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "api_id", nullable = false, unique = true)
    private Api api;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private RateLimitAlgorithm algorithm = RateLimitAlgorithm.FIXED_WINDOW;

    @Column(name = "request_limit", nullable = false)
    @Builder.Default
    private int requestLimit = 100;

    @Column(name = "window_seconds", nullable = false)
    @Builder.Default
    private int windowSeconds = 60;
}
