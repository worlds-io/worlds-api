package io.worlds.api.model;

import java.util.Objects;

/**
 * EdgesSort allows for sorting an `edges` query by field and direction.
 */
public class EdgesSort implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private EdgesSortField field;
    @jakarta.validation.constraints.NotNull
    private SortDirection direction;

    public EdgesSort() {
    }

    public EdgesSort(EdgesSortField field, SortDirection direction) {
        this.field = field;
        this.direction = direction;
    }

    public EdgesSortField getField() {
        return field;
    }
    public void setField(EdgesSortField field) {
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
        final EdgesSort that = (EdgesSort) obj;
        return Objects.equals(field, that.field)
            && Objects.equals(direction, that.direction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, direction);
    }


    public static EdgesSort.Builder builder() {
        return new EdgesSort.Builder();
    }

    public static class Builder {

        private EdgesSortField field;
        private SortDirection direction;

        public Builder() {
        }

        public Builder setField(EdgesSortField field) {
            this.field = field;
            return this;
        }

        public Builder setDirection(SortDirection direction) {
            this.direction = direction;
            return this;
        }


        public EdgesSort build() {
            return new EdgesSort(field, direction);
        }

    }
}
