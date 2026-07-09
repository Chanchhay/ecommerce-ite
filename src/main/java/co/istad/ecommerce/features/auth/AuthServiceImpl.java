package co.istad.ecommerce.features.auth;

import co.istad.ecommerce.config.props.KeycloakAdminClientProps;
import co.istad.ecommerce.features.auth.dto.RegisterRequest;
import co.istad.ecommerce.features.auth.dto.RegisterResponse;
import co.istad.ecommerce.features.auth.mapper.AuthMapper;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final Keycloak keycloak;
    private final AuthMapper authMapper;
    private final KeycloakAdminClientProps props;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        if (!registerRequest.password().equals(registerRequest.confirmPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password and Confirm password does not match");
        }

        UserRepresentation userRepresentation = authMapper.toUserRepresentation(registerRequest);

        //set custom attributes
        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put("phoneNumber", List.of(registerRequest.phoneNumber()));

        userRepresentation.setAttributes(attributes);
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(false);

        //set password (credential)
        CredentialRepresentation credentialRepresentation = new CredentialRepresentation();
        credentialRepresentation.setType("password");
        credentialRepresentation.setValue(registerRequest.password());
        userRepresentation.setCredentials(List.of(credentialRepresentation));

        UsersResource usersResource = keycloak.realm(props.getTargetRealm()).users();

        try (Response response = usersResource.create(userRepresentation)) {

            log.info("Response status code: {}", response.getStatus());
            if (response.getStatus() == HttpStatus.CREATED.value()){
                UserRepresentation createdUser = usersResource.search(userRepresentation.getUsername()).getFirst();
                return RegisterResponse.builder()
                        .id(createdUser.getId())
                        .username(createdUser.getUsername())
                        .email(createdUser.getEmail())
                        .firstName(createdUser.getFirstName())
                        .lastName(createdUser.getLastName())
                        .phoneNumber(createdUser.getAttributes().get("phoneNumber").getFirst())
                        .build();
            }
        }

        return null;
    }
}
