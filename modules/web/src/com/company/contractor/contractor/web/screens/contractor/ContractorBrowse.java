package com.company.contractor.contractor.web.screens.contractor;

import com.haulmont.cuba.gui.screen.*;
import com.company.contractor.contractor.entity.Contractor;

@UiController("contractor_Contractor_entity.browse")
@UiDescriptor("contractor-browse.xml")
@LookupComponent("contractorsTable")
@LoadDataBeforeShow
public class ContractorBrowse extends StandardLookup<Contractor> {
}