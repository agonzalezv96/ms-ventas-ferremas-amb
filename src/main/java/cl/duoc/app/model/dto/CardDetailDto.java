package cl.duoc.app.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CardDetailDto {

    @JsonProperty("card_number")
    private String cardNumber;

}
