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
@Table(name = "paiement")
public class Payment {
    @Id
    @Column(name = "idPaiement")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @Column(name = "datePaiement", nullable = false)
    private LocalDate paymentDate;

    @Column(name = "montant", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "modePaiement", nullable = false, length = 20)
    private PaymentMode paymentMode;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;
}
