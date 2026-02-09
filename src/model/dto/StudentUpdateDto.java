package model.dto;

import java.net.Inet4Address;
import java.time.LocalDate;

public record StudentUpdateDto(
        String userName,
        String email,
        String password,
        String profile,
        LocalDate dateOfBirth,
        Integer cardId
) {

}
