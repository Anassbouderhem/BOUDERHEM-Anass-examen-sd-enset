package net.bouderhem.anass.beneficiaryservice.query.handlers;

import net.bouderhem.anass.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.bouderhem.anass.beneficiaryservice.query.dtos.BeneficiaryListResponse;
import net.bouderhem.anass.beneficiaryservice.query.dtos.BeneficiaryResponse;
import net.bouderhem.anass.beneficiaryservice.query.entities.Beneficiary;
import net.bouderhem.anass.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.bouderhem.anass.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import net.bouderhem.anass.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryProjection {
    private BeneficiaryRepository repository;

    public BeneficiaryProjection(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        repository.save(new Beneficiary(
                event.getId(),
                event.getNom(),
                event.getPrenom(),
                event.getRib(),
                event.getType()
        ));
    }

    @QueryHandler
    public BeneficiaryListResponse handle(GetAllBeneficiariesQuery query) {
        return new BeneficiaryListResponse(
                repository.findAll().stream().map(this::toResponse).toList()
        );
    }

    @QueryHandler
    public BeneficiaryResponse handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.getId())
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Beneficiaire introuvable : " + query.getId()));
    }

    private BeneficiaryResponse toResponse(Beneficiary b) {
        return new BeneficiaryResponse(b.getId(), b.getNom(), b.getPrenom(), b.getRib(), b.getType());
    }
}
