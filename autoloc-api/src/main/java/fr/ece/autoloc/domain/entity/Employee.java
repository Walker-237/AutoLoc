package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employe")
public class Employee {
    @Id
    @Column(name = "idEmploye")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(name = "nom", nullable = false, length = 50)
    private String lastName;

    @Column(name = "prenom", nullable = false, length = 50)
    private String firstName;

    @Column(name = "role", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private EmployeeRole role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAgence")
    private Agency agency;
}
