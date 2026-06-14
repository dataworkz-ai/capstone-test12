package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestUserReferralDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestUserReferral} and its DTO {@link AgentTestUserReferralDTO}.
 */
@Mapper(componentModel = "spring", uses = { AgentTestUserMapper.class })
public interface AgentTestUserReferralMapper extends EntityMapper<AgentTestUserReferralDTO, AgentTestUserReferral> {
    @Mapping(target = "user", source = "user", qualifiedByName = "depth5")
    AgentTestUserReferralDTO toDto(AgentTestUserReferral agentTestUserReferral);

    @Mapping(target = "agentTestBookings", ignore = true)
    @Mapping(target = "removeAgentTestBookings", ignore = true)
    AgentTestUserReferral toEntity(AgentTestUserReferralDTO agentTestUserReferralDTO);

    @Named("referrerId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    AgentTestUserReferralDTO toDtoReferrerId(AgentTestUserReferral agentTestUserReferral);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    AgentTestUserReferralDTO toDtoDepth1(AgentTestUserReferral agentTestUserReferral);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth1")
    AgentTestUserReferralDTO toDtoDepth2(AgentTestUserReferral agentTestUserReferral);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth2")
    AgentTestUserReferralDTO toDtoDepth3(AgentTestUserReferral agentTestUserReferral);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth3")
    AgentTestUserReferralDTO toDtoDepth4(AgentTestUserReferral agentTestUserReferral);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth4")
    AgentTestUserReferralDTO toDtoDepth5(AgentTestUserReferral agentTestUserReferral);
}
