package co.istad.ecommerce.features.auth;


import co.istad.ecommerce.features.auth.dto.RegisterRequest;
import co.istad.ecommerce.features.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}
