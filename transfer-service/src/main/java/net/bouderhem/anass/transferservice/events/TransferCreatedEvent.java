package net.bouderhem.anass.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.transferservice.enums.TransferStatus;
import net.bouderhem.anass.transferservice.enums.TransferType;

import java.time.LocalDateTime;


@AllArgsConstructor
@Getter
public class TransferCreatedEvent {
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private Double amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;
}
