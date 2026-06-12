package com.dw.agentapp.repository;

import com.dw.agentapp.domain.AcctFedBkupWthld13624;
import com.dw.agentapp.domain.AcctFedBkupWthld13624Id;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the AcctFedBkupWthld13624 entity.
 */
@Repository
public interface AcctFedBkupWthld13624Repository extends JpaRepository<AcctFedBkupWthld13624, AcctFedBkupWthld13624Id> {
    @Query(
        value = "select distinct acctFedBkupWthld13624 from AcctFedBkupWthld13624 acctFedBkupWthld13624 left join fetch acctFedBkupWthld13624.fedBkupWthldCtry13622",
        countQuery = "select count(distinct acctFedBkupWthld13624) from AcctFedBkupWthld13624 acctFedBkupWthld13624"
    )
    Page<AcctFedBkupWthld13624> findAllWithEagerRelationships(Pageable pageable);

    @Query(
        "select distinct acctFedBkupWthld13624 from AcctFedBkupWthld13624 acctFedBkupWthld13624 left join fetch acctFedBkupWthld13624.fedBkupWthldCtry13622"
    )
    List<AcctFedBkupWthld13624> findAllWithEagerRelationships();

    @Query(
        "select acctFedBkupWthld13624 from AcctFedBkupWthld13624 acctFedBkupWthld13624 left join fetch acctFedBkupWthld13624.fedBkupWthldCtry13622 where acctFedBkupWthld13624.id =:id"
    )
    Optional<AcctFedBkupWthld13624> findOneWithEagerRelationships(@Param("id") AcctFedBkupWthld13624Id id);
}
