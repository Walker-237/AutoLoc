package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "agence")
public class Agency {
    @Id
    @Column(name = "idAgence")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    @Column(name = "nom", nullable = false, length = 50)
    private String name;

    @Column(name = "ville", nullable = false, length = 50)
    private String city;

    @Column(name = "adresse", nullable = false, length = 255)
    private String address;

    @Column(name = "telephone", unique = true, nullable = false, length = 50)
    private String phone;

    @OneToMany(mappedBy = "agency", fetch = FetchType.LAZY)
    private List<Vehicle> vehicles = new ArrayList<>();

    @OneToMany(mappedBy = "agency", fetch = FetchType.LAZY)
    private List<Employee> employees = new ArrayList<>();
}
