package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vehicule")
public class Vehicle {
    @Id
    @Column(name = "idVehicule")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @Column(name = "immatriculation", nullable = false, unique = true, length = 20)
    private String matriculation;

    @Column(name = "marque", nullable = false, length = 50)
    private String brand;

    @Column(name = "modele", nullable = false, length = 50)
    private String model;

    @Column(name = "categorie", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private VehicleCategory category;

    @Column(name = "tarifJournalier", nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyTarif;

    @Column(name = "statut", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private VehicleStatus status;
}
