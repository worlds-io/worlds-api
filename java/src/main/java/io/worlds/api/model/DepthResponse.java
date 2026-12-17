package io.worlds.api.model;

import java.util.Objects;

/**
 * The estimated depth of each pixel in an image. The PNG images have the same dimensions as the source image. The query fails
if they are larger than 12 MiB in total (16 MiB once base64 encoded), which can happen when requesting normals for a 4K
image.
 */
public class DepthResponse implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String depthPng;
    @jakarta.validation.constraints.NotNull
    private DepthEncoding encoding;
    private CameraIntrinsics intrinsics;
    private String normalsPng;
    private String confidencePng;

    public DepthResponse() {
    }

    public DepthResponse(String depthPng, DepthEncoding encoding, CameraIntrinsics intrinsics, String normalsPng, String confidencePng) {
        this.depthPng = depthPng;
        this.encoding = encoding;
        this.intrinsics = intrinsics;
        this.normalsPng = normalsPng;
        this.confidencePng = confidencePng;
    }

    /**
     * The depth map, as a base64 encoded 16-bit grayscale PNG. See `encoding` for how to read the values.
     */
    public String getDepthPng() {
        return depthPng;
    }
    /**
     * The depth map, as a base64 encoded 16-bit grayscale PNG. See `encoding` for how to read the values.
     */
    public void setDepthPng(String depthPng) {
        this.depthPng = depthPng;
    }

    /**
     * How to read the values in `depthPng`
     */
    public DepthEncoding getEncoding() {
        return encoding;
    }
    /**
     * How to read the values in `depthPng`
     */
    public void setEncoding(DepthEncoding encoding) {
        this.encoding = encoding;
    }

    /**
     * The camera model estimated from the image. Always present when `encoding` is `METRIC_CENTIMETERS`.
     */
    public CameraIntrinsics getIntrinsics() {
        return intrinsics;
    }
    /**
     * The camera model estimated from the image. Always present when `encoding` is `METRIC_CENTIMETERS`.
     */
    public void setIntrinsics(CameraIntrinsics intrinsics) {
        this.intrinsics = intrinsics;
    }

    /**
     * The surface normals, as a base64 encoded 8-bit color PNG. Each component of the normal is the channel's value / 255 * 2 - 1.
The channels are in OpenCV's order: x is blue, y is green and z is red. Only present if `includeNormals` was true in the
original query.
     */
    public String getNormalsPng() {
        return normalsPng;
    }
    /**
     * The surface normals, as a base64 encoded 8-bit color PNG. Each component of the normal is the channel's value / 255 * 2 - 1.
The channels are in OpenCV's order: x is blue, y is green and z is red. Only present if `includeNormals` was true in the
original query.
     */
    public void setNormalsPng(String normalsPng) {
        this.normalsPng = normalsPng;
    }

    /**
     * The model's confidence in each pixel, as a base64 encoded 16-bit grayscale PNG scaled from 0 to 65535. The depth map is
already 0 where the confidence is low. Only present if `includeConfidence` was true in the original query.
     */
    public String getConfidencePng() {
        return confidencePng;
    }
    /**
     * The model's confidence in each pixel, as a base64 encoded 16-bit grayscale PNG scaled from 0 to 65535. The depth map is
already 0 where the confidence is low. Only present if `includeConfidence` was true in the original query.
     */
    public void setConfidencePng(String confidencePng) {
        this.confidencePng = confidencePng;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DepthResponse that = (DepthResponse) obj;
        return Objects.equals(depthPng, that.depthPng)
            && Objects.equals(encoding, that.encoding)
            && Objects.equals(intrinsics, that.intrinsics)
            && Objects.equals(normalsPng, that.normalsPng)
            && Objects.equals(confidencePng, that.confidencePng);
    }

    @Override
    public int hashCode() {
        return Objects.hash(depthPng, encoding, intrinsics, normalsPng, confidencePng);
    }


    public static DepthResponse.Builder builder() {
        return new DepthResponse.Builder();
    }

    public static class Builder {

        private String depthPng;
        private DepthEncoding encoding;
        private CameraIntrinsics intrinsics;
        private String normalsPng;
        private String confidencePng;

        public Builder() {
        }

        /**
         * The depth map, as a base64 encoded 16-bit grayscale PNG. See `encoding` for how to read the values.
         */
        public Builder setDepthPng(String depthPng) {
            this.depthPng = depthPng;
            return this;
        }

        /**
         * How to read the values in `depthPng`
         */
        public Builder setEncoding(DepthEncoding encoding) {
            this.encoding = encoding;
            return this;
        }

        /**
         * The camera model estimated from the image. Always present when `encoding` is `METRIC_CENTIMETERS`.
         */
        public Builder setIntrinsics(CameraIntrinsics intrinsics) {
            this.intrinsics = intrinsics;
            return this;
        }

        /**
         * The surface normals, as a base64 encoded 8-bit color PNG. Each component of the normal is the channel's value / 255 * 2 - 1.
The channels are in OpenCV's order: x is blue, y is green and z is red. Only present if `includeNormals` was true in the
original query.
         */
        public Builder setNormalsPng(String normalsPng) {
            this.normalsPng = normalsPng;
            return this;
        }

        /**
         * The model's confidence in each pixel, as a base64 encoded 16-bit grayscale PNG scaled from 0 to 65535. The depth map is
already 0 where the confidence is low. Only present if `includeConfidence` was true in the original query.
         */
        public Builder setConfidencePng(String confidencePng) {
            this.confidencePng = confidencePng;
            return this;
        }


        public DepthResponse build() {
            return new DepthResponse(depthPng, encoding, intrinsics, normalsPng, confidencePng);
        }

    }
}
