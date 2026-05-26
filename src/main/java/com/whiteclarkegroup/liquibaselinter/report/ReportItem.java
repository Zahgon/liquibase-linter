package com.whiteclarkegroup.liquibaselinter.report;

import liquibase.changelog.ChangeSet;
import liquibase.changelog.DatabaseChangeLog;

public final class ReportItem {

    private final String filePath;

    private final String changeSetId;

    private final String rule;

    private final ReportItemType type;

    private final String message;

    private ReportItem(String filePath, String changeSetId, String rule, ReportItemType type, String message) {
        this.filePath = filePath;
        this.changeSetId = changeSetId;
        this.rule = rule;
        this.type = type;
        this.message = message;
    }

    public static ReportItem error(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet, String rule, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReportItem ignored(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet, String rule, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getChangeSetId(ChangeSet changeSet) {
        if (changeSet != null) {
            return changeSet.getId();
        }
        return "";
    }

    private static String getFilePath(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet) {
        if (changeSet != null) {
            return changeSet.getFilePath();
        } else if (databaseChangeLog != null) {
            return databaseChangeLog.getFilePath();
        } else {
            return "Other";
        }
    }

    public String getFilePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getChangeSetId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportItemType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum ReportItemType {

        ERROR, IGNORED
    }
}
