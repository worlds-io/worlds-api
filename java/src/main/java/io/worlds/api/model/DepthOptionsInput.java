package io.worlds.api.model;

import java.util.Objects;

public class DepthOptionsInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<Boolean> includeNormals = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<Boolean> includeConfidence = org.springframework.graphql.data.ArgumentValue.omitted();

    public DepthOptionsInput() {
    }

    public DepthOptionsInput(org.springframework.graphql.data.ArgumentValue<Boolean> includeNormals, org.springframework.graphql.data.ArgumentValue<Boolean> includeConfidence) {
        this.includeNormals = includeNormals;
        this.includeConfidence = includeConfidence;
    }

    public org.springframework.graphql.data.ArgumentValue<Boolean> getIncludeNormals() {
        return includeNormals;
    }
    public void setIncludeNormals(org.springframework.graphql.data.ArgumentValue<Boolean> includeNormals) {
        this.includeNormals = includeNormals;
    }

    public org.springframework.graphql.data.ArgumentValue<Boolean> getIncludeConfidence() {
        return includeConfidence;
    }
    public void setIncludeConfidence(org.springframework.graphql.data.ArgumentValue<Boolean> includeConfidence) {
        this.includeConfidence = includeConfidence;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DepthOptionsInput that = (DepthOptionsInput) obj;
        return Objects.equals(includeNormals, that.includeNormals)
            && Objects.equals(includeConfidence, that.includeConfidence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(includeNormals, includeConfidence);
    }


    public static DepthOptionsInput.Builder builder() {
        return new DepthOptionsInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<Boolean> includeNormals = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<Boolean> includeConfidence = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setIncludeNormals(org.springframework.graphql.data.ArgumentValue<Boolean> includeNormals) {
            this.includeNormals = includeNormals;
            return this;
        }

        public Builder setIncludeConfidence(org.springframework.graphql.data.ArgumentValue<Boolean> includeConfidence) {
            this.includeConfidence = includeConfidence;
            return this;
        }


        public DepthOptionsInput build() {
            return new DepthOptionsInput(includeNormals, includeConfidence);
        }

    }
}
