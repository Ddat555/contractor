package com.company.contractor.contractor.enums;

import com.haulmont.chile.core.datatypes.impl.EnumClass;

public enum ContractorStatus implements EnumClass<String> {
    CREATED("Создан"),
    VERIFIED("Проверен"),
    ARCHIVED("Архивирован");

    private String id;

    ContractorStatus(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }
}
