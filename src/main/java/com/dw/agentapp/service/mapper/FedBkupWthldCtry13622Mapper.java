package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.FedBkupWthldCtry13622DTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link FedBkupWthldCtry13622} and its DTO {@link FedBkupWthldCtry13622DTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface FedBkupWthldCtry13622Mapper extends EntityMapper<FedBkupWthldCtry13622DTO, FedBkupWthldCtry13622> {
    @Mapping(target = "id.fedBkupWthldCd", source = "fedBkupWthldCd")
    @Mapping(target = "id.isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "acctFedBkupWthld13624s", ignore = true)
    @Mapping(target = "removeAcctFedBkupWthld13624s", ignore = true)
    FedBkupWthldCtry13622 toEntity(FedBkupWthldCtry13622DTO fedBkupWthldCtry13622DTO);

    @Named("fedBkupWthldCd")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoFedBkupWthldCd(FedBkupWthldCtry13622 fedBkupWthldCtry13622);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoDepth1(FedBkupWthldCtry13622 fedBkupWthldCtry13622);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoDepth2(FedBkupWthldCtry13622 fedBkupWthldCtry13622);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoDepth3(FedBkupWthldCtry13622 fedBkupWthldCtry13622);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoDepth4(FedBkupWthldCtry13622 fedBkupWthldCtry13622);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "isoCtryCd", source = "id.isoCtryCd")
    FedBkupWthldCtry13622DTO toDtoDepth5(FedBkupWthldCtry13622 fedBkupWthldCtry13622);
}
