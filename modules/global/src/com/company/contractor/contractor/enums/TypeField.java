package com.company.contractor.contractor.enums;

import com.haulmont.chile.core.datatypes.impl.EnumClass;

public enum TypeField implements EnumClass<String> {
    STRING("Строка"),
    TEXT_AREA("Многострочное"),
    BINARY("Бинарный"),
    DATE("Дата"),
    DATE_TIME("Дата и время");

    private String id;

    TypeField(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }
}
