package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.TestUserReferralDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TestUserReferral} and its DTO {@link TestUserReferralDTO}.
 */
@Mapper(componentModel = "spring", uses = { AgentTestUsersMapper.class })
public interface TestUserReferralMapper extends EntityMapper<TestUserReferralDTO, TestUserReferral> {
    @Mapping(target = "user", source = "user", qualifiedByName = "depth5")
    TestUserReferralDTO toDto(TestUserReferral testUserReferral);

    @Mapping(target = "testBookings", ignore = true)
    @Mapping(target = "removeTestBookings", ignore = true)
    TestUserReferral toEntity(TestUserReferralDTO testUserReferralDTO);

    @Named("referrerId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    TestUserReferralDTO toDtoReferrerId(TestUserReferral testUserReferral);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    TestUserReferralDTO toDtoDepth1(TestUserReferral testUserReferral);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth1")
    TestUserReferralDTO toDtoDepth2(TestUserReferral testUserReferral);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth2")
    TestUserReferralDTO toDtoDepth3(TestUserReferral testUserReferral);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth3")
    TestUserReferralDTO toDtoDepth4(TestUserReferral testUserReferral);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "referrerId", source = "referrerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "expiresAt", source = "expiresAt")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "referralCode", source = "referralCode")
    @Mapping(target = "user", source = "user", qualifiedByName = "depth4")
    TestUserReferralDTO toDtoDepth5(TestUserReferral testUserReferral);
}
