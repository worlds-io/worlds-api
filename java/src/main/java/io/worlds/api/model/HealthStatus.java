package io.worlds.api.model;

/**
 * The status of a site or one of its components.
 */
public enum HealthStatus {

    /**
     * Online and checking in.
     */
    HEALTHY("HEALTHY"),
    /**
     * Some of its components are down. A site is `DEGRADED` when any of its devices, or any edge or
transcoder serving it, is down, and not every enabled device is. `SiteHealthSummary.problems`
lists which.
     */
    DEGRADED("DEGRADED"),
    /**
     * Not working: it has stopped checking in, or everything at the site has.
     */
    DOWN("DOWN"),
    /**
     * Has not reported yet, such as a newly added component.
     */
    PENDING("PENDING"),
    /**
     * Turned off on purpose, by a person or an automation. Never a problem, and left out of a site's status.
     */
    DISABLED("DISABLED");

    private final String graphqlName;

    private HealthStatus(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
