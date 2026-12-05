package io.worlds.api.model;

import java.util.Objects;

/**
 * Why a site or component has its status.
 */
public class HealthReason implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private HealthReasonCode code;
    @jakarta.validation.constraints.NotNull
    private String message;
    private java.time.OffsetDateTime lastSeen;
    private HealthComponentRef cause;
    private String disabledBy;

    public HealthReason() {
    }

    public HealthReason(HealthReasonCode code, String message, java.time.OffsetDateTime lastSeen, HealthComponentRef cause, String disabledBy) {
        this.code = code;
        this.message = message;
        this.lastSeen = lastSeen;
        this.cause = cause;
        this.disabledBy = disabledBy;
    }

    /**
     * A stable code for the rule that set the status. Use this, not `message`, in automations.
     */
    public HealthReasonCode getCode() {
        return code;
    }
    /**
     * A stable code for the rule that set the status. Use this, not `message`, in automations.
     */
    public void setCode(HealthReasonCode code) {
        this.code = code;
    }

    /**
     * A short description of the problem and one step to take, written for customers.
     */
    public String getMessage() {
        return message;
    }
    /**
     * A short description of the problem and one step to take, written for customers.
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * The last time the component checked in, when the rule judged a check-in.
     */
    public java.time.OffsetDateTime getLastSeen() {
        return lastSeen;
    }
    /**
     * The last time the component checked in, when the rule judged a check-in.
     */
    public void setLastSeen(java.time.OffsetDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }

    /**
     * The upstream component this status is caused by, when another component's failure explains it.
For example, a device behind a down edge is caused by that edge.
     */
    public HealthComponentRef getCause() {
        return cause;
    }
    /**
     * The upstream component this status is caused by, when another component's failure explains it.
For example, a device behind a down edge is caused by that edge.
     */
    public void setCause(HealthComponentRef cause) {
        this.cause = cause;
    }

    /**
     * Who turned the component off, when `code` is `TURNED_OFF` and it is known.
     */
    public String getDisabledBy() {
        return disabledBy;
    }
    /**
     * Who turned the component off, when `code` is `TURNED_OFF` and it is known.
     */
    public void setDisabledBy(String disabledBy) {
        this.disabledBy = disabledBy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final HealthReason that = (HealthReason) obj;
        return Objects.equals(code, that.code)
            && Objects.equals(message, that.message)
            && Objects.equals(lastSeen, that.lastSeen)
            && Objects.equals(cause, that.cause)
            && Objects.equals(disabledBy, that.disabledBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, message, lastSeen, cause, disabledBy);
    }


    public static HealthReason.Builder builder() {
        return new HealthReason.Builder();
    }

    public static class Builder {

        private HealthReasonCode code;
        private String message;
        private java.time.OffsetDateTime lastSeen;
        private HealthComponentRef cause;
        private String disabledBy;

        public Builder() {
        }

        /**
         * A stable code for the rule that set the status. Use this, not `message`, in automations.
         */
        public Builder setCode(HealthReasonCode code) {
            this.code = code;
            return this;
        }

        /**
         * A short description of the problem and one step to take, written for customers.
         */
        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        /**
         * The last time the component checked in, when the rule judged a check-in.
         */
        public Builder setLastSeen(java.time.OffsetDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        /**
         * The upstream component this status is caused by, when another component's failure explains it.
For example, a device behind a down edge is caused by that edge.
         */
        public Builder setCause(HealthComponentRef cause) {
            this.cause = cause;
            return this;
        }

        /**
         * Who turned the component off, when `code` is `TURNED_OFF` and it is known.
         */
        public Builder setDisabledBy(String disabledBy) {
            this.disabledBy = disabledBy;
            return this;
        }


        public HealthReason build() {
            return new HealthReason(code, message, lastSeen, cause, disabledBy);
        }

    }
}
