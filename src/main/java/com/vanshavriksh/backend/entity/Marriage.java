package com.vanshavriksh.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "marriages")
public class Marriage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member1_id", nullable = false)
    private Long member1Id;

    @Column(name = "member2_id", nullable = false)
    private Long member2Id;

    @Column(name = "marriage_date")
    private LocalDate marriageDate;

    @Column(name = "active_status", nullable = false)
    private boolean activeStatus = true;
}
