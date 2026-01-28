package cl.duoc.app.controller;

import cl.duoc.app.model.dto.InitTransactionDto;
import cl.duoc.app.model.dto.InitTransactionResponseDto;
import cl.duoc.app.model.dto.CommitTransactionResponseDto;
import cl.duoc.app.service.WebPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @PostMapping("/init-transaction")
    public InitTransactionResponseDto initTransaction(@RequestBody InitTransactionDto dto){
        return webPayService.iniciarTransaccion(dto);
    }

    @PutMapping("/commit-transaction/{token}")
    public String commitTransaction(@PathVariable("token") String token){
        return webPayService.commitTransaction(token);
    }

    @GetMapping("/obtener-transaction/{token}")
    public CommitTransactionResponseDto obtenerTransaction(@PathVariable("token")String token){
        return webPayService.obtenerTransaction(token);
    }
}