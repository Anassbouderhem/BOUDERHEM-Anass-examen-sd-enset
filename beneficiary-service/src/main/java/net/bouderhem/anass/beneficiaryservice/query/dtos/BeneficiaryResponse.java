package net.bouderhem.anass.beneficiaryservice.query.dtos;

import net.bouderhem.anass.beneficiaryservice.enums.PersonType;

public record BeneficiaryResponse(String id,
                                  String nom,
                                  String prenom,
                                  String rib,
                                  PersonType type) {
}
