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
     * The site has a down edge or transcoder, or more of its enabled devices down than the threshold allows.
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
     * Nothing at the site has reported yet.
     */
    SITE_NOTHING_REPORTED("SITE_NOTHING_REPORTED"),
    /**
     * The site has no enabled devices and has never reported.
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
