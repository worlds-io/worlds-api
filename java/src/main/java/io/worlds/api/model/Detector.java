package io.worlds.api.model;

import java.util.Objects;

/**
 * A detector is a model running on one or more devices. A detector that runs on many devices is one
detector; its health on each device is `DeviceDetector.health`.
 */
public class Detector implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String name;
    private boolean enabled;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Device> devices;
    private Health health;

    public Detector() {
    }

    public Detector(String id, String name, boolean enabled, java.util.List<Device> devices, Health health) {
        this.id = id;
        this.name = name;
        this.enabled = enabled;
        this.devices = devices;
        this.health = health;
    }

    /**
     * The unique identifier of the detector.
     */
    public String getId() {
        return id;
    }
    /**
     * The unique identifier of the detector.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The name of the detector.
     */
    public String getName() {
        return name;
    }
    /**
     * The name of the detector.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * `true` if the detector is turned on.
     */
    public boolean getEnabled() {
        return enabled;
    }
    /**
     * `true` if the detector is turned on.
     */
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * The devices this detector runs on, limited to the devices the caller can read.
     */
    public java.util.List<Device> getDevices() {
        return devices;
    }
    /**
     * The devices this detector runs on, limited to the devices the caller can read.
     */
    public void setDevices(java.util.List<Device> devices) {
        this.devices = devices;
    }

    /**
     * The detector's own health, from its check-ins. Null while site health is not enabled for the caller.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The detector's own health, from its check-ins. Null while site health is not enabled for the caller.
     */
    public void setHealth(Health health) {
        this.health = health;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Detector that = (Detector) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(enabled, that.enabled)
            && Objects.equals(devices, that.devices)
            && Objects.equals(health, that.health);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, enabled, devices, health);
    }


    public static Detector.Builder builder() {
        return new Detector.Builder();
    }

    public static class Builder {

        private String id;
        private String name;
        private boolean enabled;
        private java.util.List<Device> devices;
        private Health health;

        public Builder() {
        }

        /**
         * The unique identifier of the detector.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The name of the detector.
         */
        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        /**
         * `true` if the detector is turned on.
         */
        public Builder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The devices this detector runs on, limited to the devices the caller can read.
         */
        public Builder setDevices(java.util.List<Device> devices) {
            this.devices = devices;
            return this;
        }

        /**
         * The detector's own health, from its check-ins. Null while site health is not enabled for the caller.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }


        public Detector build() {
            return new Detector(id, name, enabled, devices, health);
        }

    }
}
