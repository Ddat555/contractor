package com.company.contractor.contractor.entity;

import com.company.contractor.contractor.enums.TypeField;
import com.haulmont.cuba.core.entity.BaseStringIdEntity;
import com.haulmont.cuba.core.entity.HasUuid;
import com.haulmont.cuba.core.entity.StandardEntity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.util.UUID;

@Table(name = "CONTRACTOR_CONTRACTOR_FIELDS")
@Entity(name = "contractor_ContractorFields")
public class ContractorFields extends BaseStringIdEntity {
    private static final long serialVersionUID = 7546492925557688380L;
    @Id
    @NotNull
    @Pattern(regexp = "[a-z-_]+")
    @Column(name = "ID", nullable = false, length = 40, unique = true)
    private String id;

    @NotNull
    @Column(name = "name")
    @Pattern(regexp = "[a-zА-я0-9]+")
    private String name;

    @Column(name = "type_field")
    @Enumerated(value = EnumType.STRING)
    private TypeField typeField;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_type")
    private ContractorTypes contractorTypes;


    @Override
    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TypeField getTypeField() {
        return typeField;
    }

    public void setTypeField(TypeField typeField) {
        this.typeField = typeField;
    }

    public ContractorTypes getContractorTypes() {
        return contractorTypes;
    }

    public void setContractorTypes(ContractorTypes contractorTypes) {
        this.contractorTypes = contractorTypes;
    }
}