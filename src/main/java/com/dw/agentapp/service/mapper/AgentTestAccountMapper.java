package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestAccountDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestAccount} and its DTO {@link AgentTestAccountDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AgentTestAccountMapper extends EntityMapper<AgentTestAccountDTO, AgentTestAccount> {
    @Mapping(target = "agentTestUsers", ignore = true)
    @Mapping(target = "removeAgentTestUsers", ignore = true)
    AgentTestAccount toEntity(AgentTestAccountDTO agentTestAccountDTO);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AgentTestAccountDTO toDtoId(AgentTestAccount agentTestAccount);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountDTO toDtoDepth1(AgentTestAccount agentTestAccount);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountDTO toDtoDepth2(AgentTestAccount agentTestAccount);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountDTO toDtoDepth3(AgentTestAccount agentTestAccount);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountDTO toDtoDepth4(AgentTestAccount agentTestAccount);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "domain", source = "domain")
    @Mapping(target = "organization", source = "organization")
    AgentTestAccountDTO toDtoDepth5(AgentTestAccount agentTestAccount);
}
