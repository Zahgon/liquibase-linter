package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.core.CreateTableChange;

@AutoService({ ChangeRule.class })
public class CreateTableRemarksRuleImpl extends AbstractLintRule implements ChangeRule<CreateTableChange> {

    private static final String NAME = "create-table-remarks";

    private static final String MESSAGE = "Create table must contain remark attribute";

    public CreateTableRemarksRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<CreateTableChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(CreateTableChange createTableChange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
