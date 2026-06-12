package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.AcctFedBkupWthld13624DTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AcctFedBkupWthld13624} and its DTO {@link AcctFedBkupWthld13624DTO}.
 */
@Mapper(componentModel = "spring", uses = { FedBkupWthldCtry13622Mapper.class })
public interface AcctFedBkupWthld13624Mapper extends EntityMapper<AcctFedBkupWthld13624DTO, AcctFedBkupWthld13624> {
    @Mapping(target = "fedBkupWthldCtry13622", source = "fedBkupWthldCtry13622", qualifiedByName = "depth5")
    AcctFedBkupWthld13624DTO toDto(AcctFedBkupWthld13624 acctFedBkupWthld13624);

    @Mapping(target = "id.acctId", source = "acctId")
    @Mapping(target = "id.fedBkupWthldCd", source = "fedBkupWthldCd")
    AcctFedBkupWthld13624 toEntity(AcctFedBkupWthld13624DTO acctFedBkupWthld13624DTO);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "acctPartKey", source = "acctPartKey")
    @Mapping(target = "crePgmNa", source = "crePgmNa")
    @Mapping(target = "creUidCd", source = "creUidCd")
    @Mapping(target = "isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "lgclDelDa", source = "lgclDelDa")
    @Mapping(target = "revsnPgmNa", source = "revsnPgmNa")
    @Mapping(target = "revsnUidCd", source = "revsnUidCd")
    @Mapping(target = "revsnUt", source = "revsnUt")
    AcctFedBkupWthld13624DTO toDtoDepth1(AcctFedBkupWthld13624 acctFedBkupWthld13624);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "acctPartKey", source = "acctPartKey")
    @Mapping(target = "crePgmNa", source = "crePgmNa")
    @Mapping(target = "creUidCd", source = "creUidCd")
    @Mapping(target = "isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "lgclDelDa", source = "lgclDelDa")
    @Mapping(target = "revsnPgmNa", source = "revsnPgmNa")
    @Mapping(target = "revsnUidCd", source = "revsnUidCd")
    @Mapping(target = "revsnUt", source = "revsnUt")
    @Mapping(target = "fedBkupWthldCtry13622", source = "fedBkupWthldCtry13622", qualifiedByName = "depth1")
    AcctFedBkupWthld13624DTO toDtoDepth2(AcctFedBkupWthld13624 acctFedBkupWthld13624);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "acctPartKey", source = "acctPartKey")
    @Mapping(target = "crePgmNa", source = "crePgmNa")
    @Mapping(target = "creUidCd", source = "creUidCd")
    @Mapping(target = "isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "lgclDelDa", source = "lgclDelDa")
    @Mapping(target = "revsnPgmNa", source = "revsnPgmNa")
    @Mapping(target = "revsnUidCd", source = "revsnUidCd")
    @Mapping(target = "revsnUt", source = "revsnUt")
    @Mapping(target = "fedBkupWthldCtry13622", source = "fedBkupWthldCtry13622", qualifiedByName = "depth2")
    AcctFedBkupWthld13624DTO toDtoDepth3(AcctFedBkupWthld13624 acctFedBkupWthld13624);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "acctPartKey", source = "acctPartKey")
    @Mapping(target = "crePgmNa", source = "crePgmNa")
    @Mapping(target = "creUidCd", source = "creUidCd")
    @Mapping(target = "isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "lgclDelDa", source = "lgclDelDa")
    @Mapping(target = "revsnPgmNa", source = "revsnPgmNa")
    @Mapping(target = "revsnUidCd", source = "revsnUidCd")
    @Mapping(target = "revsnUt", source = "revsnUt")
    @Mapping(target = "fedBkupWthldCtry13622", source = "fedBkupWthldCtry13622", qualifiedByName = "depth3")
    AcctFedBkupWthld13624DTO toDtoDepth4(AcctFedBkupWthld13624 acctFedBkupWthld13624);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "acctId", source = "id.acctId")
    @Mapping(target = "fedBkupWthldCd", source = "id.fedBkupWthldCd")
    @Mapping(target = "acctPartKey", source = "acctPartKey")
    @Mapping(target = "crePgmNa", source = "crePgmNa")
    @Mapping(target = "creUidCd", source = "creUidCd")
    @Mapping(target = "isoCtryCd", source = "isoCtryCd")
    @Mapping(target = "lgclDelDa", source = "lgclDelDa")
    @Mapping(target = "revsnPgmNa", source = "revsnPgmNa")
    @Mapping(target = "revsnUidCd", source = "revsnUidCd")
    @Mapping(target = "revsnUt", source = "revsnUt")
    @Mapping(target = "fedBkupWthldCtry13622", source = "fedBkupWthldCtry13622", qualifiedByName = "depth4")
    AcctFedBkupWthld13624DTO toDtoDepth5(AcctFedBkupWthld13624 acctFedBkupWthld13624);
}
