package net.bouderhem.anass.beneficiaryservice.commands.controllers;

import net.bouderhem.anass.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.bouderhem.anass.beneficiaryservice.commands.dtos.CreateBeneficiaryRequest;
import net.bouderhem.anass.beneficiaryservice.commands.dtos.CreateBeneficiaryResponse;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
public class BeneficiaryCommandController {
    private CommandGateway commandGateway;

    public BeneficiaryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<CreateBeneficiaryResponse> create(@RequestBody CreateBeneficiaryRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.<String>send(new CreateBeneficiaryCommand(
                id,
                request.nom(),
                request.prenom(),
                request.rib(),
                request.type()
        )).thenApply(CreateBeneficiaryResponse::new);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", String.valueOf(exception.getMessage())));
    }
}
