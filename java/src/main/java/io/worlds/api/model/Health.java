package io.worlds.api.model;

import java.util.Objects;

/**
 * The health of a site or one of its components, as last judged by the status checker.

The checker judges every component on a fixed interval from the signals it already reports, such as
heartbeats and check-ins. Every level of the API (sites, edges, transcoders, devices and detectors)
uses this same type and the same statuses, so any two callers asking about the same component get the
same answer.
 */
public class Health implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private HealthStatus status;
    private HealthReason reason;
    @jakarta.validation.constraints.NotNull
    private java.time.OffsetDateTime since;
    @jakarta.validation.constraints.NotNull
    private java.time.OffsetDateTime checkedAt;

    public Health() {
    }

    public Health(HealthStatus status, HealthReason reason, java.time.OffsetDateTime since, java.time.OffsetDateTime checkedAt) {
        this.status = status;
        this.reason = reason;
        this.since = since;
        this.checkedAt = checkedAt;
    }

    /**
     * The current status.
     */
    public HealthStatus getStatus() {
        return status;
    }
    /**
     * The current status.
     */
    public void setStatus(HealthStatus status) {
        this.status = status;
    }

    /**
     * Why the component has this status. Null when `status` is `HEALTHY`.
     */
    public HealthReason getReason() {
        return reason;
    }
    /**
     * Why the component has this status. Null when `status` is `HEALTHY`.
     */
    public void setReason(HealthReason reason) {
        this.reason = reason;
    }

    /**
     * When the component entered its current `status`.
     */
    public java.time.OffsetDateTime getSince() {
        return since;
    }
    /**
     * When the component entered its current `status`.
     */
    public void setSince(java.time.OffsetDateTime since) {
        this.since = since;
    }

    /**
     * When the status checker last checked this type of component. If this is well behind the current
time, status checking is delayed and `status` may be out of date.
     */
    public java.time.OffsetDateTime getCheckedAt() {
        return checkedAt;
    }
    /**
     * When the status checker last checked this type of component. If this is well behind the current
time, status checking is delayed and `status` may be out of date.
     */
    public void setCheckedAt(java.time.OffsetDateTime checkedAt) {
        this.checkedAt = checkedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Health that = (Health) obj;
        return Objects.equals(status, that.status)
            && Objects.equals(reason, that.reason)
            && Objects.equals(since, that.since)
            && Objects.equals(checkedAt, that.checkedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, reason, since, checkedAt);
    }


    public static Health.Builder builder() {
        return new Health.Builder();
    }

    public static class Builder {

        private HealthStatus status;
        private HealthReason reason;
        private java.time.OffsetDateTime since;
        private java.time.OffsetDateTime checkedAt;

        public Builder() {
        }

        /**
         * The current status.
         */
        public Builder setStatus(HealthStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Why the component has this status. Null when `status` is `HEALTHY`.
         */
        public Builder setReason(HealthReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * When the component entered its current `status`.
         */
        public Builder setSince(java.time.OffsetDateTime since) {
            this.since = since;
            return this;
        }

        /**
         * When the status checker last checked this type of component. If this is well behind the current
time, status checking is delayed and `status` may be out of date.
         */
        public Builder setCheckedAt(java.time.OffsetDateTime checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }


        public Health build() {
            return new Health(status, reason, since, checkedAt);
        }

    }
}
