package cl.duoc.app.service;

import cl.duoc.app.client.IWebPayFeignClient;
import cl.duoc.app.model.dto.InitTransactionDto;
import cl.duoc.app.model.dto.InitTransactionResponseDto;
import cl.duoc.app.model.dto.CommitTransactionResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class WebPayService {

    @Autowired
    IWebPayFeignClient iWebPayFeignClient;

    @Value("${api.key.id}")
    private String apiKeyId;
    @Value("${api.key.secret}")
    private String apiKeySecret;

    // Iniciar
    public InitTransactionResponseDto iniciarTransaccion(InitTransactionDto initTransactionDto){
        return iWebPayFeignClient.initTransaction(apiKeyId, apiKeySecret, initTransactionDto);
    }

    public String commitTransaction(String token){
        return iWebPayFeignClient.commitTransaction(apiKeyId,apiKeySecret, token);

    }
    public CommitTransactionResponseDto obtenerTransaction(String token){
        CommitTransactionResponseDto commitTransactionResponseDto = iWebPayFeignClient.obtenerTransaction(apiKeyId,apiKeySecret, token);

        commitTransactionResponseDto.setVci((commitTransactionResponseDto.getVci() == null)?"": commitTransactionResponseDto.getVci());
        return commitTransactionResponseDto;
    }
}