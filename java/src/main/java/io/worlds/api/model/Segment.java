package io.worlds.api.model;

import java.util.Objects;

public class Segment implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private GeoJSONMultiPolygon polygon;
    @jakarta.validation.constraints.NotNull
    private GeoJSONPolygon box;
    private Double confidence;
    private java.util.List<Double> embedding;

    public Segment() {
    }

    public Segment(GeoJSONMultiPolygon polygon, GeoJSONPolygon box, Double confidence, java.util.List<Double> embedding) {
        this.polygon = polygon;
        this.box = box;
        this.confidence = confidence;
        this.embedding = embedding;
    }

    /**
     * The region of the image that defines the segment
     */
    public GeoJSONMultiPolygon getPolygon() {
        return polygon;
    }
    /**
     * The region of the image that defines the segment
     */
    public void setPolygon(GeoJSONMultiPolygon polygon) {
        this.polygon = polygon;
    }

    /**
     * A bounding box that covers the entire area of the segment
     */
    public GeoJSONPolygon getBox() {
        return box;
    }
    /**
     * A bounding box that covers the entire area of the segment
     */
    public void setBox(GeoJSONPolygon box) {
        this.box = box;
    }

    /**
     * The model's confidence in the segment, from 0 to 1. Segments selected by `points` or `regions` are returned however low
their confidence is.
     */
    public Double getConfidence() {
        return confidence;
    }
    /**
     * The model's confidence in the segment, from 0 to 1. Segments selected by `points` or `regions` are returned however low
their confidence is.
     */
    public void setConfidence(Double confidence) {
        this.confidence = confidence;
    }

    /**
     * The embedding vector of the segment. Only present if `generateEmbeddings` was true in the original query.
     */
    public java.util.List<Double> getEmbedding() {
        return embedding;
    }
    /**
     * The embedding vector of the segment. Only present if `generateEmbeddings` was true in the original query.
     */
    public void setEmbedding(java.util.List<Double> embedding) {
        this.embedding = embedding;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Segment that = (Segment) obj;
        return Objects.equals(polygon, that.polygon)
            && Objects.equals(box, that.box)
            && Objects.equals(confidence, that.confidence)
            && Objects.equals(embedding, that.embedding);
    }

    @Override
    public int hashCode() {
        return Objects.hash(polygon, box, confidence, embedding);
    }


    public static Segment.Builder builder() {
        return new Segment.Builder();
    }

    public static class Builder {

        private GeoJSONMultiPolygon polygon;
        private GeoJSONPolygon box;
        private Double confidence;
        private java.util.List<Double> embedding;

        public Builder() {
        }

        /**
         * The region of the image that defines the segment
         */
        public Builder setPolygon(GeoJSONMultiPolygon polygon) {
            this.polygon = polygon;
            return this;
        }

        /**
         * A bounding box that covers the entire area of the segment
         */
        public Builder setBox(GeoJSONPolygon box) {
            this.box = box;
            return this;
        }

        /**
         * The model's confidence in the segment, from 0 to 1. Segments selected by `points` or `regions` are returned however low
their confidence is.
         */
        public Builder setConfidence(Double confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * The embedding vector of the segment. Only present if `generateEmbeddings` was true in the original query.
         */
        public Builder setEmbedding(java.util.List<Double> embedding) {
            this.embedding = embedding;
            return this;
        }


        public Segment build() {
            return new Segment(polygon, box, confidence, embedding);
        }

    }
}
