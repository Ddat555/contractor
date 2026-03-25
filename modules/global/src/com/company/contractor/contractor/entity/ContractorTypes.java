package com.company.contractor.contractor.entity;

import com.haulmont.cuba.core.entity.StandardEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Table(name = "CONTRACTOR_CONTRACTOR_TYPES")
@Entity(name = "contractor_ContractorTypes")
public class ContractorTypes extends StandardEntity {
    private static final long serialVersionUID = -3812559821011233671L;

    @NotNull
    @Column(name = "name", unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}