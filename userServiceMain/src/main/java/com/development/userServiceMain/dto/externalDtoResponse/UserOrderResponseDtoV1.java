package com.development.userServiceMain.dto.externalDtoResponse;


import com.development.userServiceMain.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOrderResponseDtoV1 {
    private UserDto user;
    private List<OrderDto> orders;
}
