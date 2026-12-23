package com.eazybytes.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
        name = "Response",
        description = "Schema to hold HTTP Status code and status message"
)
public record ResponseDTO(String statusCode , String statusMessage)  {

}
