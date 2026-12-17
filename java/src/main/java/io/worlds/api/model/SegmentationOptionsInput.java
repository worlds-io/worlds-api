package io.worlds.api.model;

import java.util.Objects;

/**
 * What to segment. All coordinates are pixels in the source image.

`texts`, `exemplarRegions` and `exemplarPoints` find every matching object in the image. `points` and `regions` each
select a single object. They can be combined, and the results of all of them are returned together. `points` and `regions`
can have at most 128 items in total, not counting the track's detection for `segmentationForTrack`.

If none of these is specified, everything in the image is segmented (see `pointGridSize`), except for
`segmentationForTrack`, which always segments the track's detection.
 */
public class SegmentationOptionsInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private java.util.List<GeoJSONPointInput> points;
    private java.util.List<GeoJSONMultiPolygonInput> regions;
    private java.util.List<String> texts;
    private java.util.List<SegmentationExemplarRegionInput> exemplarRegions;
    private java.util.List<SegmentationExemplarPointInput> exemplarPoints;
    private org.springframework.graphql.data.ArgumentValue<Integer> pointGridSize = org.springframework.graphql.data.ArgumentValue.omitted();
    private org.springframework.graphql.data.ArgumentValue<Boolean> generateEmbeddings = org.springframework.graphql.data.ArgumentValue.omitted();

    public SegmentationOptionsInput() {
    }

    public SegmentationOptionsInput(java.util.List<GeoJSONPointInput> points, java.util.List<GeoJSONMultiPolygonInput> regions, java.util.List<String> texts, java.util.List<SegmentationExemplarRegionInput> exemplarRegions, java.util.List<SegmentationExemplarPointInput> exemplarPoints, org.springframework.graphql.data.ArgumentValue<Integer> pointGridSize, org.springframework.graphql.data.ArgumentValue<Boolean> generateEmbeddings) {
        this.points = points;
        this.regions = regions;
        this.texts = texts;
        this.exemplarRegions = exemplarRegions;
        this.exemplarPoints = exemplarPoints;
        this.pointGridSize = pointGridSize;
        this.generateEmbeddings = generateEmbeddings;
    }

    public java.util.List<GeoJSONPointInput> getPoints() {
        return points;
    }
    public void setPoints(java.util.List<GeoJSONPointInput> points) {
        this.points = points;
    }

    public java.util.List<GeoJSONMultiPolygonInput> getRegions() {
        return regions;
    }
    public void setRegions(java.util.List<GeoJSONMultiPolygonInput> regions) {
        this.regions = regions;
    }

    public java.util.List<String> getTexts() {
        return texts;
    }
    public void setTexts(java.util.List<String> texts) {
        this.texts = texts;
    }

    public java.util.List<SegmentationExemplarRegionInput> getExemplarRegions() {
        return exemplarRegions;
    }
    public void setExemplarRegions(java.util.List<SegmentationExemplarRegionInput> exemplarRegions) {
        this.exemplarRegions = exemplarRegions;
    }

    public java.util.List<SegmentationExemplarPointInput> getExemplarPoints() {
        return exemplarPoints;
    }
    public void setExemplarPoints(java.util.List<SegmentationExemplarPointInput> exemplarPoints) {
        this.exemplarPoints = exemplarPoints;
    }

    public org.springframework.graphql.data.ArgumentValue<Integer> getPointGridSize() {
        return pointGridSize;
    }
    public void setPointGridSize(org.springframework.graphql.data.ArgumentValue<Integer> pointGridSize) {
        this.pointGridSize = pointGridSize;
    }

    public org.springframework.graphql.data.ArgumentValue<Boolean> getGenerateEmbeddings() {
        return generateEmbeddings;
    }
    public void setGenerateEmbeddings(org.springframework.graphql.data.ArgumentValue<Boolean> generateEmbeddings) {
        this.generateEmbeddings = generateEmbeddings;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SegmentationOptionsInput that = (SegmentationOptionsInput) obj;
        return Objects.equals(points, that.points)
            && Objects.equals(regions, that.regions)
            && Objects.equals(texts, that.texts)
            && Objects.equals(exemplarRegions, that.exemplarRegions)
            && Objects.equals(exemplarPoints, that.exemplarPoints)
            && Objects.equals(pointGridSize, that.pointGridSize)
            && Objects.equals(generateEmbeddings, that.generateEmbeddings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(points, regions, texts, exemplarRegions, exemplarPoints, pointGridSize, generateEmbeddings);
    }


    public static SegmentationOptionsInput.Builder builder() {
        return new SegmentationOptionsInput.Builder();
    }

    public static class Builder {

        private java.util.List<GeoJSONPointInput> points;
        private java.util.List<GeoJSONMultiPolygonInput> regions;
        private java.util.List<String> texts;
        private java.util.List<SegmentationExemplarRegionInput> exemplarRegions;
        private java.util.List<SegmentationExemplarPointInput> exemplarPoints;
        private org.springframework.graphql.data.ArgumentValue<Integer> pointGridSize = org.springframework.graphql.data.ArgumentValue.omitted();
        private org.springframework.graphql.data.ArgumentValue<Boolean> generateEmbeddings = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setPoints(java.util.List<GeoJSONPointInput> points) {
            this.points = points;
            return this;
        }

        public Builder setRegions(java.util.List<GeoJSONMultiPolygonInput> regions) {
            this.regions = regions;
            return this;
        }

        public Builder setTexts(java.util.List<String> texts) {
            this.texts = texts;
            return this;
        }

        public Builder setExemplarRegions(java.util.List<SegmentationExemplarRegionInput> exemplarRegions) {
            this.exemplarRegions = exemplarRegions;
            return this;
        }

        public Builder setExemplarPoints(java.util.List<SegmentationExemplarPointInput> exemplarPoints) {
            this.exemplarPoints = exemplarPoints;
            return this;
        }

        public Builder setPointGridSize(org.springframework.graphql.data.ArgumentValue<Integer> pointGridSize) {
            this.pointGridSize = pointGridSize;
            return this;
        }

        public Builder setGenerateEmbeddings(org.springframework.graphql.data.ArgumentValue<Boolean> generateEmbeddings) {
            this.generateEmbeddings = generateEmbeddings;
            return this;
        }


        public SegmentationOptionsInput build() {
            return new SegmentationOptionsInput(points, regions, texts, exemplarRegions, exemplarPoints, pointGridSize, generateEmbeddings);
        }

    }
}
