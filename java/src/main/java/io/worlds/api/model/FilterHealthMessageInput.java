package io.worlds.api.model;

import java.util.Objects;

/**
 * FilterHealthMessageInput selects the sites and components a `health` subscription watches.
Only one field should be provided per Filter object unless using an operator (`and` `or` `not`) as specified below.
 */
public class FilterHealthMessageInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> type = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> state = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<FilterHealthMessageInput> and;
    private java.util.List<FilterHealthMessageInput> or;
    private org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

    public FilterHealthMessageInput() {
    }

    public FilterHealthMessageInput(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id, org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> type, org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site, org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health, org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> state, java.util.List<FilterHealthMessageInput> and, java.util.List<FilterHealthMessageInput> or, org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> not) {
        this.id = id;
        this.type = type;
        this.site = site;
        this.health = health;
        this.state = state;
        this.and = and;
        this.or = or;
        this.not = not;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterIDInput> getId() {
        return id;
    }
    public void setId(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id) {
        this.id = id;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> getType() {
        return type;
    }
    public void setType(org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> type) {
        this.type = type;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterSiteInput> getSite() {
        return site;
    }
    public void setSite(org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site) {
        this.site = site;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthInput> getHealth() {
        return health;
    }
    public void setHealth(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health) {
        this.health = health;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> getState() {
        return state;
    }
    public void setState(org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> state) {
        this.state = state;
    }

    public java.util.List<FilterHealthMessageInput> getAnd() {
        return and;
    }
    public void setAnd(java.util.List<FilterHealthMessageInput> and) {
        this.and = and;
    }

    public java.util.List<FilterHealthMessageInput> getOr() {
        return or;
    }
    public void setOr(java.util.List<FilterHealthMessageInput> or) {
        this.or = or;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> getNot() {
        return not;
    }
    public void setNot(org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> not) {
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
        final FilterHealthMessageInput that = (FilterHealthMessageInput) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(type, that.type)
            && Objects.equals(site, that.site)
            && Objects.equals(health, that.health)
            && Objects.equals(state, that.state)
            && Objects.equals(and, that.and)
            && Objects.equals(or, that.or)
            && Objects.equals(not, that.not);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, site, health, state, and, or, not);
    }


    public static FilterHealthMessageInput.Builder builder() {
        return new FilterHealthMessageInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> type = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> state = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<FilterHealthMessageInput> and;
        private java.util.List<FilterHealthMessageInput> or;
        private org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setId(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id) {
            this.id = id;
            return this;
        }

        public Builder setType(org.springframework.graphql.data.ArgumentValue<FilterHealthComponentTypeInput> type) {
            this.type = type;
            return this;
        }

        public Builder setSite(org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site) {
            this.site = site;
            return this;
        }

        public Builder setHealth(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health) {
            this.health = health;
            return this;
        }

        public Builder setState(org.springframework.graphql.data.ArgumentValue<FilterMessageStateInput> state) {
            this.state = state;
            return this;
        }

        public Builder setAnd(java.util.List<FilterHealthMessageInput> and) {
            this.and = and;
            return this;
        }

        public Builder setOr(java.util.List<FilterHealthMessageInput> or) {
            this.or = or;
            return this;
        }

        public Builder setNot(org.springframework.graphql.data.ArgumentValue<FilterHealthMessageInput> not) {
            this.not = not;
            return this;
        }


        public FilterHealthMessageInput build() {
            return new FilterHealthMessageInput(id, type, site, health, state, and, or, not);
        }

    }
}
