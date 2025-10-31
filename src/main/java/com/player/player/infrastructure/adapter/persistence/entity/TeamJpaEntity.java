package com.player.player.infrastructure.adapter.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("teams")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamJpaEntity {
    @Id
    private Long id;

    @Column("name")
    private String name;

    @Column("city")
    private String city;

    @Column("founded_date")
    private LocalDateTime foundedDate;
}