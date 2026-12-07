package net.bouderhem.anass.transferservice.commands.aggregates;

import net.bouderhem.anass.transferservice.commands.commands.CreateTransferCommand;
import net.bouderhem.anass.transferservice.enums.TransferStatus;
import net.bouderhem.anass.transferservice.enums.TransferType;
import net.bouderhem.anass.transferservice.events.TransferCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class TransferAggregate {
    private static final double MIN_AMOUNT = 100.0;

    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private Double amount;
    private TransferType type;
    private TransferStatus status;

    protected TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (isBlank(command.getBeneficiaryId())) {
            throw new IllegalArgumentException("L'identifiant du beneficiaire est obligatoire");
        }
        if (isBlank(command.getSourceRib())) {
            throw new IllegalArgumentException("Le RIB du compte debite est obligatoire");
        }
        if (command.getType() == null) {
            throw new IllegalArgumentException("Le type de virement est obligatoire");
        }
        if (command.getAmount() == null || command.getAmount() <= MIN_AMOUNT) {
            throw new IllegalArgumentException("Le montant doit etre strictement superieur a 100 DH");
        }
        if (simulateGetBalance(command.getSourceRib()) < command.getAmount()) {
            throw new IllegalArgumentException("Solde insuffisant pour le compte " + command.getSourceRib());
        }

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                TransferStatus.PENDING
        ));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.sourceRib = event.getSourceRib();
        this.amount = event.getAmount();
        this.type = event.getType();
        this.status = event.getStatus();
    }

    private double simulateGetBalance(String rib) {
        return 1000.0 + Math.random() * (100000.0 - 1000.0);
    }
    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
