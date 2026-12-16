package io.worlds.api.model;

import java.util.Objects;

/**
 * The camera model estimated from the image itself, not from calibration. `fx` and `cx` are fractions of the image's width,
and `fy` and `cy` are fractions of its height, so multiply them by the width and height to get pixels.

To convert the pixel in column `x` and row `y`, counted from 0, to a position in meters:
u = (x + 0.5) / width, v = (y + 0.5) / height, Z = depth in meters, X = (u - cx) / fx * Z, Y = (v - cy) / fy * Z.
 */
public class CameraIntrinsics implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private double fx;
    private double fy;
    private double cx;
    private double cy;
    private double fovXDegrees;
    private double fovYDegrees;

    public CameraIntrinsics() {
    }

    public CameraIntrinsics(double fx, double fy, double cx, double cy, double fovXDegrees, double fovYDegrees) {
        this.fx = fx;
        this.fy = fy;
        this.cx = cx;
        this.cy = cy;
        this.fovXDegrees = fovXDegrees;
        this.fovYDegrees = fovYDegrees;
    }

    /**
     * The horizontal focal length
     */
    public double getFx() {
        return fx;
    }
    /**
     * The horizontal focal length
     */
    public void setFx(double fx) {
        this.fx = fx;
    }

    /**
     * The vertical focal length
     */
    public double getFy() {
        return fy;
    }
    /**
     * The vertical focal length
     */
    public void setFy(double fy) {
        this.fy = fy;
    }

    /**
     * The horizontal position of the optical center
     */
    public double getCx() {
        return cx;
    }
    /**
     * The horizontal position of the optical center
     */
    public void setCx(double cx) {
        this.cx = cx;
    }

    /**
     * The vertical position of the optical center
     */
    public double getCy() {
        return cy;
    }
    /**
     * The vertical position of the optical center
     */
    public void setCy(double cy) {
        this.cy = cy;
    }

    /**
     * The horizontal field of view, in degrees
     */
    public double getFovXDegrees() {
        return fovXDegrees;
    }
    /**
     * The horizontal field of view, in degrees
     */
    public void setFovXDegrees(double fovXDegrees) {
        this.fovXDegrees = fovXDegrees;
    }

    /**
     * The vertical field of view, in degrees
     */
    public double getFovYDegrees() {
        return fovYDegrees;
    }
    /**
     * The vertical field of view, in degrees
     */
    public void setFovYDegrees(double fovYDegrees) {
        this.fovYDegrees = fovYDegrees;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final CameraIntrinsics that = (CameraIntrinsics) obj;
        return Objects.equals(fx, that.fx)
            && Objects.equals(fy, that.fy)
            && Objects.equals(cx, that.cx)
            && Objects.equals(cy, that.cy)
            && Objects.equals(fovXDegrees, that.fovXDegrees)
            && Objects.equals(fovYDegrees, that.fovYDegrees);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fx, fy, cx, cy, fovXDegrees, fovYDegrees);
    }


    public static CameraIntrinsics.Builder builder() {
        return new CameraIntrinsics.Builder();
    }

    public static class Builder {

        private double fx;
        private double fy;
        private double cx;
        private double cy;
        private double fovXDegrees;
        private double fovYDegrees;

        public Builder() {
        }

        /**
         * The horizontal focal length
         */
        public Builder setFx(double fx) {
            this.fx = fx;
            return this;
        }

        /**
         * The vertical focal length
         */
        public Builder setFy(double fy) {
            this.fy = fy;
            return this;
        }

        /**
         * The horizontal position of the optical center
         */
        public Builder setCx(double cx) {
            this.cx = cx;
            return this;
        }

        /**
         * The vertical position of the optical center
         */
        public Builder setCy(double cy) {
            this.cy = cy;
            return this;
        }

        /**
         * The horizontal field of view, in degrees
         */
        public Builder setFovXDegrees(double fovXDegrees) {
            this.fovXDegrees = fovXDegrees;
            return this;
        }

        /**
         * The vertical field of view, in degrees
         */
        public Builder setFovYDegrees(double fovYDegrees) {
            this.fovYDegrees = fovYDegrees;
            return this;
        }


        public CameraIntrinsics build() {
            return new CameraIntrinsics(fx, fy, cx, cy, fovXDegrees, fovYDegrees);
        }

    }
}
