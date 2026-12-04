package io.worlds.api.model;

import java.util.Objects;

/**
 * A site represents a business location, such as an office building, a facility or a campus. Sites can be used to logically and geospatially group various objects and events that share a physical space, such as Devices, Geofences.
 */
public class Site implements java.io.Serializable, UnifiedSearchNameResponseEntity {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String name;
    @jakarta.validation.constraints.NotNull
    private String timezone;
    private GeoJSONPoint position;
    private GeoJSONMultiPolygon polygon;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Device> devices;
    @jakarta.validation.constraints.NotNull
    private java.util.List<PointOfInterest> pointsOfInterest;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Geofence> geofences;
    @jakarta.validation.constraints.NotNull
    private java.util.List<SiteFacility> facilities;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Edge> edges;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Transcoder> transcoders;
    private Health health;
    private SiteHealthSummary healthSummary;

    public Site() {
    }

    public Site(String id, String name, String timezone, GeoJSONPoint position, GeoJSONMultiPolygon polygon, java.util.List<Device> devices, java.util.List<PointOfInterest> pointsOfInterest, java.util.List<Geofence> geofences, java.util.List<SiteFacility> facilities, java.util.List<Edge> edges, java.util.List<Transcoder> transcoders, Health health, SiteHealthSummary healthSummary) {
        this.id = id;
        this.name = name;
        this.timezone = timezone;
        this.position = position;
        this.polygon = polygon;
        this.devices = devices;
        this.pointsOfInterest = pointsOfInterest;
        this.geofences = geofences;
        this.facilities = facilities;
        this.edges = edges;
        this.transcoders = transcoders;
        this.health = health;
        this.healthSummary = healthSummary;
    }

    /**
     * The unique identifier of the site.
     */
    public String getId() {
        return id;
    }
    /**
     * The unique identifier of the site.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The name of the site.
     */
    public String getName() {
        return name;
    }
    /**
     * The name of the site.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * The IANA timezone identifier for this site (e.g. 'America/New_York', 'UTC').
     */
    public String getTimezone() {
        return timezone;
    }
    /**
     * The IANA timezone identifier for this site (e.g. 'America/New_York', 'UTC').
     */
    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    /**
     * The geographic location of the site
     */
    public GeoJSONPoint getPosition() {
        return position;
    }
    /**
     * The geographic location of the site
     */
    public void setPosition(GeoJSONPoint position) {
        this.position = position;
    }

    /**
     * The geographic shape of the site
     */
    public GeoJSONMultiPolygon getPolygon() {
        return polygon;
    }
    /**
     * The geographic shape of the site
     */
    public void setPolygon(GeoJSONMultiPolygon polygon) {
        this.polygon = polygon;
    }

    /**
     * The devices that are associated with the site
     */
    public java.util.List<Device> getDevices() {
        return devices;
    }
    /**
     * The devices that are associated with the site
     */
    public void setDevices(java.util.List<Device> devices) {
        this.devices = devices;
    }

    /**
     * The points of interest that are associated with this site
     */
    public java.util.List<PointOfInterest> getPointsOfInterest() {
        return pointsOfInterest;
    }
    /**
     * The points of interest that are associated with this site
     */
    public void setPointsOfInterest(java.util.List<PointOfInterest> pointsOfInterest) {
        this.pointsOfInterest = pointsOfInterest;
    }

    /**
     * The geofences that are associated with this site
     */
    public java.util.List<Geofence> getGeofences() {
        return geofences;
    }
    /**
     * The geofences that are associated with this site
     */
    public void setGeofences(java.util.List<Geofence> geofences) {
        this.geofences = geofences;
    }

    /**
     * The facilities that are associated with this site
     */
    public java.util.List<SiteFacility> getFacilities() {
        return facilities;
    }
    /**
     * The facilities that are associated with this site
     */
    public void setFacilities(java.util.List<SiteFacility> facilities) {
        this.facilities = facilities;
    }

    /**
     * The edges that serve this site. Empty for a site whose devices use cloud transcoders.
     */
    public java.util.List<Edge> getEdges() {
        return edges;
    }
    /**
     * The edges that serve this site. Empty for a site whose devices use cloud transcoders.
     */
    public void setEdges(java.util.List<Edge> edges) {
        this.edges = edges;
    }

    /**
     * The transcoders that serve this site's devices, on its edges or in the cloud.
     */
    public java.util.List<Transcoder> getTranscoders() {
        return transcoders;
    }
    /**
     * The transcoders that serve this site's devices, on its edges or in the cloud.
     */
    public void setTranscoders(java.util.List<Transcoder> transcoders) {
        this.transcoders = transcoders;
    }

    /**
     * The site's health, rolled up from its components. Null while site health is not enabled for the caller.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The site's health, rolled up from its components. Null while site health is not enabled for the caller.
     */
    public void setHealth(Health health) {
        this.health = health;
    }

    /**
     * What is wrong at the site and counts of its components by status. Null while site health is not
enabled for the caller.
     */
    public SiteHealthSummary getHealthSummary() {
        return healthSummary;
    }
    /**
     * What is wrong at the site and counts of its components by status. Null while site health is not
enabled for the caller.
     */
    public void setHealthSummary(SiteHealthSummary healthSummary) {
        this.healthSummary = healthSummary;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Site that = (Site) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(timezone, that.timezone)
            && Objects.equals(position, that.position)
            && Objects.equals(polygon, that.polygon)
            && Objects.equals(devices, that.devices)
            && Objects.equals(pointsOfInterest, that.pointsOfInterest)
            && Objects.equals(geofences, that.geofences)
            && Objects.equals(facilities, that.facilities)
            && Objects.equals(edges, that.edges)
            && Objects.equals(transcoders, that.transcoders)
            && Objects.equals(health, that.health)
            && Objects.equals(healthSummary, that.healthSummary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, timezone, position, polygon, devices, pointsOfInterest, geofences, facilities, edges, transcoders, health, healthSummary);
    }


    public static Site.Builder builder() {
        return new Site.Builder();
    }

    public static class Builder {

        private String id;
        private String name;
        private String timezone;
        private GeoJSONPoint position;
        private GeoJSONMultiPolygon polygon;
        private java.util.List<Device> devices;
        private java.util.List<PointOfInterest> pointsOfInterest;
        private java.util.List<Geofence> geofences;
        private java.util.List<SiteFacility> facilities;
        private java.util.List<Edge> edges;
        private java.util.List<Transcoder> transcoders;
        private Health health;
        private SiteHealthSummary healthSummary;

        public Builder() {
        }

        /**
         * The unique identifier of the site.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The name of the site.
         */
        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        /**
         * The IANA timezone identifier for this site (e.g. 'America/New_York', 'UTC').
         */
        public Builder setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }

        /**
         * The geographic location of the site
         */
        public Builder setPosition(GeoJSONPoint position) {
            this.position = position;
            return this;
        }

        /**
         * The geographic shape of the site
         */
        public Builder setPolygon(GeoJSONMultiPolygon polygon) {
            this.polygon = polygon;
            return this;
        }

        /**
         * The devices that are associated with the site
         */
        public Builder setDevices(java.util.List<Device> devices) {
            this.devices = devices;
            return this;
        }

        /**
         * The points of interest that are associated with this site
         */
        public Builder setPointsOfInterest(java.util.List<PointOfInterest> pointsOfInterest) {
            this.pointsOfInterest = pointsOfInterest;
            return this;
        }

        /**
         * The geofences that are associated with this site
         */
        public Builder setGeofences(java.util.List<Geofence> geofences) {
            this.geofences = geofences;
            return this;
        }

        /**
         * The facilities that are associated with this site
         */
        public Builder setFacilities(java.util.List<SiteFacility> facilities) {
            this.facilities = facilities;
            return this;
        }

        /**
         * The edges that serve this site. Empty for a site whose devices use cloud transcoders.
         */
        public Builder setEdges(java.util.List<Edge> edges) {
            this.edges = edges;
            return this;
        }

        /**
         * The transcoders that serve this site's devices, on its edges or in the cloud.
         */
        public Builder setTranscoders(java.util.List<Transcoder> transcoders) {
            this.transcoders = transcoders;
            return this;
        }

        /**
         * The site's health, rolled up from its components. Null while site health is not enabled for the caller.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }

        /**
         * What is wrong at the site and counts of its components by status. Null while site health is not
enabled for the caller.
         */
        public Builder setHealthSummary(SiteHealthSummary healthSummary) {
            this.healthSummary = healthSummary;
            return this;
        }


        public Site build() {
            return new Site(id, name, timezone, position, polygon, devices, pointsOfInterest, geofences, facilities, edges, transcoders, health, healthSummary);
        }

    }
}
