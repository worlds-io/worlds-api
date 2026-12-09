package io.worlds.api.model;

import java.util.Objects;

/**
 * An edge is a Worlds installation at one or more sites, including installations that only transcode. Its
transcoders ingest the video of the devices at the sites it serves.
 */
public class Edge implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String name;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Site> sites;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Transcoder> transcoders;
    private Health health;

    public Edge() {
    }

    public Edge(String id, String name, java.util.List<Site> sites, java.util.List<Transcoder> transcoders, Health health) {
        this.id = id;
        this.name = name;
        this.sites = sites;
        this.transcoders = transcoders;
        this.health = health;
    }

    /**
     * The unique identifier of the edge.
     */
    public String getId() {
        return id;
    }
    /**
     * The unique identifier of the edge.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The name of the edge.
     */
    public String getName() {
        return name;
    }
    /**
     * The name of the edge.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * The sites this edge serves, limited to the sites the caller can read.
     */
    public java.util.List<Site> getSites() {
        return sites;
    }
    /**
     * The sites this edge serves, limited to the sites the caller can read.
     */
    public void setSites(java.util.List<Site> sites) {
        this.sites = sites;
    }

    /**
     * The transcoders running on this edge, limited to the transcoders serving at least one device the
caller can read.
     */
    public java.util.List<Transcoder> getTranscoders() {
        return transcoders;
    }
    /**
     * The transcoders running on this edge, limited to the transcoders serving at least one device the
caller can read.
     */
    public void setTranscoders(java.util.List<Transcoder> transcoders) {
        this.transcoders = transcoders;
    }

    /**
     * The edge's health. Null while site health is not enabled for the caller.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The edge's health. Null while site health is not enabled for the caller.
     */
    public void setHealth(Health health) {
        this.health = health;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Edge that = (Edge) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(sites, that.sites)
            && Objects.equals(transcoders, that.transcoders)
            && Objects.equals(health, that.health);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, sites, transcoders, health);
    }


    public static Edge.Builder builder() {
        return new Edge.Builder();
    }

    public static class Builder {

        private String id;
        private String name;
        private java.util.List<Site> sites;
        private java.util.List<Transcoder> transcoders;
        private Health health;

        public Builder() {
        }

        /**
         * The unique identifier of the edge.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The name of the edge.
         */
        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        /**
         * The sites this edge serves, limited to the sites the caller can read.
         */
        public Builder setSites(java.util.List<Site> sites) {
            this.sites = sites;
            return this;
        }

        /**
         * The transcoders running on this edge, limited to the transcoders serving at least one device the
caller can read.
         */
        public Builder setTranscoders(java.util.List<Transcoder> transcoders) {
            this.transcoders = transcoders;
            return this;
        }

        /**
         * The edge's health. Null while site health is not enabled for the caller.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }


        public Edge build() {
            return new Edge(id, name, sites, transcoders, health);
        }

    }
}
