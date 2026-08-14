package com.dw.agentapp.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A PoaSpeclInstr.
 */
@Entity
@Table(name = "poa_specl_instr")
public class PoaSpeclInstr implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    PoaSpeclInstrId id;

    @Column(name = "specl_instr_txt")
    private String speclInstrTxt;

    @Column(name = "cre_ts")
    private Instant creTs;

    @Column(name = "cre_pgm_na")
    private String crePgmNa;

    @Column(name = "cre_uid_cd")
    private String creUidCd;

    @Column(name = "revsn_ts")
    private Instant revsnTs;

    @Column(name = "revsn_pgm_na")
    private String revsnPgmNa;

    @Column(name = "revsn_uid_cd")
    private String revsnUidCd;

    // dw-needle-entity-add-field - dw will add fields here
    public PoaSpeclInstrId getId() {
        return id;
    }

    public void setId(PoaSpeclInstrId id) {
        this.id = id;
    }

    public PoaSpeclInstr id(PoaSpeclInstrId id) {
        this.id = id;
        return this;
    }

    public String getSpeclInstrTxt() {
        return this.speclInstrTxt;
    }

    public PoaSpeclInstr speclInstrTxt(String speclInstrTxt) {
        this.speclInstrTxt = speclInstrTxt;
        return this;
    }

    public void setSpeclInstrTxt(String speclInstrTxt) {
        this.speclInstrTxt = speclInstrTxt;
    }

    public Instant getCreTs() {
        return this.creTs;
    }

    public PoaSpeclInstr creTs(Instant creTs) {
        this.creTs = creTs;
        return this;
    }

    public void setCreTs(Instant creTs) {
        this.creTs = creTs;
    }

    public String getCrePgmNa() {
        return this.crePgmNa;
    }

    public PoaSpeclInstr crePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
        return this;
    }

    public void setCrePgmNa(String crePgmNa) {
        this.crePgmNa = crePgmNa;
    }

    public String getCreUidCd() {
        return this.creUidCd;
    }

    public PoaSpeclInstr creUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
        return this;
    }

    public void setCreUidCd(String creUidCd) {
        this.creUidCd = creUidCd;
    }

    public Instant getRevsnTs() {
        return this.revsnTs;
    }

    public PoaSpeclInstr revsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
        return this;
    }

    public void setRevsnTs(Instant revsnTs) {
        this.revsnTs = revsnTs;
    }

    public String getRevsnPgmNa() {
        return this.revsnPgmNa;
    }

    public PoaSpeclInstr revsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
        return this;
    }

    public void setRevsnPgmNa(String revsnPgmNa) {
        this.revsnPgmNa = revsnPgmNa;
    }

    public String getRevsnUidCd() {
        return this.revsnUidCd;
    }

    public PoaSpeclInstr revsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
        return this;
    }

    public void setRevsnUidCd(String revsnUidCd) {
        this.revsnUidCd = revsnUidCd;
    }

    // dw-needle-entity-add-getters-setters - dw will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PoaSpeclInstr)) {
            return false;
        }
        return id != null && id.equals(((PoaSpeclInstr) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return Objects.hashCode(id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PoaSpeclInstr{" +
            "id=" + getId() +
            ", speclInstrTxt='" + getSpeclInstrTxt() + "'" +
            ", creTs='" + getCreTs() + "'" +
            ", crePgmNa='" + getCrePgmNa() + "'" +
            ", creUidCd='" + getCreUidCd() + "'" +
            ", revsnTs='" + getRevsnTs() + "'" +
            ", revsnPgmNa='" + getRevsnPgmNa() + "'" +
            ", revsnUidCd='" + getRevsnUidCd() + "'" +
            "}";
    }
}
