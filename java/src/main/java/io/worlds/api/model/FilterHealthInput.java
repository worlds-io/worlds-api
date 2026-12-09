package io.worlds.api.model;

import java.util.Objects;

/**
 * FilterHealthInput filters sites or components by their health. Rejected with an error while site health
is not enabled for the caller.
Only one field should be provided per Filter object unless using an operator (`and` `or` `not`) as specified below.
 */
public class FilterHealthInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> status = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> since = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<FilterHealthInput> and;
    private java.util.List<FilterHealthInput> or;
    private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

    public FilterHealthInput() {
    }

    public FilterHealthInput(org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> status, org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> since, java.util.List<FilterHealthInput> and, java.util.List<FilterHealthInput> or, org.springframework.graphql.data.ArgumentValue<FilterHealthInput> not) {
        this.status = status;
        this.since = since;
        this.and = and;
        this.or = or;
        this.not = not;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> getStatus() {
        return status;
    }
    public void setStatus(org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> status) {
        this.status = status;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> getSince() {
        return since;
    }
    public void setSince(org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> since) {
        this.since = since;
    }

    public java.util.List<FilterHealthInput> getAnd() {
        return and;
    }
    public void setAnd(java.util.List<FilterHealthInput> and) {
        this.and = and;
    }

    public java.util.List<FilterHealthInput> getOr() {
        return or;
    }
    public void setOr(java.util.List<FilterHealthInput> or) {
        this.or = or;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthInput> getNot() {
        return not;
    }
    public void setNot(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> not) {
        this.not = not;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final FilterHealthInput that = (FilterHealthInput) obj;
        return Objects.equals(status, that.status)
            && Objects.equals(since, that.since)
            && Objects.equals(and, that.and)
            && Objects.equals(or, that.or)
            && Objects.equals(not, that.not);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, since, and, or, not);
    }


    public static FilterHealthInput.Builder builder() {
        return new FilterHealthInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> status = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> since = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<FilterHealthInput> and;
        private java.util.List<FilterHealthInput> or;
        private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setStatus(org.springframework.graphql.data.ArgumentValue<FilterHealthStatusInput> status) {
            this.status = status;
            return this;
        }

        public Builder setSince(org.springframework.graphql.data.ArgumentValue<FilterDateTimeOffsetInput> since) {
            this.since = since;
            return this;
        }

        public Builder setAnd(java.util.List<FilterHealthInput> and) {
            this.and = and;
            return this;
        }

        public Builder setOr(java.util.List<FilterHealthInput> or) {
            this.or = or;
            return this;
        }

        public Builder setNot(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> not) {
            this.not = not;
            return this;
        }


        public FilterHealthInput build() {
            return new FilterHealthInput(status, since, and, or, not);
        }

    }
}
