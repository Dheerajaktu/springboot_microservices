package com.development.userServiceMain.dto.externalDtoResponse;

import com.development.userServiceMain.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.jaxb.SpringDataJaxb;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOrderResponseDto {
     private UserDto user;
     private List<OrderDto> orders;
}
