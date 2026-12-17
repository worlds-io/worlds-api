package io.worlds.api.model;

import java.util.Objects;

/**
 * An example point that shows the model what to look for
 */
public class SegmentationExemplarPointInput implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private GeoJSONPointInput point;
    private org.springframework.graphql.data.ArgumentValue<Boolean> negative = org.springframework.graphql.data.ArgumentValue.omitted();

    public SegmentationExemplarPointInput() {
    }

    public SegmentationExemplarPointInput(GeoJSONPointInput point, org.springframework.graphql.data.ArgumentValue<Boolean> negative) {
        this.point = point;
        this.negative = negative;
    }

    public GeoJSONPointInput getPoint() {
        return point;
    }
    public void setPoint(GeoJSONPointInput point) {
        this.point = point;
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
        final SegmentationExemplarPointInput that = (SegmentationExemplarPointInput) obj;
        return Objects.equals(point, that.point)
            && Objects.equals(negative, that.negative);
    }

    @Override
    public int hashCode() {
        return Objects.hash(point, negative);
    }


    public static SegmentationExemplarPointInput.Builder builder() {
        return new SegmentationExemplarPointInput.Builder();
    }

    public static class Builder {

        private GeoJSONPointInput point;
        private org.springframework.graphql.data.ArgumentValue<Boolean> negative = org.springframework.graphql.data.ArgumentValue.omitted();

        public Builder() {
        }

        public Builder setPoint(GeoJSONPointInput point) {
            this.point = point;
            return this;
        }

        public Builder setNegative(org.springframework.graphql.data.ArgumentValue<Boolean> negative) {
            this.negative = negative;
            return this;
        }


        public SegmentationExemplarPointInput build() {
            return new SegmentationExemplarPointInput(point, negative);
        }

    }
}
