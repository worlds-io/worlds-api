package io.worlds.api.model;

import java.util.Objects;

/**
 * A reference to a site or component. It is returned even when the caller cannot read the component
itself, such as an edge shared with a site the caller does not hold, so only its name is given.
 */
public class HealthComponentRef implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private HealthComponentType type;
    @jakarta.validation.constraints.NotNull
    private String id;
    @jakarta.validation.constraints.NotNull
    private String name;

    public HealthComponentRef() {
    }

    public HealthComponentRef(HealthComponentType type, String id, String name) {
        this.type = type;
        this.id = id;
        this.name = name;
    }

    /**
     * The kind of component.
     */
    public HealthComponentType getType() {
        return type;
    }
    /**
     * The kind of component.
     */
    public void setType(HealthComponentType type) {
        this.type = type;
    }

    /**
     * The component's unique identifier.
     */
    public String getId() {
        return id;
    }
    /**
     * The component's unique identifier.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * The component's name.
     */
    public String getName() {
        return name;
    }
    /**
     * The component's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final HealthComponentRef that = (HealthComponentRef) obj;
        return Objects.equals(type, that.type)
            && Objects.equals(id, that.id)
            && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, id, name);
    }


    public static HealthComponentRef.Builder builder() {
        return new HealthComponentRef.Builder();
    }

    public static class Builder {

        private HealthComponentType type;
        private String id;
        private String name;

        public Builder() {
        }

        /**
         * The kind of component.
         */
        public Builder setType(HealthComponentType type) {
            this.type = type;
            return this;
        }

        /**
         * The component's unique identifier.
         */
        public Builder setId(String id) {
            this.id = id;
            return this;
        }

        /**
         * The component's name.
         */
        public Builder setName(String name) {
            this.name = name;
            return this;
        }


        public HealthComponentRef build() {
            return new HealthComponentRef(type, id, name);
        }

    }
}
