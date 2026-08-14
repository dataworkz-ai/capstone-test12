package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.TestBookingsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TestBookings} and its DTO {@link TestBookingsDTO}.
 */
@Mapper(componentModel = "spring", uses = { TestUserReferralMapper.class })
public interface TestBookingsMapper extends EntityMapper<TestBookingsDTO, TestBookings> {
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth5")
    TestBookingsDTO toDto(TestBookings testBookings);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingDtl", source = "bookingDtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    TestBookingsDTO toDtoDepth1(TestBookings testBookings);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingDtl", source = "bookingDtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth1")
    TestBookingsDTO toDtoDepth2(TestBookings testBookings);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingDtl", source = "bookingDtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth2")
    TestBookingsDTO toDtoDepth3(TestBookings testBookings);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingDtl", source = "bookingDtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth3")
    TestBookingsDTO toDtoDepth4(TestBookings testBookings);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingDtl", source = "bookingDtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth4")
    TestBookingsDTO toDtoDepth5(TestBookings testBookings);
}
