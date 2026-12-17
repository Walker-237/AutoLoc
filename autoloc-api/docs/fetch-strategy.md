# Fetch and cascade strategy

All associations use `FetchType.LAZY`. `@ManyToOne` and `@OneToOne` are EAGER by default in JPA, so LAZY is set explicitly on them. Loading an entity then does not pull in a chain of related objects. When related data is needed outside a transaction, it should be loaded with an explicit fetch query or a DTO.

| Association | Owning side (foreign key) | Fetch | Cascade | Justification |
|---|---|---|---|---|
| Contract -> Payment | Payment (`contract_id_contrat`) | LAZY | ALL + orphanRemoval | A payment has no life of its own. It is saved with its contract and deleted with it or when removed from the list. |
| Agency -> Vehicle | Vehicle (`id_agence`) | LAZY | none | A vehicle still exists if its agency is deleted, so deletion must not cascade. |
| Agency -> Employee | Employee (`id_agence`) | LAZY | none | Employees are managed on their own. Deleting an agency must not delete people. |
| Vehicle <-> Equipment | Vehicle (join table `vehicle_equipment`) | LAZY | none | Equipment is shared between vehicles, so removing one vehicle must not remove it. A `Set` avoids duplicates. |
| Client -> Reservation | Reservation (`idclient`) | LAZY | PERSIST | A new reservation attached to a new client is saved with it. Deleting a client does not delete reservations. |
| Reservation -> Vehicle | Reservation (`id_vehicule`) | LAZY | none | A reservation only refers to a vehicle. The vehicle outlives the reservation. |
| Reservation <-> Contract | Contract (`id_reservation`, unique) | LAZY | ALL (from Reservation) | A contract only exists because of a reservation, so it follows its lifecycle. The unique column enforces 1 to 0..1. |
| Vehicle -> Maintenance | Maintenance (`id_vehicule`) | LAZY | PERSIST | Maintenance records are created with the vehicle but are not removed automatically. |

## Notes
- In every `@OneToMany` / `@OneToOne` inverse side, `mappedBy` points to the field name on the owning side. This avoids an extra join table.
- Lombok `@Data` is not used on entities, only `@Getter` / `@Setter`, to avoid infinite recursion in `toString`, `equals` and `hashCode` on bidirectional links.
- `Contract.addPayment()` / `removePayment()` keep both sides of the relationship in sync.

## LAZY vs EAGER on Contract -> Payment
Observed with `ContractPaymentFetchTest` (a contract with two payments, reloaded with `em.find`), SQL read from the console.

| | `em.find(Contract)` | `getPayments().size()` |
|---|---|---|
| LAZY | one `select` on `contrat` only | a second `select` on `paiement` where `contract_id_contrat=?` |
| EAGER | one `select` on `contrat` with a `left join paiement` | no new query, payments are already loaded |

- With LAZY, reading a contract is cheap and the payments are only queried when the list is used. The cost is that the list must be read inside an open transaction, otherwise Hibernate throws `LazyInitializationException`.
- With EAGER, every read of a contract also loads all its payments, even when only the contract fields are needed. This becomes costly as the number of payments grows, and the `left join` repeats the contract columns on every payment row.
- LAZY is kept for `Contract -> Payment`. When the payments are needed outside a transaction, an explicit fetch query or a DTO should be used.
