package fr.ece.autoloc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "client")
public class Client {
    @Id
    @Column(name = "idclient")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    @Column(name = "nom", nullable = false, length = 50)
    private String lastName;

    @Column(name = "prenom", nullable = false, length = 50)
    private String firstName;

    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;

    @Column(name = "telephone", unique = true, nullable = false, length = 50)
    private String phone;

    @Column(name = "numPermis", unique = true, nullable = false, length = 50)
    private String drivingLicenceNumber;

    @Column(name = "dateInscription", nullable = false)
    private LocalDate registrationDate;

    @OneToMany(mappedBy = "client", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
}
