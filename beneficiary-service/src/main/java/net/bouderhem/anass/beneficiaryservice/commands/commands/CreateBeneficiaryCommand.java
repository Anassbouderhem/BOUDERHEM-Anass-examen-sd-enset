package net.bouderhem.anass.beneficiaryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private PersonType type;
}
