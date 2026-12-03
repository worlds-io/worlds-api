package io.worlds.api.model;

import java.util.Objects;

/**
 * FilterEdgeInput filters edges based on criteria described below.
Only one field should be provided per Filter object unless using an operator (`and` `or` `not`) as specified below.
 */
public class FilterEdgeInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterStringInput> name = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<FilterEdgeInput> and;
    private java.util.List<FilterEdgeInput> or;
    private org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

    public FilterEdgeInput() {
    }

    public FilterEdgeInput(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id, org.springframework.graphql.data.ArgumentValue<FilterStringInput> name, org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site, org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health, java.util.List<FilterEdgeInput> and, java.util.List<FilterEdgeInput> or, org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> not) {
        this.id = id;
        this.name = name;
        this.site = site;
        this.health = health;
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

    public org.springframework.graphql.data.ArgumentValue<FilterStringInput> getName() {
        return name;
    }
    public void setName(org.springframework.graphql.data.ArgumentValue<FilterStringInput> name) {
        this.name = name;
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

    public java.util.List<FilterEdgeInput> getAnd() {
        return and;
    }
    public void setAnd(java.util.List<FilterEdgeInput> and) {
        this.and = and;
    }

    public java.util.List<FilterEdgeInput> getOr() {
        return or;
    }
    public void setOr(java.util.List<FilterEdgeInput> or) {
        this.or = or;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> getNot() {
        return not;
    }
    public void setNot(org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> not) {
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
        final FilterEdgeInput that = (FilterEdgeInput) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(site, that.site)
            && Objects.equals(health, that.health)
            && Objects.equals(and, that.and)
            && Objects.equals(or, that.or)
            && Objects.equals(not, that.not);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, site, health, and, or, not);
    }


    public static FilterEdgeInput.Builder builder() {
        return new FilterEdgeInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterStringInput> name = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterSiteInput> site = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<FilterEdgeInput> and;
        private java.util.List<FilterEdgeInput> or;
        private org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setId(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id) {
            this.id = id;
            return this;
        }

        public Builder setName(org.springframework.graphql.data.ArgumentValue<FilterStringInput> name) {
            this.name = name;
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

        public Builder setAnd(java.util.List<FilterEdgeInput> and) {
            this.and = and;
            return this;
        }

        public Builder setOr(java.util.List<FilterEdgeInput> or) {
            this.or = or;
            return this;
        }

        public Builder setNot(org.springframework.graphql.data.ArgumentValue<FilterEdgeInput> not) {
            this.not = not;
            return this;
        }


        public FilterEdgeInput build() {
            return new FilterEdgeInput(id, name, site, health, and, or, not);
        }

    }
}
