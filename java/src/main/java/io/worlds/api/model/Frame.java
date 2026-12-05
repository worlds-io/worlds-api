package io.worlds.api.model;

import java.util.Objects;

/**
 * A frame in a data source's video
 */
public class Frame implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private int number;

    public Frame() {
    }

    public Frame(String id, int number) {
        this.id = id;
        this.number = number;
    }

    /**
     * The global ID of the frame. Every detection captured in the same frame shares it. It may be
`null` for detections stored before frame IDs were recorded, or created through the API.
     */
    public String getId() {
        return id;
    }
    /**
     * The global ID of the frame. Every detection captured in the same frame shares it. It may be
`null` for detections stored before frame IDs were recorded, or created through the API.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The index of the frame in the video
     */
    public int getNumber() {
        return number;
    }
    /**
     * The index of the frame in the video
     */
    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Frame that = (Frame) obj;
        return Objects.equals(id, that.id)
            && Objects.equals(number, that.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, number);
    }


    public static Frame.Builder builder() {
        return new Frame.Builder();
    }

    public static class Builder {

        private String id;
        private int number;

        public Builder() {
        }

        /**
         * The global ID of the frame. Every detection captured in the same frame shares it. It may be
`null` for detections stored before frame IDs were recorded, or created through the API.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The index of the frame in the video
         */
        public Builder setNumber(int number) {
            this.number = number;
            return this;
        }


        public Frame build() {
            return new Frame(id, number);
        }

    }
}
