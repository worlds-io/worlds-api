package io.worlds.api.model;

/**
 * Indicates the field used for sorting an `sites` query.
 */
public enum SitesSortField {

    /**
     * Sort the resulting list by the `sites`'s unique identifier.
     */
    ID("ID"),
    /**
     * Sort the resulting list by the `sites`'s name.
     */
    NAME("NAME"),
    /**
     * Sort the resulting list by when the site was created.
     */
    CREATED_AT("CREATED_AT"),
    /**
     * Sort the resulting list by when the site's current health status began. Site health is in
development; this value may change.
     */
    HEALTH_SINCE("HEALTH_SINCE");

    private final String graphqlName;

    private SitesSortField(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
