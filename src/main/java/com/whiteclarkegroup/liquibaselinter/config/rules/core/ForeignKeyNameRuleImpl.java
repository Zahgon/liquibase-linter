package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.core.AddForeignKeyConstraintChange;

@AutoService({ ChangeRule.class })
public class ForeignKeyNameRuleImpl extends AbstractLintRule implements ChangeRule<AddForeignKeyConstraintChange> {

    private static final String NAME = "foreign-key-name";

    private static final String MESSAGE = "Foreign key name is missing or does not follow pattern";

    public ForeignKeyNameRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<AddForeignKeyConstraintChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(AddForeignKeyConstraintChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage(AddForeignKeyConstraintChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
