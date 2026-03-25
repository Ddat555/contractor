insert into CONTRACTOR_CONTRACTOR_TYPES (
    ID,
    VERSION,
    CREATE_TS,
    CREATED_BY,
    UPDATE_TS,
    UPDATED_BY,
    NAME,
    DESCRIPTION
)
values
    (
        '11111111-1111-1111-1111-111111111111',
        1,
        current_timestamp,
        'admin',
        current_timestamp,
        'admin',
        'Юридическое лицо',
        'Организации и предприятия'
    ),
    (
        '22222222-2222-2222-2222-222222222222',
        1,
        current_timestamp,
        'admin',
        current_timestamp,
        'admin',
        'Индивидуальный предприниматель',
        'ИП'
    ),
    (
        '33333333-3333-3333-3333-333333333333',
        1,
        current_timestamp,
        'admin',
        current_timestamp,
        'admin',
        'Физическое лицо',
        'Граждане'
    );


insert into CONTRACTOR_CONTRACTOR_FIELDS (ID, NAME, TYPE_FIELD, CONTRACTOR_TYPE)
values
    ('INN_LEGAL', 'ИНН', 'STRING', '11111111-1111-1111-1111-111111111111'),
    ('KPP', 'КПП', 'STRING', '11111111-1111-1111-1111-111111111111'),
    ('LEGAL_ADDRESS', 'Юридический адрес', 'STRING', '11111111-1111-1111-1111-111111111111');

insert into CONTRACTOR_CONTRACTOR_FIELDS (ID, NAME, TYPE_FIELD, CONTRACTOR_TYPE)
values
    ('INN_SOLE', 'ИНН', 'STRING', '22222222-2222-2222-2222-222222222222');

insert into CONTRACTOR_CONTRACTOR_FIELDS (ID, NAME, TYPE_FIELD, CONTRACTOR_TYPE)
values
    ('PASSPORT_DATA', 'Паспортные данные', 'STRING', '33333333-3333-3333-3333-333333333333');
