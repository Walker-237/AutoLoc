package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idReservation", unique = true)
    private Reservation reservation;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        payments.add(payment);
        payment.setContract(this);
    }

    public void removePayment(Payment payment) {
        payments.remove(payment);
        payment.setContract(null);
    }
}
