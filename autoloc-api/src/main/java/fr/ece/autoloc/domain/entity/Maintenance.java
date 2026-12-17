package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "maintenance")
public class Maintenance {
    @Id
    @Column(name = "idMaintenance")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long maintenanceId;

    @Column(name = "dateDebut", nullable = false)
    private LocalDate startDate;

    @Column(name = "dateFin")
    private LocalDate endDate;

    @Column(name = "description", nullable = false, length = 300)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVehicule", nullable = false)
    private Vehicle vehicle;
}
