package net.bouderhem.anass.transferservice.commands.controllers;

import net.bouderhem.anass.transferservice.commands.commands.CreateTransferCommand;
import net.bouderhem.anass.transferservice.commands.dtos.CreateTransferRequest;
import net.bouderhem.anass.transferservice.commands.dtos.CreateTransferResponse;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands")
public class TransferCommandController {

    private CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/transfers/create")
    public CompletableFuture<CreateTransferResponse> create(@RequestBody CreateTransferRequest request) {
        String id = UUID.randomUUID().toString();
        return commandGateway.<String>send(new CreateTransferCommand(
                id,
                request.beneficiaryId(),
                request.sourceRib(),
                request.amount(),
                request.description(),
                LocalDateTime.now(),
                request.type()
        )).thenApply(CreateTransferResponse::new);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", String.valueOf(exception.getMessage())));
    }
}
