package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.AbstractChange;
import liquibase.change.ChangeWithColumns;
import liquibase.change.ColumnConfig;
import liquibase.change.ConstraintsConfig;
import liquibase.change.core.AddColumnChange;
import liquibase.change.core.CreateTableChange;
import java.util.List;

@AutoService({ ChangeRule.class })
public class CreateColumnNullableConstraintRuleImpl extends AbstractLintRule implements ChangeRule<AbstractChange> {

    private static final String NAME = "create-column-nullable-constraint";

    private static final String MESSAGE = "Add column must specify nullable constraint";

    public CreateColumnNullableConstraintRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<AbstractChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supports(AbstractChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(AbstractChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
