package net.bouderhem.anass.beneficiaryservice.query.controllers;

import net.bouderhem.anass.beneficiaryservice.query.dtos.BeneficiaryListResponse;
import net.bouderhem.anass.beneficiaryservice.query.dtos.BeneficiaryResponse;
import net.bouderhem.anass.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.bouderhem.anass.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class BeneficiaryQueryController {
    private QueryGateway queryGateway;

    public BeneficiaryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/beneficiaries")
    public CompletableFuture<BeneficiaryListResponse> getAll() {
        CompletableFuture<BeneficiaryListResponse> response = queryGateway.query(
                new GetAllBeneficiariesQuery("*"),
                ResponseTypes.instanceOf(BeneficiaryListResponse.class)
        );
        return response;
    }

    @GetMapping("/beneficiaries/{id}")
    public CompletableFuture<BeneficiaryResponse> getById(@PathVariable String id) {
        CompletableFuture<BeneficiaryResponse> response = queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryResponse.class)
        );
        return response;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", String.valueOf(exception.getMessage())));
    }
}
