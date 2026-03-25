package com.company.contractor.contractor.web.screens.contractor;

import com.company.contractor.contractor.entity.ContractorTypes;
import com.company.contractor.contractor.enums.ContractorStatus;
import com.haulmont.cuba.core.global.UserSessionSource;
import com.haulmont.cuba.gui.Notifications;
import com.haulmont.cuba.gui.components.DateField;
import com.haulmont.cuba.gui.components.LookupField;
import com.haulmont.cuba.gui.components.TextField;
import com.haulmont.cuba.gui.model.CollectionLoader;
import com.haulmont.cuba.gui.model.InstanceContainer;
import com.haulmont.cuba.gui.screen.*;
import com.company.contractor.contractor.entity.Contractor;
import com.haulmont.cuba.security.entity.User;

import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.UUID;

@UiController("contractor_Contractor_entity.edit")
@UiDescriptor("contractor-edit.xml")
@EditedEntityContainer("contractorDc")
@LoadDataBeforeShow
public class ContractorEdit extends StandardEditor<Contractor> {

    @Inject
    private UserSessionSource userSessionSource;
    @Inject
    private TextField<String> innField;
    @Inject
    private TextField<String> kppField;
    @Inject
    private TextField<String> yurAddressField;
    @Inject
    private TextField<String> passportDataField;
    @Inject
    private DateField<LocalDateTime> dateTimeCreatedField;
    @Inject
    private DateField<LocalDateTime> dateTimeCheckedField;
    @Inject
    private LookupField<ContractorStatus> statusContractField;

    @Inject
    private LookupField<User> userField;

    @Inject
    private InstanceContainer<Contractor> contractorDc;

    @Inject
    private CollectionLoader<ContractorTypes> contractorTypesDl;

    @Inject
    private Notifications notifications;


    private static final UUID TYPE_LEGAL_ENTITY = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID TYPE_SOLE_PROPRIETOR = UUID.fromString("22222222-2222-2222-2222-222222222222");
    private static final UUID TYPE_INDIVIDUAL = UUID.fromString("33333333-3333-3333-3333-333333333333");

    @Subscribe
    public void onInitEntity(InitEntityEvent<Contractor> event){
        event.getEntity().setUser(userSessionSource.getUserSession().getUser());
        event.getEntity().setDateTimeCreated(LocalDateTime.now());
        event.getEntity().setDateTimeChecked(LocalDateTime.now());
        event.getEntity().setContractorStatus(ContractorStatus.CREATED);
    }

    @Subscribe
    public void onAfterShow(AfterShowEvent event){
        userField.setEditable(false);
        dateTimeCreatedField.setEditable(false);
        dateTimeCheckedField.setEditable(false);
        statusContractField.setEditable(false);

        Contractor contractor = contractorDc.getItem();
        if(contractor.getContractorTypes() != null){
            clearInputField();
            setVisibleInputField(contractor.getContractorTypes());
        }
    }

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event){
        contractorTypesDl.setQuery("select e from contractor_ContractorTypes e");
        contractorTypesDl.load();
    }

    @Subscribe("typeContractorField")
    public void onTypeChange(LookupField.ValueChangeEvent<ContractorTypes> event){
        clearInputField();
        if(event.getValue() != null){
            setVisibleInputField(event.getValue());
        }
    }

    @Subscribe
    public void onBeforeCommit(BeforeCommitChangesEvent event){
        Contractor contractor = contractorDc.getItem();

        if(innField.isVisible()){
            String inn = contractor.getInn();
            if(inn != null && !inn.isEmpty() && !inn.matches("\\d+")){
                notifications.create()
                        .withCaption("Ошибка валидации")
                        .withDescription("Поле ИНН должно содержать только цифры")
                        .withType(Notifications.NotificationType.ERROR)
                        .show();
                event.preventCommit();
                return;
            }
        }

        if(kppField.isVisible()){
            String kpp = contractor.getKpp();
            if(kpp != null && !kpp.isEmpty() && !kpp.matches("\\d+")){
                notifications.create()
                        .withCaption("Ошибка валидации")
                        .withDescription("Поле КПП должно содержать только цифры")
                        .withType(Notifications.NotificationType.ERROR)
                        .show();
                event.preventCommit();
                return;
            }
        }

        String phone = contractor.getPhone();
        if(phone == null || phone.isEmpty() || !phone.matches("^[0-9+]+$")){
            notifications.create()
                    .withCaption("Ошибка валидации")
                    .withDescription("Поле Телефон обязательно и должно содержать только цифры и символ +")
                    .withType(Notifications.NotificationType.ERROR)
                    .show();
            event.preventCommit();
            return;
        }
    }

    private void clearInputField(){
        innField.setVisible(false);
        kppField.setVisible(false);
        passportDataField.setVisible(false);
        yurAddressField.setVisible(false);

        innField.setValue(null);
        kppField.setValue(null);
        passportDataField.setValue(null);
        yurAddressField.setValue(null);
    }

    private void setVisibleInputField(ContractorTypes types){
        UUID id = types.getId();
        if(TYPE_LEGAL_ENTITY.equals(id)){
            innField.setVisible(true);
            kppField.setVisible(true);
            yurAddressField.setVisible(true);
        }
        else if(TYPE_SOLE_PROPRIETOR.equals(id)){
            innField.setVisible(true);
        }
        else if(TYPE_INDIVIDUAL.equals(id)){
            passportDataField.setVisible(true);
        }
    }



}