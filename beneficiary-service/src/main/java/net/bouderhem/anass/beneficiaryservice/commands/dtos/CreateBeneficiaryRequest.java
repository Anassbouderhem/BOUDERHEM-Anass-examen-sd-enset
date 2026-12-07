package net.bouderhem.anass.beneficiaryservice.commands.dtos;

import net.bouderhem.anass.beneficiaryservice.enums.PersonType;

public record CreateBeneficiaryRequest(
        String nom,
        String prenom,
        String rib,
        PersonType type) {
}
