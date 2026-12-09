package io.worlds.api.model;

import java.util.Objects;

/**
 * Counts of a set of components by status.
 */
public class HealthStatusCounts implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private int total;
    private int healthy;
    private int degraded;
    private int down;
    private int pending;
    private int disabled;

    public HealthStatusCounts() {
    }

    public HealthStatusCounts(int total, int healthy, int degraded, int down, int pending, int disabled) {
        this.total = total;
        this.healthy = healthy;
        this.degraded = degraded;
        this.down = down;
        this.pending = pending;
        this.disabled = disabled;
    }

    /**
     * Every component in the set.
     */
    public int getTotal() {
        return total;
    }
    /**
     * Every component in the set.
     */
    public void setTotal(int total) {
        this.total = total;
    }

    /**
     * Components that are `HEALTHY`.
     */
    public int getHealthy() {
        return healthy;
    }
    /**
     * Components that are `HEALTHY`.
     */
    public void setHealthy(int healthy) {
        this.healthy = healthy;
    }

    /**
     * Components that are `DEGRADED`.
     */
    public int getDegraded() {
        return degraded;
    }
    /**
     * Components that are `DEGRADED`.
     */
    public void setDegraded(int degraded) {
        this.degraded = degraded;
    }

    /**
     * Components that are `DOWN`.
     */
    public int getDown() {
        return down;
    }
    /**
     * Components that are `DOWN`.
     */
    public void setDown(int down) {
        this.down = down;
    }

    /**
     * Components that are `PENDING`.
     */
    public int getPending() {
        return pending;
    }
    /**
     * Components that are `PENDING`.
     */
    public void setPending(int pending) {
        this.pending = pending;
    }

    /**
     * Components that are `DISABLED`.
     */
    public int getDisabled() {
        return disabled;
    }
    /**
     * Components that are `DISABLED`.
     */
    public void setDisabled(int disabled) {
        this.disabled = disabled;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final HealthStatusCounts that = (HealthStatusCounts) obj;
        return Objects.equals(total, that.total)
            && Objects.equals(healthy, that.healthy)
            && Objects.equals(degraded, that.degraded)
            && Objects.equals(down, that.down)
            && Objects.equals(pending, that.pending)
            && Objects.equals(disabled, that.disabled);
    }

    @Override
    public int hashCode() {
        return Objects.hash(total, healthy, degraded, down, pending, disabled);
    }


    public static HealthStatusCounts.Builder builder() {
        return new HealthStatusCounts.Builder();
    }

    public static class Builder {

        private int total;
        private int healthy;
        private int degraded;
        private int down;
        private int pending;
        private int disabled;

        public Builder() {
        }

        /**
         * Every component in the set.
         */
        public Builder setTotal(int total) {
            this.total = total;
            return this;
        }

        /**
         * Components that are `HEALTHY`.
         */
        public Builder setHealthy(int healthy) {
            this.healthy = healthy;
            return this;
        }

        /**
         * Components that are `DEGRADED`.
         */
        public Builder setDegraded(int degraded) {
            this.degraded = degraded;
            return this;
        }

        /**
         * Components that are `DOWN`.
         */
        public Builder setDown(int down) {
            this.down = down;
            return this;
        }

        /**
         * Components that are `PENDING`.
         */
        public Builder setPending(int pending) {
            this.pending = pending;
            return this;
        }

        /**
         * Components that are `DISABLED`.
         */
        public Builder setDisabled(int disabled) {
            this.disabled = disabled;
            return this;
        }


        public HealthStatusCounts build() {
            return new HealthStatusCounts(total, healthy, degraded, down, pending, disabled);
        }

    }
}
