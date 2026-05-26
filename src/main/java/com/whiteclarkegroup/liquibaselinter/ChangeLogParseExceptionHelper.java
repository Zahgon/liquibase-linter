package com.whiteclarkegroup.liquibaselinter;

import liquibase.changelog.ChangeSet;
import liquibase.changelog.DatabaseChangeLog;
import liquibase.exception.ChangeLogParseException;

public final class ChangeLogParseExceptionHelper {

    private ChangeLogParseExceptionHelper() {
    }

    public static ChangeLogParseException build(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet, String customMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ChangeLogParseException build(DatabaseChangeLog databaseChangeLog, String customMessage) {
        final String message = "File name: " + databaseChangeLog.getFilePath() + " -- Message: " + customMessage;
        return new ChangeLogParseException(message);
    }
}
