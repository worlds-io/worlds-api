package io.worlds.api.model;

/**
 * Indicates the field used for sorting an `edges` query.
 */
public enum EdgesSortField {

    /**
     * Sort the resulting list by the edge's unique identifier.
     */
    ID("ID"),
    /**
     * Sort the resulting list by the edge's name.
     */
    NAME("NAME"),
    /**
     * Sort the resulting list by when the edge's current health status began.
Rejected with an error while site health is not enabled for the caller.
     */
    HEALTH_SINCE("HEALTH_SINCE");

    private final String graphqlName;

    private EdgesSortField(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
