package com.whiteclarkegroup.liquibaselinter.config;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ListMultimap;
import com.whiteclarkegroup.liquibaselinter.config.rules.RuleConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@JsonDeserialize(builder = Config.Builder.class)
public class Config {

    private final Pattern ignoreContextPattern;

    private final Pattern ignoreFilesPattern;

    private final ListMultimap<String, RuleConfig> rules;

    private final boolean failFast;

    private final String enableAfter;

    private final List<String> imports;

    private Config(Pattern ignoreContextPattern, Pattern ignoreFilesPattern, ListMultimap<String, RuleConfig> rules, boolean failFast, String enableAfter, List<String> imports) {
        this.ignoreContextPattern = ignoreContextPattern;
        this.ignoreFilesPattern = ignoreFilesPattern;
        this.rules = rules;
        this.failFast = failFast;
        this.enableAfter = enableAfter;
        this.imports = imports;
    }

    public static Config fromInputStream(final InputStream inputStream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pattern getIgnoreContextPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pattern getIgnoreFilesPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ListMultimap<String, RuleConfig> getRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RuleConfig> forRule(String ruleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RuleConfig> getEnabledRuleConfig(String ruleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRuleEnabled(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFailFast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnableAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabledAfter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<String> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Builder {

        private Pattern ignoreContextPattern;

        private Pattern ignoreFilesPattern;

        private ListMultimap<String, RuleConfig> rules = ImmutableListMultimap.of();

        private boolean failFast;

        private String enableAfter;

        private List<String> imports = Collections.emptyList();

        public Builder() {
            // Used primarily by JSON deserialization
        }

        public Builder(Config config) {
            this.ignoreContextPattern = config.getIgnoreContextPattern();
            this.ignoreFilesPattern = config.getIgnoreFilesPattern();
            this.rules = config.getRules();
            this.failFast = config.isFailFast();
            this.enableAfter = config.getEnableAfter();
            this.imports = config.getImports();
        }

        @JsonProperty("ignore-context-pattern")
        public Builder withIgnoreContextPattern(String ignoreContextPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIgnoreContextPattern(Pattern ignoreContextPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("ignore-files-pattern")
        public Builder withIgnoreFilesPattern(String ignoreFilesPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIgnoreFilesPattern(Pattern ignoreFilesPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("rules")
        @JsonDeserialize(using = RuleConfigDeserializer.class)
        public Builder withRules(ListMultimap<String, RuleConfig> rules) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("fail-fast")
        public Builder withFailFast(boolean failFast) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("enable-after")
        public Builder withEnableAfter(String enableAfter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonProperty("import")
        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        public Builder withImports(String... imports) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Config build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class RuleConfigDeserializer extends JsonDeserializer<Object> {

        private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

        private static final TypeReference<Map<String, Object>> VALUE_TYPE_REF = new TypeReference<Map<String, Object>>() {
        };

        @Override
        public ListMultimap<String, RuleConfig> deserialize(JsonParser jsonParser, DeserializationContext context) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void populateConfigValue(ImmutableListMultimap.Builder<String, RuleConfig> ruleConfigs, String key, Object value) {
            try {
                boolean ruleEnabled = OBJECT_MAPPER.convertValue(value, boolean.class);
                ruleConfigs.put(key, ruleEnabled ? RuleConfig.enabled() : RuleConfig.disabled());
            } catch (IllegalArgumentException e) {
                RuleConfig ruleConfig = OBJECT_MAPPER.convertValue(value, RuleConfig.class);
                ruleConfigs.put(key, ruleConfig);
            }
        }
    }
}
