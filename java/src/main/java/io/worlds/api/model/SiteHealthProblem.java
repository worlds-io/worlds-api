package io.worlds.api.model;

import java.util.Objects;

/**
 * One root-cause problem at a site.
 */
public class SiteHealthProblem implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private HealthComponentRef component;
    @jakarta.validation.constraints.NotNull
    private Health health;
    private int affectedDevices;

    public SiteHealthProblem() {
    }

    public SiteHealthProblem(HealthComponentRef component, Health health, int affectedDevices) {
        this.component = component;
        this.health = health;
        this.affectedDevices = affectedDevices;
    }

    /**
     * The component at fault.
     */
    public HealthComponentRef getComponent() {
        return component;
    }
    /**
     * The component at fault.
     */
    public void setComponent(HealthComponentRef component) {
        this.component = component;
    }

    /**
     * The component's health.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The component's health.
     */
    public void setHealth(Health health) {
        this.health = health;
    }

    /**
     * How many of this site's devices the problem affects. Counts only this site's devices. For a detector,
these are the devices it runs on.
     */
    public int getAffectedDevices() {
        return affectedDevices;
    }
    /**
     * How many of this site's devices the problem affects. Counts only this site's devices. For a detector,
these are the devices it runs on.
     */
    public void setAffectedDevices(int affectedDevices) {
        this.affectedDevices = affectedDevices;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SiteHealthProblem that = (SiteHealthProblem) obj;
        return Objects.equals(component, that.component)
            && Objects.equals(health, that.health)
            && Objects.equals(affectedDevices, that.affectedDevices);
    }

    @Override
    public int hashCode() {
        return Objects.hash(component, health, affectedDevices);
    }


    public static SiteHealthProblem.Builder builder() {
        return new SiteHealthProblem.Builder();
    }

    public static class Builder {

        private HealthComponentRef component;
        private Health health;
        private int affectedDevices;

        public Builder() {
        }

        /**
         * The component at fault.
         */
        public Builder setComponent(HealthComponentRef component) {
            this.component = component;
            return this;
        }

        /**
         * The component's health.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }

        /**
         * How many of this site's devices the problem affects. Counts only this site's devices. For a detector,
these are the devices it runs on.
         */
        public Builder setAffectedDevices(int affectedDevices) {
            this.affectedDevices = affectedDevices;
            return this;
        }


        public SiteHealthProblem build() {
            return new SiteHealthProblem(component, health, affectedDevices);
        }

    }
}
