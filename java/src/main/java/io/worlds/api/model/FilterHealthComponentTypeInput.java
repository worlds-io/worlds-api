package io.worlds.api.model;

import java.util.Objects;

/**
 * `FilterHealthComponentTypeInput` allows for filtering based on a HealthComponentType. Only one field should be provided per filter object.
 */
public class FilterHealthComponentTypeInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<HealthComponentType> eq = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<HealthComponentType> ne = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<HealthComponentType> in;

    public FilterHealthComponentTypeInput() {
    }

    public FilterHealthComponentTypeInput(org.springframework.graphql.data.ArgumentValue<HealthComponentType> eq, org.springframework.graphql.data.ArgumentValue<HealthComponentType> ne, java.util.List<HealthComponentType> in) {
        this.eq = eq;
        this.ne = ne;
        this.in = in;
    }

    public org.springframework.graphql.data.ArgumentValue<HealthComponentType> getEq() {
        return eq;
    }
    public void setEq(org.springframework.graphql.data.ArgumentValue<HealthComponentType> eq) {
        this.eq = eq;
    }

    public org.springframework.graphql.data.ArgumentValue<HealthComponentType> getNe() {
        return ne;
    }
    public void setNe(org.springframework.graphql.data.ArgumentValue<HealthComponentType> ne) {
        this.ne = ne;
    }

    public java.util.List<HealthComponentType> getIn() {
        return in;
    }
    public void setIn(java.util.List<HealthComponentType> in) {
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
        final FilterHealthComponentTypeInput that = (FilterHealthComponentTypeInput) obj;
        return Objects.equals(eq, that.eq)
            && Objects.equals(ne, that.ne)
            && Objects.equals(in, that.in);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eq, ne, in);
    }


    public static FilterHealthComponentTypeInput.Builder builder() {
        return new FilterHealthComponentTypeInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<HealthComponentType> eq = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<HealthComponentType> ne = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<HealthComponentType> in;

        public Builder() {
        }

        public Builder setEq(org.springframework.graphql.data.ArgumentValue<HealthComponentType> eq) {
            this.eq = eq;
            return this;
        }

        public Builder setNe(org.springframework.graphql.data.ArgumentValue<HealthComponentType> ne) {
            this.ne = ne;
            return this;
        }

        public Builder setIn(java.util.List<HealthComponentType> in) {
            this.in = in;
            return this;
        }


        public FilterHealthComponentTypeInput build() {
            return new FilterHealthComponentTypeInput(eq, ne, in);
        }

    }
}
