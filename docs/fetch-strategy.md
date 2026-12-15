# AutoLoc – Fetch and Cascade Strategy

| Association | Mapping / owning side | Fetch | Cascade | Justification |
|---|---|---|---|---|
| Contrat → Paiement | @OneToMany / @ManyToOne, Paiement owns FK `contrat_id_contrat` | LAZY | ALL + orphanRemoval | A payment has no meaning without its contract (composition): it is saved and deleted with it. |
| Agence → Vehicule | @OneToMany / @ManyToOne, Vehicule owns FK `agence_id_agence` | LAZY | None | Vehicles survive the deletion of an agency. |
| Agence → Employe | @OneToMany / @ManyToOne, Employe owns FK `agence_id_agence` | LAZY | None | Employees have their own lifecycle. |
| Vehicule ↔ Equipement | @ManyToMany, Vehicule owns join table `vehicule_equipement` | LAZY | None | Equipment is shared between vehicules; `Set` prevents duplicates. |
| Client → Reservation | @OneToMany / @ManyToOne, Reservation owns FK `client_id_client` | LAZY | PERSIST | Saving a new client saves its new reservations; no REMOVE to keep booking history. |
| Reservation → Vehicule | @ManyToOne, Reservation owns FK `vehicule_id_vehicule` | LAZY | None | A vehicle exists independently of its reservations. |
| Reservation ↔ Contrat | @OneToOne, Contrat owns FK `id_reservation` (unique) | LAZY | ALL (Reservation side) | A contract only exists for its reservation; unique enforces 1–0..1. |
| Vehicule → Maintenance | @OneToMany / @ManyToOne, Maintenance owns FK `vehicule_id_vehicule` | LAZY | PERSIST | New maintenance records are saved with the vehicle; history is not deleted. |

## General rules
- **LAZY everywhere**: avoids loading chains of related objects; data needed outside a transaction is loaded with an explicit fetch query or a DTO.
- **Cascade REMOVE only for composition** (child cannot exist without parent).
- **@Getter/@Setter instead of @Data**: avoids infinite recursion in `toString`/`equals`/`hashCode` on bidirectional associations.