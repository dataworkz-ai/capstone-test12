package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestAddressDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestAddress} and its DTO {@link AgentTestAddressDTO}.
 */
@Mapper(componentModel = "spring", uses = { AgentTestAccountsMapper.class })
public interface AgentTestAddressMapper extends EntityMapper<AgentTestAddressDTO, AgentTestAddress> {
    @Mapping(target = "account", source = "account", qualifiedByName = "depth5")
    AgentTestAddressDTO toDto(AgentTestAddress agentTestAddress);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "line1", source = "line1")
    @Mapping(target = "line2", source = "line2")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "zip", source = "zip")
    AgentTestAddressDTO toDtoDepth1(AgentTestAddress agentTestAddress);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "line1", source = "line1")
    @Mapping(target = "line2", source = "line2")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "zip", source = "zip")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth1")
    AgentTestAddressDTO toDtoDepth2(AgentTestAddress agentTestAddress);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "line1", source = "line1")
    @Mapping(target = "line2", source = "line2")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "zip", source = "zip")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth2")
    AgentTestAddressDTO toDtoDepth3(AgentTestAddress agentTestAddress);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "line1", source = "line1")
    @Mapping(target = "line2", source = "line2")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "zip", source = "zip")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth3")
    AgentTestAddressDTO toDtoDepth4(AgentTestAddress agentTestAddress);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "line1", source = "line1")
    @Mapping(target = "line2", source = "line2")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "zip", source = "zip")
    @Mapping(target = "account", source = "account", qualifiedByName = "depth4")
    AgentTestAddressDTO toDtoDepth5(AgentTestAddress agentTestAddress);
}
