package io.worlds.api.model;

import java.util.Objects;

/**
 * DetectorsSort allows for sorting a `detectors` query by field and direction.
 */
public class DetectorsSort implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private DetectorsSortField field;
    @jakarta.validation.constraints.NotNull
    private SortDirection direction;

    public DetectorsSort() {
    }

    public DetectorsSort(DetectorsSortField field, SortDirection direction) {
        this.field = field;
        this.direction = direction;
    }

    public DetectorsSortField getField() {
        return field;
    }
    public void setField(DetectorsSortField field) {
        this.field = field;
    }

    public SortDirection getDirection() {
        return direction;
    }
    public void setDirection(SortDirection direction) {
        this.direction = direction;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DetectorsSort that = (DetectorsSort) obj;
        return Objects.equals(field, that.field)
            && Objects.equals(direction, that.direction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, direction);
    }


    public static DetectorsSort.Builder builder() {
        return new DetectorsSort.Builder();
    }

    public static class Builder {

        private DetectorsSortField field;
        private SortDirection direction;

        public Builder() {
        }

        public Builder setField(DetectorsSortField field) {
            this.field = field;
            return this;
        }

        public Builder setDirection(SortDirection direction) {
            this.direction = direction;
            return this;
        }


        public DetectorsSort build() {
            return new DetectorsSort(field, direction);
        }

    }
}
