package cl.duoc.app.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class InitTransactionResponseDto {
    private String token;
    private String url;
}
