package io.worlds.api.model;

import java.util.Objects;

/**
 * A detector as it runs on one device.
 */
public class DeviceDetector implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private Detector detector;
    private Health health;

    public DeviceDetector() {
    }

    public DeviceDetector(Detector detector, Health health) {
        this.detector = detector;
        this.health = health;
    }

    /**
     * The detector.
     */
    public Detector getDetector() {
        return detector;
    }
    /**
     * The detector.
     */
    public void setDetector(Detector detector) {
        this.detector = detector;
    }

    /**
     * The detector's health on this device. While the device is down, an enabled detector is `DOWN` with
the device's `cause`, or the device itself when the device has none. Otherwise, and always for a
`DISABLED` detector, it is the detector's own health. Null while site health is not enabled for the
caller.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The detector's health on this device. While the device is down, an enabled detector is `DOWN` with
the device's `cause`, or the device itself when the device has none. Otherwise, and always for a
`DISABLED` detector, it is the detector's own health. Null while site health is not enabled for the
caller.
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
        final DeviceDetector that = (DeviceDetector) obj;
        return Objects.equals(detector, that.detector)
            && Objects.equals(health, that.health);
    }

    @Override
    public int hashCode() {
        return Objects.hash(detector, health);
    }


    public static DeviceDetector.Builder builder() {
        return new DeviceDetector.Builder();
    }

    public static class Builder {

        private Detector detector;
        private Health health;

        public Builder() {
        }

        /**
         * The detector.
         */
        public Builder setDetector(Detector detector) {
            this.detector = detector;
            return this;
        }

        /**
         * The detector's health on this device. While the device is down, an enabled detector is `DOWN` with
the device's `cause`, or the device itself when the device has none. Otherwise, and always for a
`DISABLED` detector, it is the detector's own health. Null while site health is not enabled for the
caller.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }


        public DeviceDetector build() {
            return new DeviceDetector(detector, health);
        }

    }
}
