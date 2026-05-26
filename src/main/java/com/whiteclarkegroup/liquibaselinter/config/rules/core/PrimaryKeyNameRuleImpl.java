package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.core.AddPrimaryKeyChange;

@AutoService({ ChangeRule.class })
public class PrimaryKeyNameRuleImpl extends AbstractLintRule implements ChangeRule<AddPrimaryKeyChange> {

    private static final String NAME = "primary-key-name";

    private static final String MESSAGE = "Primary key name is missing or does not follow pattern";

    public PrimaryKeyNameRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<AddPrimaryKeyChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(AddPrimaryKeyChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage(AddPrimaryKeyChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
