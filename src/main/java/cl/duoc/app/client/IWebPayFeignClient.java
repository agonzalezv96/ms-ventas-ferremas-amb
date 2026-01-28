package cl.duoc.app.client;

import cl.duoc.app.model.dto.InitTransactionDto;
import cl.duoc.app.model.dto.InitTransactionResponseDto;
import cl.duoc.app.model.dto.CommitTransactionResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

// URL base
@FeignClient(name = "svc-webpay", url = "https://webpay3gint.transbank.cl")
public interface IWebPayFeignClient {

    //crear transacción POST
    @PostMapping(path = "/rswebpaytransaction/api/webpay/v1.2/transactions")
    InitTransactionResponseDto initTransaction(
            @RequestHeader("Tbk-Api-Key-Id") String apiKeyId,
            @RequestHeader("Tbk-Api-Key-Secret") String apiKeySecret,
            @RequestBody InitTransactionDto request
    );

    //confirmar transacción PUT
    @PutMapping(path = "/rswebpaytransaction/api/webpay/v1.2/transactions/{token}")
    String commitTransaction(
            @RequestHeader("Tbk-Api-Key-Id") String apiKeyId,
            @RequestHeader("Tbk-Api-Key-Secret") String apiKeySecret,
            @PathVariable("token") String token
    );

    @GetMapping(path = "/rswebpaytransaction/api/webpay/v1.2/transactions/{token}")
    CommitTransactionResponseDto obtenerTransaction(
            @RequestHeader("Tbk-Api-Key-Id") String apiKeyId,
            @RequestHeader("Tbk-Api-Key-Secret") String apiKeySecret,
            @PathVariable("token") String token
    );
}