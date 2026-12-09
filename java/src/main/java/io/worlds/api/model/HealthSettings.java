package io.worlds.api.model;

import java.util.Objects;

/**
 * The thresholds the status checker applies. These are set by Worlds and are the same for every customer.
 */
public class HealthSettings implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private java.time.Duration staleAfter;
    @jakarta.validation.constraints.NotNull
    private java.time.Duration checkInterval;
    @jakarta.validation.constraints.NotNull
    private java.time.Duration delayedAfter;
    private double siteDegradedDownPercent;

    public HealthSettings() {
    }

    public HealthSettings(java.time.Duration staleAfter, java.time.Duration checkInterval, java.time.Duration delayedAfter, double siteDegradedDownPercent) {
        this.staleAfter = staleAfter;
        this.checkInterval = checkInterval;
        this.delayedAfter = delayedAfter;
        this.siteDegradedDownPercent = siteDegradedDownPercent;
    }

    /**
     * How long a component may go without checking in before it is `DOWN`.
     */
    public java.time.Duration getStaleAfter() {
        return staleAfter;
    }
    /**
     * How long a component may go without checking in before it is `DOWN`.
     */
    public void setStaleAfter(java.time.Duration staleAfter) {
        this.staleAfter = staleAfter;
    }

    /**
     * How often the status checker runs.
     */
    public java.time.Duration getCheckInterval() {
        return checkInterval;
    }
    /**
     * How often the status checker runs.
     */
    public void setCheckInterval(java.time.Duration checkInterval) {
        this.checkInterval = checkInterval;
    }

    /**
     * How old `Health.checkedAt` may be before status checking counts as delayed.
     */
    public java.time.Duration getDelayedAfter() {
        return delayedAfter;
    }
    /**
     * How old `Health.checkedAt` may be before status checking counts as delayed.
     */
    public void setDelayedAfter(java.time.Duration delayedAfter) {
        this.delayedAfter = delayedAfter;
    }

    /**
     * The percentage of a site's enabled devices that may be down before the site is `DEGRADED`. At `0`,
one down device makes the site `DEGRADED`.
     */
    public double getSiteDegradedDownPercent() {
        return siteDegradedDownPercent;
    }
    /**
     * The percentage of a site's enabled devices that may be down before the site is `DEGRADED`. At `0`,
one down device makes the site `DEGRADED`.
     */
    public void setSiteDegradedDownPercent(double siteDegradedDownPercent) {
        this.siteDegradedDownPercent = siteDegradedDownPercent;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final HealthSettings that = (HealthSettings) obj;
        return Objects.equals(staleAfter, that.staleAfter)
            && Objects.equals(checkInterval, that.checkInterval)
            && Objects.equals(delayedAfter, that.delayedAfter)
            && Objects.equals(siteDegradedDownPercent, that.siteDegradedDownPercent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(staleAfter, checkInterval, delayedAfter, siteDegradedDownPercent);
    }


    public static HealthSettings.Builder builder() {
        return new HealthSettings.Builder();
    }

    public static class Builder {

        private java.time.Duration staleAfter;
        private java.time.Duration checkInterval;
        private java.time.Duration delayedAfter;
        private double siteDegradedDownPercent;

        public Builder() {
        }

        /**
         * How long a component may go without checking in before it is `DOWN`.
         */
        public Builder setStaleAfter(java.time.Duration staleAfter) {
            this.staleAfter = staleAfter;
            return this;
        }

        /**
         * How often the status checker runs.
         */
        public Builder setCheckInterval(java.time.Duration checkInterval) {
            this.checkInterval = checkInterval;
            return this;
        }

        /**
         * How old `Health.checkedAt` may be before status checking counts as delayed.
         */
        public Builder setDelayedAfter(java.time.Duration delayedAfter) {
            this.delayedAfter = delayedAfter;
            return this;
        }

        /**
         * The percentage of a site's enabled devices that may be down before the site is `DEGRADED`. At `0`,
one down device makes the site `DEGRADED`.
         */
        public Builder setSiteDegradedDownPercent(double siteDegradedDownPercent) {
            this.siteDegradedDownPercent = siteDegradedDownPercent;
            return this;
        }


        public HealthSettings build() {
            return new HealthSettings(staleAfter, checkInterval, delayedAfter, siteDegradedDownPercent);
        }

    }
}
