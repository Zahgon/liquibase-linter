package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.AbstractChange;
import liquibase.change.core.CreateTableChange;
import liquibase.change.core.RenameTableChange;

@AutoService({ ChangeRule.class })
public class TableNameLengthRuleImpl extends AbstractLintRule implements ChangeRule<AbstractChange> {

    private static final String NAME = "table-name-length";

    private static final String MESSAGE = "Table '%s' name must not be longer than %d";

    public TableNameLengthRuleImpl() {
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

    @Override
    public String getMessage(AbstractChange change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getTableName(AbstractChange change) {
        if (change instanceof CreateTableChange) {
            return ((CreateTableChange) change).getTableName();
        } else {
            return ((RenameTableChange) change).getNewTableName();
        }
    }
}
