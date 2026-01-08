package com.development.userServiceMain.service.Imple;

import com.development.userServiceMain.dto.UserDto;
import com.development.userServiceMain.dto.externalDtoResponse.OrderDto;
import com.development.userServiceMain.dto.externalDtoResponse.OrderProductExternalDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDto;
import com.development.userServiceMain.dto.externalDtoResponse.UserOrderResponseDtoV1;
import com.development.userServiceMain.entity.UserEntity;
import com.development.userServiceMain.external.OrderServiceClient;
import com.development.userServiceMain.repository.UserRepository;
import com.development.userServiceMain.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final RestClient restClient;
    private final String ORDER_API = "http://localhost:8083/order/";


    @Autowired
    private UserRepository userRepo;

    @Autowired
    private OrderServiceClient orderServiceClient;

    /* constructor */
    public UserServiceImpl(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public UserEntity getUser(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public UserEntity createUser(UserEntity user) {
        return userRepo.save(user);
    }

    @Override
    public UserEntity updateUser(Long id, UserEntity user) {
        user.setId(id);
        return userRepo.save(user);
    }

    @Override
    public String deleteUser(Long id) {
        userRepo.deleteById(id);
        return "User has been deleted";
    }

    /*Microservices Communication with RestTemplate */
    @Override
    public UserOrderResponseDto getUserWithOrders(Long userId) {
        try {
            // 1 Get User
            UserEntity userData = getUser(userId);
            UserDto user = new UserDto(userData.getId(), userData.getName(), userData.getEmail(), userData.getPhone());
            // 2 Call Order Service (LIST)
            List<OrderProductExternalDto> orderResponses = orderServiceClient.getOrdersByUserId(userId);
            System.out.println("==== ORDER API RESPONSE ===>>> " + orderResponses);
            // 3 Map OrderProduct → OrderDto
            List<OrderDto> orders = orderResponses.stream().map(resp -> {
                OrderDto dto = new OrderDto();
                dto.setOrderId(resp.getOrder().getOrderId());
                dto.setUserId(resp.getOrder().getUserId());
                dto.setProductId(resp.getOrder().getProductId());
                dto.setQuantity(resp.getOrder().getQuantity());
                return dto;
            }).toList();

            // 4 Final response
            UserOrderResponseDto response = new UserOrderResponseDto();
            response.setUser(user);
            response.setOrders(orders);

            return response;

        } catch (ResourceAccessException ex) {
            throw new RuntimeException("Order Service Resource Access Exception");
        } catch (HttpClientErrorException ex) {
            throw new RuntimeException(
                    "Invalid response from order service: " + ex.getStatusCode()
            );
        }
    }

    /*Microservices Communication with RestClient */
    @Override
    public UserOrderResponseDtoV1 getUserOrdersWithV1(Long userId) {
        System.out.println("====Called API V1===");
            /* fetching user from DB */
            UserEntity userData = userRepo.findById(userId).
                    orElseThrow(() -> new RuntimeException("User not found in DB"));

           UserDto user = new UserDto(userData.getId(), userData.getName(), userData.getEmail(), userData.getPhone());


        /* OrderService calling */
            List<OrderDto> orders = restClient
                    .get()
                    .uri(ORDER_API+userData.getId())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<OrderDto>>() {});


        /* Error Handling Commented */
//        List<OrderDto> orders = restClient.get()
//                .uri(ORDER_SERVICE_URL + "/orders/user/{userId}", userId)
//                .retrieve()
//                .onStatus(HttpStatusCode::is4xxClientError,
//                        (req, res) -> { throw new RuntimeException("Order service client error"); })
//                .onStatus(HttpStatusCode::is5xxServerError,
//                        (req, res) -> { throw new RuntimeException("Order service down"); })
//                .body(new ParameterizedTypeReference<>() {});



        System.out.println("====Called API V2==="+ orders);
        /* Aggregate response */
        UserOrderResponseDtoV1 response = new UserOrderResponseDtoV1();
        System.out.println("====Called API V3==="+ response);
        response.setUser(user);
        response.setOrders(orders);
        return response;
    }
}


