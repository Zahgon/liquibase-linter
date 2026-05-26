package com.whiteclarkegroup.liquibaselinter.config.rules;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@JsonDeserialize(builder = RuleConfig.RuleConfigBuilder.class)
public class RuleConfig {

    private static final String DYNAMIC_VALUE = "{{value}}";

    private final boolean enabled;

    private final String condition;

    private final String patternString;

    private final String dynamicValue;

    private final List<String> values;

    private final Integer maxLength;

    private final String errorMessage;

    private final String enableAfter;

    private Pattern pattern;

    private Expression conditionExpression;

    private Expression dynamicValueExpression;

    private RuleConfig(RuleConfigBuilder builder) {
        this.enabled = builder.enabled;
        this.errorMessage = builder.errorMessage;
        this.condition = builder.condition;
        this.patternString = builder.pattern;
        this.dynamicValue = builder.dynamicValue;
        this.values = builder.values;
        this.maxLength = builder.maxLength;
        this.enableAfter = builder.enableAfter;
    }

    public static RuleConfig enabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuleConfig disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuleConfigBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isDynamicPattern() {
        return patternString.contains(DYNAMIC_VALUE);
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPatternString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Expression> getConditionalExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Expression> getDynamicValueExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Pattern> getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnableAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabledAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class RuleConfigBuilder {

        private boolean enabled = true;

        private String errorMessage;

        private String condition;

        private String pattern;

        private String dynamicValue;

        private List<String> values;

        private Integer maxLength;

        private String enableAfter;

        public RuleConfigBuilder withEnabled(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withErrorMessage(String errorMessage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withCondition(String condition) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withPattern(String pattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withDynamicValue(String dynamicValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withValues(List<String> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withMaxLength(Integer maxLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfigBuilder withEnableAfter(String enableAfter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RuleConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
