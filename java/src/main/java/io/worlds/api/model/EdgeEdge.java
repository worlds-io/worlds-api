package io.worlds.api.model;

import java.util.Objects;

/**
 * The pairing of an `Edge` with its query cursor.
See [about queries](/guides/types/#queries) for details on how "connection" and "edge" types are used with pagination.
 */
public class EdgeEdge implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private Edge node;
    @jakarta.validation.constraints.NotNull
    private String cursor;

    public EdgeEdge() {
    }

    public EdgeEdge(Edge node, String cursor) {
        this.node = node;
        this.cursor = cursor;
    }

    /**
     * Information about a particular Edge.
     */
    public Edge getNode() {
        return node;
    }
    /**
     * Information about a particular Edge.
     */
    public void setNode(Edge node) {
        this.node = node;
    }

    /**
     * The cursor to use with the `edges` query `after` argument.
     */
    public String getCursor() {
        return cursor;
    }
    /**
     * The cursor to use with the `edges` query `after` argument.
     */
    public void setCursor(String cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final EdgeEdge that = (EdgeEdge) obj;
        return Objects.equals(node, that.node)
            && Objects.equals(cursor, that.cursor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(node, cursor);
    }


    public static EdgeEdge.Builder builder() {
        return new EdgeEdge.Builder();
    }

    public static class Builder {

        private Edge node;
        private String cursor;

        public Builder() {
        }

        /**
         * Information about a particular Edge.
         */
        public Builder setNode(Edge node) {
            this.node = node;
            return this;
        }

        /**
         * The cursor to use with the `edges` query `after` argument.
         */
        public Builder setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }


        public EdgeEdge build() {
            return new EdgeEdge(node, cursor);
        }

    }
}
