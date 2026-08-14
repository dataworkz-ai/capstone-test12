package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestUsersDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestUsers} and its DTO {@link AgentTestUsersDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AgentTestUsersMapper extends EntityMapper<AgentTestUsersDTO, AgentTestUsers> {
    @Mapping(target = "testUserReferrals", ignore = true)
    @Mapping(target = "removeTestUserReferrals", ignore = true)
    AgentTestUsers toEntity(AgentTestUsersDTO agentTestUsersDTO);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AgentTestUsersDTO toDtoId(AgentTestUsers agentTestUsers);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "billingAddressId", source = "billingAddressId")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "shippingAddressId", source = "shippingAddressId")
    AgentTestUsersDTO toDtoDepth1(AgentTestUsers agentTestUsers);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "billingAddressId", source = "billingAddressId")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "shippingAddressId", source = "shippingAddressId")
    AgentTestUsersDTO toDtoDepth2(AgentTestUsers agentTestUsers);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "billingAddressId", source = "billingAddressId")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "shippingAddressId", source = "shippingAddressId")
    AgentTestUsersDTO toDtoDepth3(AgentTestUsers agentTestUsers);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "billingAddressId", source = "billingAddressId")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "shippingAddressId", source = "shippingAddressId")
    AgentTestUsersDTO toDtoDepth4(AgentTestUsers agentTestUsers);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "billingAddressId", source = "billingAddressId")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "shippingAddressId", source = "shippingAddressId")
    AgentTestUsersDTO toDtoDepth5(AgentTestUsers agentTestUsers);
}
