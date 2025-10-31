package com.player.player.infrastructure.adapter.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table("players")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerJpaEntity {
    @Id
    private Long id;

    @Column("first_name")
    private String firstName;

    @Column("last_name")
    private String lastName;

    @Column("position")
    private String position;

    @Column("jersey_number")
    private Integer jerseyNumber;

    @Column("birth_date")
    private LocalDate birthDate;

    @Column("team_id")
    private Long teamId;
}