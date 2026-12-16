package io.worlds.api.model;

import java.util.Objects;

/**
 * One object detected in a scene. It is stored as a `Detection` with the same `id`, on a `Track`
with the ID `trackId` that holds only this detection. Both become available to other queries
shortly after the response.
 */
public class SceneDetection implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String trackId;
    @jakarta.validation.constraints.NotNull
    private String tag;
    private double confidence;
    private GeoJSONPolygon polygon;
    private GeoJSONPoint position;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Zone> zones;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Geofence> geofences;
    private java.lang.Object metadata;

    public SceneDetection() {
    }

    public SceneDetection(String id, String trackId, String tag, double confidence, GeoJSONPolygon polygon, GeoJSONPoint position, java.util.List<Zone> zones, java.util.List<Geofence> geofences, java.lang.Object metadata) {
        this.id = id;
        this.trackId = trackId;
        this.tag = tag;
        this.confidence = confidence;
        this.polygon = polygon;
        this.position = position;
        this.zones = zones;
        this.geofences = geofences;
        this.metadata = metadata;
    }

    /**
     * The unique identifier for the detection.
     */
    public String getId() {
        return id;
    }
    /**
     * The unique identifier for the detection.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The unique identifier of the track that is associated with the detection.
     */
    public String getTrackId() {
        return trackId;
    }
    /**
     * The unique identifier of the track that is associated with the detection.
     */
    public void setTrackId(String trackId) {
        this.trackId = trackId;
    }

    /**
     * The class label of the detected object, i.e person, car, truck, etc.
     */
    public String getTag() {
        return tag;
    }
    /**
     * The class label of the detected object, i.e person, car, truck, etc.
     */
    public void setTag(String tag) {
        this.tag = tag;
    }

    /**
     * The confidence score for the detection's existence.
     */
    public double getConfidence() {
        return confidence;
    }
    /**
     * The confidence score for the detection's existence.
     */
    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    /**
     * A GeoJSON polygon that represents the spatial bounds of the detection.
     */
    public GeoJSONPolygon getPolygon() {
        return polygon;
    }
    /**
     * A GeoJSON polygon that represents the spatial bounds of the detection.
     */
    public void setPolygon(GeoJSONPolygon polygon) {
        this.polygon = polygon;
    }

    /**
     * A GeoJSON point that represents the location of the detection in the world. This value may be `null` if the camera that captured the detection hasn't been calibrated. It may also be `null` if the location cannot be calculated (i.e the detected object is in the sky).
     */
    public GeoJSONPoint getPosition() {
        return position;
    }
    /**
     * A GeoJSON point that represents the location of the detection in the world. This value may be `null` if the camera that captured the detection hasn't been calibrated. It may also be `null` if the location cannot be calculated (i.e the detected object is in the sky).
     */
    public void setPosition(GeoJSONPoint position) {
        this.position = position;
    }

    /**
     * A list of Zones with which the detection intersects.
     */
    public java.util.List<Zone> getZones() {
        return zones;
    }
    /**
     * A list of Zones with which the detection intersects.
     */
    public void setZones(java.util.List<Zone> zones) {
        this.zones = zones;
    }

    /**
     * A list of Geofences with which the detection intersects.
     */
    public java.util.List<Geofence> getGeofences() {
        return geofences;
    }
    /**
     * A list of Geofences with which the detection intersects.
     */
    public void setGeofences(java.util.List<Geofence> geofences) {
        this.geofences = geofences;
    }

    /**
     * Arbitrary metadata associated with the detection.
     */
    public java.lang.Object getMetadata() {
        return metadata;
    }
    /**
     * Arbitrary metadata associated with the detection.
     */
    public void setMetadata(java.lang.Object metadata) {
        this.metadata = metadata;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SceneDetection that = (SceneDetection) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(trackId, that.trackId)
            && Objects.equals(tag, that.tag)
            && Objects.equals(confidence, that.confidence)
            && Objects.equals(polygon, that.polygon)
            && Objects.equals(position, that.position)
            && Objects.equals(zones, that.zones)
            && Objects.equals(geofences, that.geofences)
            && Objects.equals(metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, trackId, tag, confidence, polygon, position, zones, geofences, metadata);
    }


    public static SceneDetection.Builder builder() {
        return new SceneDetection.Builder();
    }

    public static class Builder {

        private String id;
        private String trackId;
        private String tag;
        private double confidence;
        private GeoJSONPolygon polygon;
        private GeoJSONPoint position;
        private java.util.List<Zone> zones;
        private java.util.List<Geofence> geofences;
        private java.lang.Object metadata;

        public Builder() {
        }

        /**
         * The unique identifier for the detection.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The unique identifier of the track that is associated with the detection.
         */
        public Builder setTrackId(String trackId) {
            this.trackId = trackId;
            return this;
        }

        /**
         * The class label of the detected object, i.e person, car, truck, etc.
         */
        public Builder setTag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * The confidence score for the detection's existence.
         */
        public Builder setConfidence(double confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * A GeoJSON polygon that represents the spatial bounds of the detection.
         */
        public Builder setPolygon(GeoJSONPolygon polygon) {
            this.polygon = polygon;
            return this;
        }

        /**
         * A GeoJSON point that represents the location of the detection in the world. This value may be `null` if the camera that captured the detection hasn't been calibrated. It may also be `null` if the location cannot be calculated (i.e the detected object is in the sky).
         */
        public Builder setPosition(GeoJSONPoint position) {
            this.position = position;
            return this;
        }

        /**
         * A list of Zones with which the detection intersects.
         */
        public Builder setZones(java.util.List<Zone> zones) {
            this.zones = zones;
            return this;
        }

        /**
         * A list of Geofences with which the detection intersects.
         */
        public Builder setGeofences(java.util.List<Geofence> geofences) {
            this.geofences = geofences;
            return this;
        }

        /**
         * Arbitrary metadata associated with the detection.
         */
        public Builder setMetadata(java.lang.Object metadata) {
            this.metadata = metadata;
            return this;
        }


        public SceneDetection build() {
            return new SceneDetection(id, trackId, tag, confidence, polygon, position, zones, geofences, metadata);
        }

    }
}
