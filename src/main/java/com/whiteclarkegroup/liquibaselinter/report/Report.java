package com.whiteclarkegroup.liquibaselinter.report;

import liquibase.changelog.ChangeSet;
import liquibase.changelog.DatabaseChangeLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Report {

    private final Collection<ReportItem> reportItems = new ArrayList<>();

    public Collection<ReportItem> getReportItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, List<ReportItem>> getByFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long countErrors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long countIgnored() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void merge(Report report) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIgnored(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet, String rule, String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addError(DatabaseChangeLog databaseChangeLog, ChangeSet changeSet, String rule, String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
