package net.bouderhem.anass.transferservice.commands.dtos;

import net.bouderhem.anass.transferservice.enums.TransferType;

public record CreateTransferRequest(
        String beneficiaryId,
        String sourceRib,
        Double amount,
        String description,
        TransferType type
) {
}
