package io.worlds.api.model;

import java.util.Objects;

/**
 * `FilterHealthStatusInput` allows for filtering based on a HealthStatus. Only one field should be provided per filter object.
 */
public class FilterHealthStatusInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<HealthStatus> eq = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<HealthStatus> ne = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<HealthStatus> in;

    public FilterHealthStatusInput() {
    }

    public FilterHealthStatusInput(org.springframework.graphql.data.ArgumentValue<HealthStatus> eq, org.springframework.graphql.data.ArgumentValue<HealthStatus> ne, java.util.List<HealthStatus> in) {
        this.eq = eq;
        this.ne = ne;
        this.in = in;
    }

    public org.springframework.graphql.data.ArgumentValue<HealthStatus> getEq() {
        return eq;
    }
    public void setEq(org.springframework.graphql.data.ArgumentValue<HealthStatus> eq) {
        this.eq = eq;
    }

    public org.springframework.graphql.data.ArgumentValue<HealthStatus> getNe() {
        return ne;
    }
    public void setNe(org.springframework.graphql.data.ArgumentValue<HealthStatus> ne) {
        this.ne = ne;
    }

    public java.util.List<HealthStatus> getIn() {
        return in;
    }
    public void setIn(java.util.List<HealthStatus> in) {
        this.in = in;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final FilterHealthStatusInput that = (FilterHealthStatusInput) obj;
        return Objects.equals(eq, that.eq)
            && Objects.equals(ne, that.ne)
            && Objects.equals(in, that.in);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eq, ne, in);
    }


    public static FilterHealthStatusInput.Builder builder() {
        return new FilterHealthStatusInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<HealthStatus> eq = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<HealthStatus> ne = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<HealthStatus> in;

        public Builder() {
        }

        public Builder setEq(org.springframework.graphql.data.ArgumentValue<HealthStatus> eq) {
            this.eq = eq;
            return this;
        }

        public Builder setNe(org.springframework.graphql.data.ArgumentValue<HealthStatus> ne) {
            this.ne = ne;
            return this;
        }

        public Builder setIn(java.util.List<HealthStatus> in) {
            this.in = in;
            return this;
        }


        public FilterHealthStatusInput build() {
            return new FilterHealthStatusInput(eq, ne, in);
        }

    }
}
