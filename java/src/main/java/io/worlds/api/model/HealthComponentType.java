package io.worlds.api.model;

/**
 * The kinds of component that have health.
 */
public enum HealthComponentType {

    /**
     * A `Site`.
     */
    SITE("SITE"),
    /**
     * An edge: a Worlds installation at a site.
     */
    EDGE("EDGE"),
    /**
     * A transcoder: on an edge or in the cloud, it ingests devices' video.
     */
    TRANSCODER("TRANSCODER"),
    /**
     * A `Device`: a camera.
     */
    DEVICE("DEVICE"),
    /**
     * A detector: a model running on one or more devices.
     */
    DETECTOR("DETECTOR");

    private final String graphqlName;

    private HealthComponentType(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
