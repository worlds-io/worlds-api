package io.worlds.api.model;

import java.util.Objects;

/**
 * This input type is used to detect what a data source sees.
 */
public class DetectSceneInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String dataSourceId;
    private java.util.List<String> tags;
    private org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> timestamp = org.springframework.graphql.data.ArgumentValue.omitted();

    public DetectSceneInput() {
    }

    public DetectSceneInput(String dataSourceId, java.util.List<String> tags, org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> timestamp) {
        this.dataSourceId = dataSourceId;
        this.tags = tags;
        this.timestamp = timestamp;
    }

    public String getDataSourceId() {
        return dataSourceId;
    }
    public void setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
    }

    public java.util.List<String> getTags() {
        return tags;
    }
    public void setTags(java.util.List<String> tags) {
        this.tags = tags;
    }

    public org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DetectSceneInput that = (DetectSceneInput) obj;
        return Objects.equals(dataSourceId, that.dataSourceId)
            && Objects.equals(tags, that.tags)
            && Objects.equals(timestamp, that.timestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataSourceId, tags, timestamp);
    }


    public static DetectSceneInput.Builder builder() {
        return new DetectSceneInput.Builder();
    }

    public static class Builder {

        private String dataSourceId;
        private java.util.List<String> tags;
        private org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> timestamp = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setDataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }

        public Builder setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }

        public Builder setTimestamp(org.springframework.graphql.data.ArgumentValue<java.time.OffsetDateTime> timestamp) {
            this.timestamp = timestamp;
            return this;
        }


        public DetectSceneInput build() {
            return new DetectSceneInput(dataSourceId, tags, timestamp);
        }

    }
}
