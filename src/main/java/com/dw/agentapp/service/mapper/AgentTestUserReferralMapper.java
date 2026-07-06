package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestUserReferral} and its DTO {@link AgentTestUserReferralDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AgentTestUserReferralMapper extends EntityMapper<AgentTestUserReferralDTO, AgentTestUserReferral> {
    @Mapping(target = "agentTestBookings", ignore = true)
    @Mapping(target = "removeAgentTestBookings", ignore = true)
    AgentTestUserReferral toEntity(AgentTestUserReferralDTO agentTestUserReferralDTO);

    @Named("referrerid")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    AgentTestUserReferralDTO toDtoReferrerid(AgentTestUserReferral agentTestUserReferral);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "expiresat", source = "expiresat")
    @Mapping(target = "isactive", source = "isactive")
    @Mapping(target = "referralcode", source = "referralcode")
    AgentTestUserReferralDTO toDtoDepth1(AgentTestUserReferral agentTestUserReferral);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "expiresat", source = "expiresat")
    @Mapping(target = "isactive", source = "isactive")
    @Mapping(target = "referralcode", source = "referralcode")
    AgentTestUserReferralDTO toDtoDepth2(AgentTestUserReferral agentTestUserReferral);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "expiresat", source = "expiresat")
    @Mapping(target = "isactive", source = "isactive")
    @Mapping(target = "referralcode", source = "referralcode")
    AgentTestUserReferralDTO toDtoDepth3(AgentTestUserReferral agentTestUserReferral);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "expiresat", source = "expiresat")
    @Mapping(target = "isactive", source = "isactive")
    @Mapping(target = "referralcode", source = "referralcode")
    AgentTestUserReferralDTO toDtoDepth4(AgentTestUserReferral agentTestUserReferral);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerid", source = "referrerid")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "expiresat", source = "expiresat")
    @Mapping(target = "isactive", source = "isactive")
    @Mapping(target = "referralcode", source = "referralcode")
    AgentTestUserReferralDTO toDtoDepth5(AgentTestUserReferral agentTestUserReferral);
}
