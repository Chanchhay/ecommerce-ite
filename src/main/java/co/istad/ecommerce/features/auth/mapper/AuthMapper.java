package co.istad.ecommerce.features.auth.mapper;

import co.istad.ecommerce.features.auth.dto.RegisterRequest;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {
    UserRepresentation toUserRepresentation(RegisterRequest registerRequest);
}
