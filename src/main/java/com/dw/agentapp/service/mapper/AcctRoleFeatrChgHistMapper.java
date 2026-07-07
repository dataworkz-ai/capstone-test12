package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AcctRoleFeatrChgHistDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AcctRoleFeatrChgHist} and its DTO {@link AcctRoleFeatrChgHistDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AcctRoleFeatrChgHistMapper extends EntityMapper<AcctRoleFeatrChgHistDTO, AcctRoleFeatrChgHist> {
    @Mapping(target = "id.acctId", source = "acctId")
    @Mapping(target = "id.roleConId", source = "roleConId")
    @Mapping(target = "id.acctRoleCd", source = "acctRoleCd")
    @Mapping(target = "id.chgSerNo", source = "chgSerNo")
    AcctRoleFeatrChgHist toEntity(AcctRoleFeatrChgHistDTO acctRoleFeatrChgHistDTO);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "roleConId", source = "id.roleConId")
    @Mapping(target = "acctRoleCd", source = "id.acctRoleCd")
    @Mapping(target = "chgSerNo", source = "id.chgSerNo")
    @Mapping(target = "ownConId", source = "ownConId")
    @Mapping(target = "acctRoleFeatrChgrsnCd", source = "acctRoleFeatrChgrsnCd")
    @Mapping(target = "acctFeatrChgDocDa", source = "acctFeatrChgDocDa")
    AcctRoleFeatrChgHistDTO toDtoDepth1(AcctRoleFeatrChgHist acctRoleFeatrChgHist);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "roleConId", source = "id.roleConId")
    @Mapping(target = "acctRoleCd", source = "id.acctRoleCd")
    @Mapping(target = "chgSerNo", source = "id.chgSerNo")
    @Mapping(target = "ownConId", source = "ownConId")
    @Mapping(target = "acctRoleFeatrChgrsnCd", source = "acctRoleFeatrChgrsnCd")
    @Mapping(target = "acctFeatrChgDocDa", source = "acctFeatrChgDocDa")
    AcctRoleFeatrChgHistDTO toDtoDepth2(AcctRoleFeatrChgHist acctRoleFeatrChgHist);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "roleConId", source = "id.roleConId")
    @Mapping(target = "acctRoleCd", source = "id.acctRoleCd")
    @Mapping(target = "chgSerNo", source = "id.chgSerNo")
    @Mapping(target = "ownConId", source = "ownConId")
    @Mapping(target = "acctRoleFeatrChgrsnCd", source = "acctRoleFeatrChgrsnCd")
    @Mapping(target = "acctFeatrChgDocDa", source = "acctFeatrChgDocDa")
    AcctRoleFeatrChgHistDTO toDtoDepth3(AcctRoleFeatrChgHist acctRoleFeatrChgHist);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "roleConId", source = "id.roleConId")
    @Mapping(target = "acctRoleCd", source = "id.acctRoleCd")
    @Mapping(target = "chgSerNo", source = "id.chgSerNo")
    @Mapping(target = "ownConId", source = "ownConId")
    @Mapping(target = "acctRoleFeatrChgrsnCd", source = "acctRoleFeatrChgrsnCd")
    @Mapping(target = "acctFeatrChgDocDa", source = "acctFeatrChgDocDa")
    AcctRoleFeatrChgHistDTO toDtoDepth4(AcctRoleFeatrChgHist acctRoleFeatrChgHist);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "roleConId", source = "id.roleConId")
    @Mapping(target = "acctRoleCd", source = "id.acctRoleCd")
    @Mapping(target = "chgSerNo", source = "id.chgSerNo")
    @Mapping(target = "ownConId", source = "ownConId")
    @Mapping(target = "acctRoleFeatrChgrsnCd", source = "acctRoleFeatrChgrsnCd")
    @Mapping(target = "acctFeatrChgDocDa", source = "acctFeatrChgDocDa")
    AcctRoleFeatrChgHistDTO toDtoDepth5(AcctRoleFeatrChgHist acctRoleFeatrChgHist);
}
