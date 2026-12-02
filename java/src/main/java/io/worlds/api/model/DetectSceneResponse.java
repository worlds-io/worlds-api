package io.worlds.api.model;

import java.util.Objects;

public class DetectSceneResponse implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private String frameId;
    @jakarta.validation.constraints.NotNull
    private java.time.OffsetDateTime frameTimestamp;
    private Frame frame;
    @jakarta.validation.constraints.NotNull
    private java.util.List<SceneDetection> detections;

    public DetectSceneResponse() {
    }

    public DetectSceneResponse(String frameId, java.time.OffsetDateTime frameTimestamp, Frame frame, java.util.List<SceneDetection> detections) {
        this.frameId = frameId;
        this.frameTimestamp = frameTimestamp;
        this.frame = frame;
        this.detections = detections;
    }

    /**
     * The global ID of the frame the detectors ran on. Every detection in the response shares it.
     */
    public String getFrameId() {
        return frameId;
    }
    /**
     * The global ID of the frame the detectors ran on. Every detection in the response shares it.
     */
    public void setFrameId(String frameId) {
        this.frameId = frameId;
    }

    /**
     * The time of the frame the detectors ran on. A live frame is a few seconds older than the request.
     */
    public java.time.OffsetDateTime getFrameTimestamp() {
        return frameTimestamp;
    }
    /**
     * The time of the frame the detectors ran on. A live frame is a few seconds older than the request.
     */
    public void setFrameTimestamp(java.time.OffsetDateTime frameTimestamp) {
        this.frameTimestamp = frameTimestamp;
    }

    /**
     * Information about the video frame the detectors ran on
     */
    public Frame getFrame() {
        return frame;
    }
    /**
     * Information about the video frame the detectors ran on
     */
    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    /**
     * The detections in the frame
     */
    public java.util.List<SceneDetection> getDetections() {
        return detections;
    }
    /**
     * The detections in the frame
     */
    public void setDetections(java.util.List<SceneDetection> detections) {
        this.detections = detections;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final DetectSceneResponse that = (DetectSceneResponse) obj;
        return Objects.equals(frameId, that.frameId)
            && Objects.equals(frameTimestamp, that.frameTimestamp)
            && Objects.equals(frame, that.frame)
            && Objects.equals(detections, that.detections);
    }

    @Override
    public int hashCode() {
        return Objects.hash(frameId, frameTimestamp, frame, detections);
    }


    public static DetectSceneResponse.Builder builder() {
        return new DetectSceneResponse.Builder();
    }

    public static class Builder {

        private String frameId;
        private java.time.OffsetDateTime frameTimestamp;
        private Frame frame;
        private java.util.List<SceneDetection> detections;

        public Builder() {
        }

        /**
         * The global ID of the frame the detectors ran on. Every detection in the response shares it.
         */
        public Builder setFrameId(String frameId) {
            this.frameId = frameId;
            return this;
        }

        /**
         * The time of the frame the detectors ran on. A live frame is a few seconds older than the request.
         */
        public Builder setFrameTimestamp(java.time.OffsetDateTime frameTimestamp) {
            this.frameTimestamp = frameTimestamp;
            return this;
        }

        /**
         * Information about the video frame the detectors ran on
         */
        public Builder setFrame(Frame frame) {
            this.frame = frame;
            return this;
        }

        /**
         * The detections in the frame
         */
        public Builder setDetections(java.util.List<SceneDetection> detections) {
            this.detections = detections;
            return this;
        }


        public DetectSceneResponse build() {
            return new DetectSceneResponse(frameId, frameTimestamp, frame, detections);
        }

    }
}
