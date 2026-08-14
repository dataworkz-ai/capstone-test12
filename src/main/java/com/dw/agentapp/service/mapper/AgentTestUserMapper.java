package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestUserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestUser} and its DTO {@link AgentTestUserDTO}.
 */
@Mapper(componentModel = "spring", uses = { AgentTestAccountMapper.class, AgentTestAddressMapper.class })
public interface AgentTestUserMapper extends EntityMapper<AgentTestUserDTO, AgentTestUser> {
    @Mapping(target = "account", source = "account", qualifiedByName = "depth5")
    @Mapping(target = "billingAddress", source = "billingAddress", qualifiedByName = "depth5")
    @Mapping(target = "shippingAddress", source = "shippingAddress", qualifiedByName = "depth5")
    AgentTestUserDTO toDto(AgentTestUser agentTestUser);

    @Mapping(target = "agentTestUserReferrals", ignore = true)
    @Mapping(target = "removeAgentTestUserReferrals", ignore = true)
    AgentTestUser toEntity(AgentTestUserDTO agentTestUserDTO);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AgentTestUserDTO toDtoId(AgentTestUser agentTestUser);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    AgentTestUserDTO toDtoDepth1(AgentTestUser agentTestUser);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth1")
    @Mapping(target = "billingAddress", source = "billingAddress", qualifiedByName = "depth1")
    @Mapping(target = "shippingAddress", source = "shippingAddress", qualifiedByName = "depth1")
    AgentTestUserDTO toDtoDepth2(AgentTestUser agentTestUser);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth2")
    @Mapping(target = "billingAddress", source = "billingAddress", qualifiedByName = "depth2")
    @Mapping(target = "shippingAddress", source = "shippingAddress", qualifiedByName = "depth2")
    AgentTestUserDTO toDtoDepth3(AgentTestUser agentTestUser);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth3")
    @Mapping(target = "billingAddress", source = "billingAddress", qualifiedByName = "depth3")
    @Mapping(target = "shippingAddress", source = "shippingAddress", qualifiedByName = "depth3")
    AgentTestUserDTO toDtoDepth4(AgentTestUser agentTestUser);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth4")
    @Mapping(target = "billingAddress", source = "billingAddress", qualifiedByName = "depth4")
    @Mapping(target = "shippingAddress", source = "shippingAddress", qualifiedByName = "depth4")
    AgentTestUserDTO toDtoDepth5(AgentTestUser agentTestUser);
}
