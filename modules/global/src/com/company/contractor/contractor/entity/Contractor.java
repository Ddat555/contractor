package com.company.contractor.contractor.entity;

import com.company.contractor.contractor.enums.ContractorStatus;
import com.haulmont.cuba.core.entity.HasUuid;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.security.entity.User;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

@Table(name = "CONTRACTOR_CONTRACTOR_ENTITY")
@Entity(name = "contractor_Contractor_entity")
public class Contractor extends StandardEntity implements HasUuid {
    private static final long serialVersionUID = 2853478244863090997L;

    @NotNull
    @Column(name = "name")
    private String name;

    @Column(name = "commentary")
    private String commentary;

    @NotNull
    @Pattern(regexp = "^[0-9+]+$")
    @Column(name = "phone")
    private String phone;

    @NotNull
    @Column(name = "fact_address")
    private String factAddress;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_contractor")
    private ContractorTypes contractorTypes;

    @Column(name = "status_contractor")
    @NotNull
    @Enumerated(value = EnumType.STRING)
    private ContractorStatus contractorStatus;

    @NotNull
    @Column(name = "date_time_created")
    private LocalDateTime dateTimeCreated;

    @Column(name = "date_time_checked")
    private LocalDateTime dateTimeChecked;

    @Column(name = "inn")
    private String inn;

    @Column(name = "kpp")
    private String kpp;

    @Column(name = "yur_address")
    private String yurAddress;

    @Column(name = "passport_data")
    private String passportData;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCommentary() {
        return commentary;
    }

    public void setCommentary(String commentary) {
        this.commentary = commentary;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFactAddress() {
        return factAddress;
    }

    public void setFactAddress(String factAddress) {
        this.factAddress = factAddress;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ContractorTypes getContractorTypes() {
        return contractorTypes;
    }

    public void setContractorTypes(ContractorTypes contractorTypes) {
        this.contractorTypes = contractorTypes;
    }

    public ContractorStatus getContractorStatus() {
        return contractorStatus;
    }

    public void setContractorStatus(ContractorStatus contractorStatus) {
        this.contractorStatus = contractorStatus;
    }

    public LocalDateTime getDateTimeCreated() {
        return dateTimeCreated;
    }

    public void setDateTimeCreated(LocalDateTime dateTimeCreated) {
        this.dateTimeCreated = dateTimeCreated;
    }

    public LocalDateTime getDateTimeChecked() {
        return dateTimeChecked;
    }

    public void setDateTimeChecked(LocalDateTime dateTimeChecked) {
        this.dateTimeChecked = dateTimeChecked;
    }

    public String getInn() {
        return inn;
    }

    public void setInn(String inn) {
        this.inn = inn;
    }

    public String getKpp() {
        return kpp;
    }

    public void setKpp(String kpp) {
        this.kpp = kpp;
    }

    public String getYurAddress() {
        return yurAddress;
    }

    public void setYurAddress(String yurAddress) {
        this.yurAddress = yurAddress;
    }

    public String getPassportData() {
        return passportData;
    }

    public void setPassportData(String passportData) {
        this.passportData = passportData;
    }
}