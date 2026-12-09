package io.worlds.api.model;

/**
 * Indicates the field used for sorting a `detectors` query.
 */
public enum DetectorsSortField {

    /**
     * Sort the resulting list by the detector's unique identifier.
     */
    ID("ID"),
    /**
     * Sort the resulting list by the detector's name.
     */
    NAME("NAME"),
    /**
     * Sort the resulting list by when the detector's current health status began.
Rejected with an error while site health is not enabled for the caller.
     */
    HEALTH_SINCE("HEALTH_SINCE");

    private final String graphqlName;

    private DetectorsSortField(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
