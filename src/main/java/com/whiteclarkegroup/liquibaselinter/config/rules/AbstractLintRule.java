package com.whiteclarkegroup.liquibaselinter.config.rules;

import com.whiteclarkegroup.liquibaselinter.config.rules.checker.PatternChecker;
import java.util.Arrays;
import java.util.Optional;

public abstract class AbstractLintRule implements LintRule {

    private final String name;

    private final String message;

    protected RuleConfig ruleConfig;

    private PatternChecker patternChecker;

    protected AbstractLintRule(String name, String message) {
        this.name = name;
        this.message = message;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configure(RuleConfig ruleConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RuleConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkBlank(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkNotBlank(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkPattern(String value, Object subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkMandatoryPattern(String value, Object subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkMaxLength(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getMessageTemplate() {
        return Optional.ofNullable(ruleConfig.getErrorMessage()).orElse(message);
    }

    protected String formatMessage(Object... stuff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
