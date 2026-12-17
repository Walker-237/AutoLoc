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
<!-- Fill in with your own observations after testing -->
- With LAZY, loading a contract runs one `select` on `contrat`. Payments are loaded only when `getPayments()` is called.
- With EAGER, payments are loaded together with the contract on every read.
