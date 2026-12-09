package io.worlds.api.model;

import java.util.Objects;

/**
 * FilterDetectorInput filters detectors based on criteria described below.
Only one field should be provided per Filter object unless using an operator (`and` `or` `not`) as specified below.
 */
public class FilterDetectorInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterStringInput> name = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> enabled = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> device = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
    private java.util.List<FilterDetectorInput> and;
    private java.util.List<FilterDetectorInput> or;
    private org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

    public FilterDetectorInput() {
    }

    public FilterDetectorInput(org.springframework.graphql.data.ArgumentValue<FilterIDInput> id, org.springframework.graphql.data.ArgumentValue<FilterStringInput> name, org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> enabled, org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> device, org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health, java.util.List<FilterDetectorInput> and, java.util.List<FilterDetectorInput> or, org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> not) {
        this.id = id;
        this.name = name;
        this.enabled = enabled;
        this.device = device;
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

    public org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> getEnabled() {
        return enabled;
    }
    public void setEnabled(org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> enabled) {
        this.enabled = enabled;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> getDevice() {
        return device;
    }
    public void setDevice(org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> device) {
        this.device = device;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterHealthInput> getHealth() {
        return health;
    }
    public void setHealth(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health) {
        this.health = health;
    }

    public java.util.List<FilterDetectorInput> getAnd() {
        return and;
    }
    public void setAnd(java.util.List<FilterDetectorInput> and) {
        this.and = and;
    }

    public java.util.List<FilterDetectorInput> getOr() {
        return or;
    }
    public void setOr(java.util.List<FilterDetectorInput> or) {
        this.or = or;
    }

    public org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> getNot() {
        return not;
    }
    public void setNot(org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> not) {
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
        final FilterDetectorInput that = (FilterDetectorInput) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(enabled, that.enabled)
            && Objects.equals(device, that.device)
            && Objects.equals(health, that.health)
            && Objects.equals(and, that.and)
            && Objects.equals(or, that.or)
            && Objects.equals(not, that.not);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, enabled, device, health, and, or, not);
    }


    public static FilterDetectorInput.Builder builder() {
        return new FilterDetectorInput.Builder();
    }

    public static class Builder {

        private org.springframework.graphql.data.ArgumentValue<FilterIDInput> id = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterStringInput> name = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> enabled = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> device = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health = org.springframework.graphql.data.ArgumentValue.omitted();
        private java.util.List<FilterDetectorInput> and;
        private java.util.List<FilterDetectorInput> or;
        private org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> not = org.springframework.graphql.data.ArgumentValue.omitted();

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

        public Builder setEnabled(org.springframework.graphql.data.ArgumentValue<FilterBooleanInput> enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder setDevice(org.springframework.graphql.data.ArgumentValue<FilterDeviceInput> device) {
            this.device = device;
            return this;
        }

        public Builder setHealth(org.springframework.graphql.data.ArgumentValue<FilterHealthInput> health) {
            this.health = health;
            return this;
        }

        public Builder setAnd(java.util.List<FilterDetectorInput> and) {
            this.and = and;
            return this;
        }

        public Builder setOr(java.util.List<FilterDetectorInput> or) {
            this.or = or;
            return this;
        }

        public Builder setNot(org.springframework.graphql.data.ArgumentValue<FilterDetectorInput> not) {
            this.not = not;
            return this;
        }


        public FilterDetectorInput build() {
            return new FilterDetectorInput(id, name, enabled, device, health, and, or, not);
        }

    }
}
