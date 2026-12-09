package io.worlds.api.model;

/**
 * Indicates the field used for sorting a `transcoders` query.
 */
public enum TranscodersSortField {

    /**
     * Sort the resulting list by the transcoder's unique identifier.
     */
    ID("ID"),
    /**
     * Sort the resulting list by the transcoder's name.
     */
    NAME("NAME"),
    /**
     * Sort the resulting list by when the transcoder's current health status began.
Rejected with an error while site health is not enabled for the caller.
     */
    HEALTH_SINCE("HEALTH_SINCE");

    private final String graphqlName;

    private TranscodersSortField(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
