package io.worlds.api.model;

/**
 * The rule that set a site's or component's status.
 */
public enum HealthReasonCode {

    /**
     * The component has not checked in within the staleness window.
     */
    NO_CHECK_IN("NO_CHECK_IN"),
    /**
     * The component has never checked in.
     */
    NEVER_REPORTED("NEVER_REPORTED"),
    /**
     * The component was turned off on purpose.
     */
    TURNED_OFF("TURNED_OFF"),
    /**
     * The component is down because the upstream component in `cause` is down.
     */
    CAUSED_BY_UPSTREAM("CAUSED_BY_UPSTREAM"),
    /**
     * The edge or transcoder has not checked in within the staleness window, but a device behind it is
still recording.
     */
    NO_CHECK_IN_DEVICES_RECORDING("NO_CHECK_IN_DEVICES_RECORDING"),
    /**
     * The device has not checked in within the staleness window. It has an address, but no transcoder is
assigned to it.
     */
    DEVICE_NO_TRANSCODER("DEVICE_NO_TRANSCODER"),
    /**
     * The device has not checked in within the staleness window, and its transcoder's last attempt to connect to
it failed.
     */
    DEVICE_UNREACHABLE("DEVICE_UNREACHABLE"),
    /**
     * The device has not checked in within the staleness window. It accepted its transcoder's last connection, but
no video is arriving.
     */
    DEVICE_NO_VIDEO("DEVICE_NO_VIDEO"),
    /**
     * The site has a down component, but not every enabled device is down.
     */
    SITE_COMPONENTS_DOWN("SITE_COMPONENTS_DOWN"),
    /**
     * Every enabled device at the site is down.
     */
    SITE_ALL_DEVICES_DOWN("SITE_ALL_DEVICES_DOWN"),
    /**
     * The site has reported before, and every device at it is turned off.
     */
    SITE_ALL_DEVICES_OFF("SITE_ALL_DEVICES_OFF"),
    /**
     * No enabled device at the site has reported yet.
     */
    SITE_NOTHING_REPORTED("SITE_NOTHING_REPORTED"),
    /**
     * The site has no devices, or has no enabled devices and has never reported.
     */
    SITE_NO_ENABLED_DEVICES("SITE_NO_ENABLED_DEVICES");

    private final String graphqlName;

    private HealthReasonCode(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
