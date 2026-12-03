package io.worlds.api.model;

import java.util.Objects;

/**
 * A transcoder ingests the video of its devices. It runs either on an edge at a site or in the cloud, where
one transcoder may serve devices at several sites.
 */
public class Transcoder implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String name;
    private Edge edge;
    @jakarta.validation.constraints.NotNull
    private java.util.List<Device> devices;
    private Health health;

    public Transcoder() {
    }

    public Transcoder(String id, String name, Edge edge, java.util.List<Device> devices, Health health) {
        this.id = id;
        this.name = name;
        this.edge = edge;
        this.devices = devices;
        this.health = health;
    }

    /**
     * The unique identifier of the transcoder.
     */
    public String getId() {
        return id;
    }
    /**
     * The unique identifier of the transcoder.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The name of the transcoder.
     */
    public String getName() {
        return name;
    }
    /**
     * The name of the transcoder.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * The edge this transcoder runs on. Null for a cloud transcoder.
     */
    public Edge getEdge() {
        return edge;
    }
    /**
     * The edge this transcoder runs on. Null for a cloud transcoder.
     */
    public void setEdge(Edge edge) {
        this.edge = edge;
    }

    /**
     * The devices assigned to this transcoder, limited to the devices the caller can read.
     */
    public java.util.List<Device> getDevices() {
        return devices;
    }
    /**
     * The devices assigned to this transcoder, limited to the devices the caller can read.
     */
    public void setDevices(java.util.List<Device> devices) {
        this.devices = devices;
    }

    /**
     * The transcoder's health. Null while site health is not enabled for the caller.
     */
    public Health getHealth() {
        return health;
    }
    /**
     * The transcoder's health. Null while site health is not enabled for the caller.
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
        final Transcoder that = (Transcoder) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(name, that.name)
            && Objects.equals(edge, that.edge)
            && Objects.equals(devices, that.devices)
            && Objects.equals(health, that.health);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, edge, devices, health);
    }


    public static Transcoder.Builder builder() {
        return new Transcoder.Builder();
    }

    public static class Builder {

        private String id;
        private String name;
        private Edge edge;
        private java.util.List<Device> devices;
        private Health health;

        public Builder() {
        }

        /**
         * The unique identifier of the transcoder.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The name of the transcoder.
         */
        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        /**
         * The edge this transcoder runs on. Null for a cloud transcoder.
         */
        public Builder setEdge(Edge edge) {
            this.edge = edge;
            return this;
        }

        /**
         * The devices assigned to this transcoder, limited to the devices the caller can read.
         */
        public Builder setDevices(java.util.List<Device> devices) {
            this.devices = devices;
            return this;
        }

        /**
         * The transcoder's health. Null while site health is not enabled for the caller.
         */
        public Builder setHealth(Health health) {
            this.health = health;
            return this;
        }


        public Transcoder build() {
            return new Transcoder(id, name, edge, devices, health);
        }

    }
}
