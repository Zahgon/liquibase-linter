package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.ChangeLogLinter;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeSetRule;
import liquibase.ContextExpression;
import liquibase.change.Change;
import liquibase.changelog.ChangeSet;
import java.util.Collection;

@AutoService({ ChangeSetRule.class })
public class SeparateDDLChangesRuleImpl extends AbstractLintRule implements ChangeSetRule {

    private static final String NAME = "separate-ddl-context";

    private static final String MESSAGE = "Should have a ddl changes under ddl contexts";

    public SeparateDDLChangesRuleImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public boolean invalid(ChangeSet changeSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
