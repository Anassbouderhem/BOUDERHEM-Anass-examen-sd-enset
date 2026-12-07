package net.bouderhem.anass.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.beneficiaryservice.enums.PersonType;

@AllArgsConstructor
@Getter
public class BeneficiaryCreatedEvent {
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}
