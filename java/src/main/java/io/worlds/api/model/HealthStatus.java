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
     * Only used for sites: some of the site's components are down. See `SiteHealthSummary.problems` for which.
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
