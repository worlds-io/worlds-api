package io.worlds.api.model;

import java.util.Objects;

/**
 * A transcoder edge is the pairing of a Transcoder with its query cursor.
See [about queries](/guides/types/#queries) for details on how "connection" and "edge" types are used with pagination.
 */
public class TranscoderEdge implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private Transcoder node;
    @jakarta.validation.constraints.NotNull
    private String cursor;

    public TranscoderEdge() {
    }

    public TranscoderEdge(Transcoder node, String cursor) {
        this.node = node;
        this.cursor = cursor;
    }

    /**
     * Information about a particular Transcoder.
     */
    public Transcoder getNode() {
        return node;
    }
    /**
     * Information about a particular Transcoder.
     */
    public void setNode(Transcoder node) {
        this.node = node;
    }

    /**
     * The cursor to use with the `transcoders` query `after` argument.
     */
    public String getCursor() {
        return cursor;
    }
    /**
     * The cursor to use with the `transcoders` query `after` argument.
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
        final TranscoderEdge that = (TranscoderEdge) obj;
        return Objects.equals(node, that.node)
            && Objects.equals(cursor, that.cursor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(node, cursor);
    }


    public static TranscoderEdge.Builder builder() {
        return new TranscoderEdge.Builder();
    }

    public static class Builder {

        private Transcoder node;
        private String cursor;

        public Builder() {
        }

        /**
         * Information about a particular Transcoder.
         */
        public Builder setNode(Transcoder node) {
            this.node = node;
            return this;
        }

        /**
         * The cursor to use with the `transcoders` query `after` argument.
         */
        public Builder setCursor(String cursor) {
            this.cursor = cursor;
            return this;
        }


        public TranscoderEdge build() {
            return new TranscoderEdge(node, cursor);
        }

    }
}
