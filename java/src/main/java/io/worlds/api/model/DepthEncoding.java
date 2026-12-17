package io.worlds.api.model;

/**
 * How to read the pixel values of a depth map
 */
public enum DepthEncoding {

    /**
     * Each pixel is a distance in centimeters, so the value divided by 100 is in meters. 0 means that the depth could not be
measured, for example for sky, mirrors or glass. 65535 means a distance of at least 655.35 meters.
     */
    METRIC_CENTIMETERS("METRIC_CENTIMETERS"),
    /**
     * Each pixel is a relative depth from 0 to 65535, where brighter is closer. The values are not distances, and can only be
compared within the same image.
     */
    NORMALIZED_RELATIVE("NORMALIZED_RELATIVE");

    private final String graphqlName;

    private DepthEncoding(String graphqlName) {
        this.graphqlName = graphqlName;
    }

    @Override
    public String toString() {
        return this.graphqlName;
    }

}
