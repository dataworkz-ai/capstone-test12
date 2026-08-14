package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestAccountsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestAccounts} and its DTO {@link AgentTestAccountsDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AgentTestAccountsMapper extends EntityMapper<AgentTestAccountsDTO, AgentTestAccounts> {
    @Mapping(target = "agentTestAddresses", ignore = true)
    @Mapping(target = "removeAgentTestAddresses", ignore = true)
    AgentTestAccounts toEntity(AgentTestAccountsDTO agentTestAccountsDTO);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AgentTestAccountsDTO toDtoId(AgentTestAccounts agentTestAccounts);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountsDTO toDtoDepth1(AgentTestAccounts agentTestAccounts);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountsDTO toDtoDepth2(AgentTestAccounts agentTestAccounts);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountsDTO toDtoDepth3(AgentTestAccounts agentTestAccounts);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountsDTO toDtoDepth4(AgentTestAccounts agentTestAccounts);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountsDTO toDtoDepth5(AgentTestAccounts agentTestAccounts);
}
