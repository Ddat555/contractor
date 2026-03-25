-- begin CONTRACTOR_CONTRACTOR_FIELDS
create table CONTRACTOR_CONTRACTOR_FIELDS (
    ID varchar(40),
    --
    name varchar(255),
    type_field varchar(50),
    contractor_type uuid,
    --
    primary key (ID)
)^
-- end CONTRACTOR_CONTRACTOR_FIELDS
-- begin CONTRACTOR_CONTRACTOR_TYPES
create table CONTRACTOR_CONTRACTOR_TYPES (
    ID uuid,
    VERSION integer not null,
    CREATE_TS timestamp,
    CREATED_BY varchar(50),
    UPDATE_TS timestamp,
    UPDATED_BY varchar(50),
    DELETE_TS timestamp,
    DELETED_BY varchar(50),
    --
    name varchar(255),
    description varchar(255),
    --
    primary key (ID)
)^
-- end CONTRACTOR_CONTRACTOR_TYPES
-- begin CONTRACTOR_CONTRACTOR_ENTITY
create table CONTRACTOR_CONTRACTOR_ENTITY (
    ID uuid,
    VERSION integer not null,
    CREATE_TS timestamp,
    CREATED_BY varchar(50),
    UPDATE_TS timestamp,
    UPDATED_BY varchar(50),
    DELETE_TS timestamp,
    DELETED_BY varchar(50),
    --
    name varchar(255),
    commentary varchar(255),
    phone varchar(255),
    fact_address varchar(255),
    user_id uuid,
    type_contractor uuid,
    status_contractor varchar(50),
    date_time_created timestamp,
    date_time_checked timestamp,
    inn varchar(255),
    kpp varchar(255),
    yur_address varchar(255),
    passport_data varchar(255),
    --
    primary key (ID)
)^
-- end CONTRACTOR_CONTRACTOR_ENTITY
