package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AgentTestBookingDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AgentTestBooking} and its DTO {@link AgentTestBookingDTO}.
 */
@Mapper(componentModel = "spring", uses = { AgentTestUserReferralMapper.class })
public interface AgentTestBookingMapper extends EntityMapper<AgentTestBookingDTO, AgentTestBooking> {
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth5")
    AgentTestBookingDTO toDto(AgentTestBooking agentTestBooking);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingdtl", source = "bookingdtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    AgentTestBookingDTO toDtoDepth1(AgentTestBooking agentTestBooking);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingdtl", source = "bookingdtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth1")
    AgentTestBookingDTO toDtoDepth2(AgentTestBooking agentTestBooking);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingdtl", source = "bookingdtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth2")
    AgentTestBookingDTO toDtoDepth3(AgentTestBooking agentTestBooking);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingdtl", source = "bookingdtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth3")
    AgentTestBookingDTO toDtoDepth4(AgentTestBooking agentTestBooking);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bookingId", source = "bookingId")
    @Mapping(target = "bookingdtl", source = "bookingdtl")
    @Mapping(target = "bookingtype", source = "bookingtype")
    @Mapping(target = "createdat", source = "createdat")
    @Mapping(target = "createdby", source = "createdby")
    @Mapping(target = "referrer", source = "referrer", qualifiedByName = "depth4")
    AgentTestBookingDTO toDtoDepth5(AgentTestBooking agentTestBooking);
}
