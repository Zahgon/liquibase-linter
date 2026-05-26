package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.core.AddUniqueConstraintChange;

@AutoService({ ChangeRule.class })
public class UniqueConstraintNameRuleImpl extends AbstractLintRule implements ChangeRule<AddUniqueConstraintChange> {

    private static final String NAME = "unique-constraint-name";

    private static final String MESSAGE = "Unique constraint name does not follow pattern";

    public UniqueConstraintNameRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<AddUniqueConstraintChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(AddUniqueConstraintChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage(AddUniqueConstraintChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
