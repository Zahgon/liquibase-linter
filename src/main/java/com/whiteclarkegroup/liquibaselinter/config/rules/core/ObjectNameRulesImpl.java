package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.AbstractChange;
import liquibase.change.ColumnConfig;
import liquibase.change.core.*;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

public class ObjectNameRulesImpl {

    private static boolean doesSupport(AbstractChange change) {
        return !getObjectNames(change).isEmpty();
    }

    private static Collection<String> getObjectNames(AbstractChange change) {
        if (change instanceof AddColumnChange) {
            return ((AddColumnChange) change).getColumns().stream().map(ColumnConfig::getName).collect(Collectors.toList());
        } else if (change instanceof AddForeignKeyConstraintChange) {
            return Collections.singletonList(((AddForeignKeyConstraintChange) change).getConstraintName());
        } else if (change instanceof AddPrimaryKeyChange) {
            return Collections.singletonList(((AddPrimaryKeyChange) change).getConstraintName());
        } else if (change instanceof AddUniqueConstraintChange) {
            return Collections.singletonList(((AddUniqueConstraintChange) change).getConstraintName());
        } else if (change instanceof CreateTableChange) {
            return ((CreateTableChange) change).getColumns().stream().map(ColumnConfig::getName).collect(Collectors.toList());
        } else if (change instanceof MergeColumnChange) {
            return Collections.singletonList(((MergeColumnChange) change).getFinalColumnName());
        } else if (change instanceof RenameColumnChange) {
            return Collections.singletonList(((RenameColumnChange) change).getNewColumnName());
        } else if (change instanceof RenameViewChange) {
            return Collections.singletonList(((RenameViewChange) change).getNewViewName());
        } else if (change instanceof CreateViewChange) {
            return Collections.singletonList(((CreateViewChange) change).getViewName());
        } else if (change instanceof CreateIndexChange) {
            return Collections.singletonList(((CreateIndexChange) change).getIndexName());
        }
        return Collections.emptyList();
    }

    @AutoService({ ChangeRule.class })
    public static class ObjectNameRuleImpl extends AbstractLintRule implements ChangeRule<AbstractChange> {

        private static final String NAME = "object-name";

        private static final String MESSAGE = "Object name does not follow pattern";

        public ObjectNameRuleImpl() {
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
    }

    @AutoService({ ChangeRule.class })
    public static class ObjectNameLengthRuleImpl extends AbstractLintRule implements ChangeRule<AbstractChange> {

        private static final String NAME = "object-name-length";

        private static final String MESSAGE = "Object name '%s' must be less than %d characters";

        public ObjectNameLengthRuleImpl() {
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
    }
}
