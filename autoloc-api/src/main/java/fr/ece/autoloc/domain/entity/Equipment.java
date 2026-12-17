package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "equipement")
public class Equipment {
    @Id
    @Column(name = "idEquipement")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long equipmentId;

    @Column(name = "libelle", unique = true, nullable = false, length = 50)
    private String label;

    @ManyToMany(mappedBy = "equipments", fetch = FetchType.LAZY)
    private Set<Vehicle> vehicles = new HashSet<>();
}
