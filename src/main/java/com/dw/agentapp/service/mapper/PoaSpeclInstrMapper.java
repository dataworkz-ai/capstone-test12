package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.PoaSpeclInstrDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PoaSpeclInstr} and its DTO {@link PoaSpeclInstrDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PoaSpeclInstrMapper extends EntityMapper<PoaSpeclInstrDTO, PoaSpeclInstr> {
    @Mapping(target = "id.acctId", source = "acctId")
    @Mapping(target = "id.ownConId", source = "ownConId")
    @Mapping(target = "id.poaConId", source = "poaConId")
    @Mapping(target = "id.roleCd", source = "roleCd")
    @Mapping(target = "id.speclInstrSerNo", source = "speclInstrSerNo")
    PoaSpeclInstr toEntity(PoaSpeclInstrDTO poaSpeclInstrDTO);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "speclInstrSerNo", source = "id.speclInstrSerNo")
    @Mapping(target = "speclInstrTxt", source = "speclInstrTxt")
    PoaSpeclInstrDTO toDtoDepth1(PoaSpeclInstr poaSpeclInstr);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "speclInstrSerNo", source = "id.speclInstrSerNo")
    @Mapping(target = "speclInstrTxt", source = "speclInstrTxt")
    PoaSpeclInstrDTO toDtoDepth2(PoaSpeclInstr poaSpeclInstr);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "speclInstrSerNo", source = "id.speclInstrSerNo")
    @Mapping(target = "speclInstrTxt", source = "speclInstrTxt")
    PoaSpeclInstrDTO toDtoDepth3(PoaSpeclInstr poaSpeclInstr);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "speclInstrSerNo", source = "id.speclInstrSerNo")
    @Mapping(target = "speclInstrTxt", source = "speclInstrTxt")
    PoaSpeclInstrDTO toDtoDepth4(PoaSpeclInstr poaSpeclInstr);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "ownConId", source = "id.ownConId")
    @Mapping(target = "poaConId", source = "id.poaConId")
    @Mapping(target = "roleCd", source = "id.roleCd")
    @Mapping(target = "speclInstrSerNo", source = "id.speclInstrSerNo")
    @Mapping(target = "speclInstrTxt", source = "speclInstrTxt")
    PoaSpeclInstrDTO toDtoDepth5(PoaSpeclInstr poaSpeclInstr);
}
