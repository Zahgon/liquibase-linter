package com.whiteclarkegroup.liquibaselinter.config.rules.core;

import com.google.auto.service.AutoService;
import com.whiteclarkegroup.liquibaselinter.config.rules.AbstractLintRule;
import com.whiteclarkegroup.liquibaselinter.config.rules.ChangeRule;
import liquibase.change.core.AbstractModifyDataChange;
import java.util.Locale;

@AutoService({ ChangeRule.class })
public class ModifyDataStartsWithWhereImpl extends AbstractLintRule implements ChangeRule<AbstractModifyDataChange> {

    private static final String NAME = "modify-data-starts-with-where";

    private static final String MESSAGE = "Modify data where starts with where clause, that's probably a mistake";

    public ModifyDataStartsWithWhereImpl() {
        super(NAME, MESSAGE);
    }

    @Override
    public Class<AbstractModifyDataChange> getChangeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean invalid(AbstractModifyDataChange modifyDataChange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
