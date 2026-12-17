package io.worlds.api.model;

import java.util.Objects;

/**
 * An example region that shows the model what to look for
 */
public class SegmentationExemplarRegionInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private GeoJSONMultiPolygonInput region;
    private org.springframework.graphql.data.ArgumentValue<Boolean> negative = org.springframework.graphql.data.ArgumentValue.omitted();

    public SegmentationExemplarRegionInput() {
    }

    public SegmentationExemplarRegionInput(GeoJSONMultiPolygonInput region, org.springframework.graphql.data.ArgumentValue<Boolean> negative) {
        this.region = region;
        this.negative = negative;
    }

    public GeoJSONMultiPolygonInput getRegion() {
        return region;
    }
    public void setRegion(GeoJSONMultiPolygonInput region) {
        this.region = region;
    }

    public org.springframework.graphql.data.ArgumentValue<Boolean> getNegative() {
        return negative;
    }
    public void setNegative(org.springframework.graphql.data.ArgumentValue<Boolean> negative) {
        this.negative = negative;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SegmentationExemplarRegionInput that = (SegmentationExemplarRegionInput) obj;
        return Objects.equals(region, that.region)
            && Objects.equals(negative, that.negative);
    }

    @Override
    public int hashCode() {
        return Objects.hash(region, negative);
    }


    public static SegmentationExemplarRegionInput.Builder builder() {
        return new SegmentationExemplarRegionInput.Builder();
    }

    public static class Builder {

        private GeoJSONMultiPolygonInput region;
        private org.springframework.graphql.data.ArgumentValue<Boolean> negative = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setRegion(GeoJSONMultiPolygonInput region) {
            this.region = region;
            return this;
        }

        public Builder setNegative(org.springframework.graphql.data.ArgumentValue<Boolean> negative) {
            this.negative = negative;
            return this;
        }


        public SegmentationExemplarRegionInput build() {
            return new SegmentationExemplarRegionInput(region, negative);
        }

    }
}
