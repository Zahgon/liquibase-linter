package com.whiteclarkegroup.liquibaselinter.config.rules;

import liquibase.Contexts;
import liquibase.change.Change;
import liquibase.changelog.ChangeSet;
import liquibase.changelog.DatabaseChangeLog;
import java.util.Optional;

public class ConditionHelper {

    private ConditionHelper() {
    }

    public static boolean evaluateCondition(RuleConfig ruleConfig, Change change) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean evaluateCondition(RuleConfig ruleConfig, ChangeSet changeSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean evaluateCondition(RuleConfig ruleConfig, DatabaseChangeLog databaseChangeLog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ConditionContext {

        private final DatabaseChangeLog changeLog;

        private final ChangeSet changeSet;

        private final Change change;

        private ConditionContext(DatabaseChangeLog changeLog, ChangeSet changeSet, Change change) {
            this.changeLog = changeLog;
            this.changeSet = changeSet;
            this.change = change;
        }

        public DatabaseChangeLog getChangeLog() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ChangeSet getChangeSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Change getChange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean matchesContext(String... toMatch) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
