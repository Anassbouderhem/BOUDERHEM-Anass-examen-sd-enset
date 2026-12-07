package net.bouderhem.anass.transferservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class CreateTransferCommand {
    @TargetAggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private Double amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
}
