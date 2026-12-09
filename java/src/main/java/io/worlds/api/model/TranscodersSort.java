package io.worlds.api.model;

import java.util.Objects;

/**
 * TranscodersSort allows for sorting a `transcoders` query by field and direction.
 */
public class TranscodersSort implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private TranscodersSortField field;
    @jakarta.validation.constraints.NotNull
    private SortDirection direction;

    public TranscodersSort() {
    }

    public TranscodersSort(TranscodersSortField field, SortDirection direction) {
        this.field = field;
        this.direction = direction;
    }

    public TranscodersSortField getField() {
        return field;
    }
    public void setField(TranscodersSortField field) {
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
        final TranscodersSort that = (TranscodersSort) obj;
        return Objects.equals(field, that.field)
            && Objects.equals(direction, that.direction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, direction);
    }


    public static TranscodersSort.Builder builder() {
        return new TranscodersSort.Builder();
    }

    public static class Builder {

        private TranscodersSortField field;
        private SortDirection direction;

        public Builder() {
        }

        public Builder setField(TranscodersSortField field) {
            this.field = field;
            return this;
        }

        public Builder setDirection(SortDirection direction) {
            this.direction = direction;
            return this;
        }


        public TranscodersSort build() {
            return new TranscodersSort(field, direction);
        }

    }
}
