package io.worlds.api.model;

import java.util.Objects;

/**
 * What is wrong at a site, how much of the site it affects, and counts of its components by status.
 */
public class SiteHealthSummary implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private java.util.List<SiteHealthProblem> problems;
    @jakarta.validation.constraints.NotNull
    private HealthStatusCounts devices;
    @jakarta.validation.constraints.NotNull
    private HealthStatusCounts detectors;
    @jakarta.validation.constraints.NotNull
    private HealthStatusCounts edges;
    @jakarta.validation.constraints.NotNull
    private HealthStatusCounts transcoders;

    public SiteHealthSummary() {
    }

    public SiteHealthSummary(java.util.List<SiteHealthProblem> problems, HealthStatusCounts devices, HealthStatusCounts detectors, HealthStatusCounts edges, HealthStatusCounts transcoders) {
        this.problems = problems;
        this.devices = devices;
        this.detectors = detectors;
        this.edges = edges;
        this.transcoders = transcoders;
    }

    /**
     * The site's problems as root causes, each counted once, worst first: down before degraded, then by
devices affected. The first is the site's top problem. Empty when the site is healthy.
     */
    public java.util.List<SiteHealthProblem> getProblems() {
        return problems;
    }
    /**
     * The site's problems as root causes, each counted once, worst first: down before degraded, then by
devices affected. The first is the site's top problem. Empty when the site is healthy.
     */
    public void setProblems(java.util.List<SiteHealthProblem> problems) {
        this.problems = problems;
    }

    /**
     * Counts of the site's devices by status.
     */
    public HealthStatusCounts getDevices() {
        return devices;
    }
    /**
     * Counts of the site's devices by status.
     */
    public void setDevices(HealthStatusCounts devices) {
        this.devices = devices;
    }

    /**
     * Counts of the site's detectors by status, counting a detector once however many devices it runs on.
     */
    public HealthStatusCounts getDetectors() {
        return detectors;
    }
    /**
     * Counts of the site's detectors by status, counting a detector once however many devices it runs on.
     */
    public void setDetectors(HealthStatusCounts detectors) {
        this.detectors = detectors;
    }

    /**
     * Counts of the edges serving the site by status.
     */
    public HealthStatusCounts getEdges() {
        return edges;
    }
    /**
     * Counts of the edges serving the site by status.
     */
    public void setEdges(HealthStatusCounts edges) {
        this.edges = edges;
    }

    /**
     * Counts of the transcoders serving the site's devices by status.
     */
    public HealthStatusCounts getTranscoders() {
        return transcoders;
    }
    /**
     * Counts of the transcoders serving the site's devices by status.
     */
    public void setTranscoders(HealthStatusCounts transcoders) {
        this.transcoders = transcoders;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SiteHealthSummary that = (SiteHealthSummary) obj;
        return Objects.equals(problems, that.problems)
            && Objects.equals(devices, that.devices)
            && Objects.equals(detectors, that.detectors)
            && Objects.equals(edges, that.edges)
            && Objects.equals(transcoders, that.transcoders);
    }

    @Override
    public int hashCode() {
        return Objects.hash(problems, devices, detectors, edges, transcoders);
    }


    public static SiteHealthSummary.Builder builder() {
        return new SiteHealthSummary.Builder();
    }

    public static class Builder {

        private java.util.List<SiteHealthProblem> problems;
        private HealthStatusCounts devices;
        private HealthStatusCounts detectors;
        private HealthStatusCounts edges;
        private HealthStatusCounts transcoders;

        public Builder() {
        }

        /**
         * The site's problems as root causes, each counted once, worst first: down before degraded, then by
devices affected. The first is the site's top problem. Empty when the site is healthy.
         */
        public Builder setProblems(java.util.List<SiteHealthProblem> problems) {
            this.problems = problems;
            return this;
        }

        /**
         * Counts of the site's devices by status.
         */
        public Builder setDevices(HealthStatusCounts devices) {
            this.devices = devices;
            return this;
        }

        /**
         * Counts of the site's detectors by status, counting a detector once however many devices it runs on.
         */
        public Builder setDetectors(HealthStatusCounts detectors) {
            this.detectors = detectors;
            return this;
        }

        /**
         * Counts of the edges serving the site by status.
         */
        public Builder setEdges(HealthStatusCounts edges) {
            this.edges = edges;
            return this;
        }

        /**
         * Counts of the transcoders serving the site's devices by status.
         */
        public Builder setTranscoders(HealthStatusCounts transcoders) {
            this.transcoders = transcoders;
            return this;
        }


        public SiteHealthSummary build() {
            return new SiteHealthSummary(problems, devices, detectors, edges, transcoders);
        }

    }
}
