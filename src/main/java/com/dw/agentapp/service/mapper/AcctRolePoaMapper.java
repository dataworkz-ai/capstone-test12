package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AcctRolePoaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AcctRolePoa} and its DTO {@link AcctRolePoaDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface AcctRolePoaMapper extends EntityMapper<AcctRolePoaDTO, AcctRolePoa> {
    @Mapping(target = "id.acctId", source = "acctId")
    @Mapping(target = "id.ownConId", source = "ownConId")
    @Mapping(target = "id.poaConId", source = "poaConId")
    @Mapping(target = "id.roleCd", source = "roleCd")
    AcctRolePoa toEntity(AcctRolePoaDTO acctRolePoaDTO);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "poaTyCd", source = "poaTyCd")
    @Mapping(target = "speclInstrInd", source = "speclInstrInd")
    @Mapping(target = "springingPoaTrgrEvtCd", source = "springingPoaTrgrEvtCd")
    @Mapping(target = "springingPoaTrgrOthEvtTxt", source = "springingPoaTrgrOthEvtTxt")
    AcctRolePoaDTO toDtoDepth1(AcctRolePoa acctRolePoa);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "poaTyCd", source = "poaTyCd")
    @Mapping(target = "speclInstrInd", source = "speclInstrInd")
    @Mapping(target = "springingPoaTrgrEvtCd", source = "springingPoaTrgrEvtCd")
    @Mapping(target = "springingPoaTrgrOthEvtTxt", source = "springingPoaTrgrOthEvtTxt")
    AcctRolePoaDTO toDtoDepth2(AcctRolePoa acctRolePoa);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "poaTyCd", source = "poaTyCd")
    @Mapping(target = "speclInstrInd", source = "speclInstrInd")
    @Mapping(target = "springingPoaTrgrEvtCd", source = "springingPoaTrgrEvtCd")
    @Mapping(target = "springingPoaTrgrOthEvtTxt", source = "springingPoaTrgrOthEvtTxt")
    AcctRolePoaDTO toDtoDepth3(AcctRolePoa acctRolePoa);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "poaTyCd", source = "poaTyCd")
    @Mapping(target = "speclInstrInd", source = "speclInstrInd")
    @Mapping(target = "springingPoaTrgrEvtCd", source = "springingPoaTrgrEvtCd")
    @Mapping(target = "springingPoaTrgrOthEvtTxt", source = "springingPoaTrgrOthEvtTxt")
    AcctRolePoaDTO toDtoDepth4(AcctRolePoa acctRolePoa);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "poaTyCd", source = "poaTyCd")
    @Mapping(target = "speclInstrInd", source = "speclInstrInd")
    @Mapping(target = "springingPoaTrgrEvtCd", source = "springingPoaTrgrEvtCd")
    @Mapping(target = "springingPoaTrgrOthEvtTxt", source = "springingPoaTrgrOthEvtTxt")
    AcctRolePoaDTO toDtoDepth5(AcctRolePoa acctRolePoa);
}
