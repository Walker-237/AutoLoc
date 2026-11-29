package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "contrat")
public class Contract {
    @Id
    @Column(name = "idContrat")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contractId;

    @Column(name = "dateSignature", nullable = false)
    private LocalDate signatureDate;

    @Column(name = "montantTotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "valide", nullable = false)
    private boolean valid;
}
