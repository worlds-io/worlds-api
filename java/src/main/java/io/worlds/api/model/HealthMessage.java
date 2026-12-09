package io.worlds.api.model;

import java.util.Objects;

/**
 * A message from a `health` subscription describing one site's or component's status.
 */
public class HealthMessage implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private HealthComponentRef component;
    @jakarta.validation.constraints.NotNull
    private java.util.List<String> siteIds;
    @jakarta.validation.constraints.NotNull
    private Health health;
    private HealthStatus previousStatus;
    @jakarta.validation.constraints.NotNull
    private MessageState state;

    public HealthMessage() {
    }

    public HealthMessage(HealthComponentRef component, java.util.List<String> siteIds, Health health, HealthStatus previousStatus, MessageState state) {
        this.component = component;
        this.siteIds = siteIds;
        this.health = health;
        this.previousStatus = previousStatus;
        this.state = state;
    }

    /**
     * The site or component.
     */
    public HealthComponentRef getComponent() {
        return component;
    }
    /**
     * The site or component.
     */
    public void setComponent(HealthComponentRef component) {
        this.component = component;
    }

    /**
     * The sites the component belongs to or serves, limited to the sites the caller can read. For a site,
its own id. For a detector, the sites of the devices it runs on. On an `END` message, the sites it
had while watched.
     */
    public java.util.List<String> getSiteIds() {
        return siteIds;
    }
    /**
     * The sites the component belongs to or serves, limited to the sites the caller can read. For a site,
its own id. For a detector, the sites of the devices it runs on. On an `END` message, the sites it
had while watched.
     */
    public void setSiteIds(java.util.List<String> siteIds) {
        this.siteIds = siteIds;
    }

    /**
     * The component's health. On an `END` message, the health it had while watched, since `END` closes
out that status; its new health arrives in the next `START`, if it comes to match the filter again.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The component's health. On an `END` message, the health it had while watched, since `END` closes
out that status; its new health arrives in the next `START`, if it comes to match the filter again.
     */
    public void setHealth(Health health) {
        this.health = health;
    }

    /**
     * The status before this change. Null on `START` and `END` messages.
     */
    public HealthStatus getPreviousStatus() {
        return previousStatus;
    }
    /**
     * The status before this change. Null on `START` and `END` messages.
     */
    public void setPreviousStatus(HealthStatus previousStatus) {
        this.previousStatus = previousStatus;
    }

    /**
     * `START` when a component enters the watched set, including the baseline emitted on subscribe.
`UPDATE` for a change of status, reason or cause. `END` when a watched component leaves the set
because it stopped matching the filter, is no longer visible to the caller, or was deleted; nothing
further follows for it unless it matches again, which starts it again with `START`.
     */
    public MessageState getState() {
        return state;
    }
    /**
     * `START` when a component enters the watched set, including the baseline emitted on subscribe.
`UPDATE` for a change of status, reason or cause. `END` when a watched component leaves the set
because it stopped matching the filter, is no longer visible to the caller, or was deleted; nothing
further follows for it unless it matches again, which starts it again with `START`.
     */
    public void setState(MessageState state) {
        this.state = state;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final HealthMessage that = (HealthMessage) obj;
        return Objects.equals(component, that.component)
            && Objects.equals(siteIds, that.siteIds)
            && Objects.equals(health, that.health)
            && Objects.equals(previousStatus, that.previousStatus)
            && Objects.equals(state, that.state);
    }

    @Override
    public int hashCode() {
        return Objects.hash(component, siteIds, health, previousStatus, state);
    }


    public static HealthMessage.Builder builder() {
        return new HealthMessage.Builder();
    }

    public static class Builder {

        private HealthComponentRef component;
        private java.util.List<String> siteIds;
        private Health health;
        private HealthStatus previousStatus;
        private MessageState state;

        public Builder() {
        }

        /**
         * The site or component.
         */
        public Builder setComponent(HealthComponentRef component) {
            this.component = component;
            return this;
        }

        /**
         * The sites the component belongs to or serves, limited to the sites the caller can read. For a site,
its own id. For a detector, the sites of the devices it runs on. On an `END` message, the sites it
had while watched.
         */
        public Builder setSiteIds(java.util.List<String> siteIds) {
            this.siteIds = siteIds;
            return this;
        }

        /**
         * The component's health. On an `END` message, the health it had while watched, since `END` closes
out that status; its new health arrives in the next `START`, if it comes to match the filter again.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }

        /**
         * The status before this change. Null on `START` and `END` messages.
         */
        public Builder setPreviousStatus(HealthStatus previousStatus) {
            this.previousStatus = previousStatus;
            return this;
        }

        /**
         * `START` when a component enters the watched set, including the baseline emitted on subscribe.
`UPDATE` for a change of status, reason or cause. `END` when a watched component leaves the set
because it stopped matching the filter, is no longer visible to the caller, or was deleted; nothing
further follows for it unless it matches again, which starts it again with `START`.
         */
        public Builder setState(MessageState state) {
            this.state = state;
            return this;
        }


        public HealthMessage build() {
            return new HealthMessage(component, siteIds, health, previousStatus, state);
        }

    }
}
