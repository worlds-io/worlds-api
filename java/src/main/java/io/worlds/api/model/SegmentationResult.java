package io.worlds.api.model;

import java.util.Objects;

public class SegmentationResult implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.validation.constraints.NotNull
    private Segment segment;
    private Integer regionIndex;
    private String promptLabel;
    private Integer promptIndex;

    public SegmentationResult() {
    }

    public SegmentationResult(Segment segment, Integer regionIndex, String promptLabel, Integer promptIndex) {
        this.segment = segment;
        this.regionIndex = regionIndex;
        this.promptLabel = promptLabel;
        this.promptIndex = promptIndex;
    }

    /**
     * The actual segment
     */
    public Segment getSegment() {
        return segment;
    }
    /**
     * The actual segment
     */
    public void setSegment(Segment segment) {
        this.segment = segment;
    }

    /**
     * The index of the region in the provided regions array that selected the segment. Only applicable if `regions` was specified in the original query.
     */
    public Integer getRegionIndex() {
        return regionIndex;
    }
    /**
     * The index of the region in the provided regions array that selected the segment. Only applicable if `regions` was specified in the original query.
     */
    public void setRegionIndex(Integer regionIndex) {
        this.regionIndex = regionIndex;
    }

    /**
     * The text that this segment matches. Only present for segments found by `texts`.
     */
    public String getPromptLabel() {
        return promptLabel;
    }
    /**
     * The text that this segment matches. Only present for segments found by `texts`.
     */
    public void setPromptLabel(String promptLabel) {
        this.promptLabel = promptLabel;
    }

    /**
     * The index of the prompt that produced this segment. Prompts are numbered from 0 in this order: each of the `texts` (or
a single prompt for the exemplars, if there are no texts), then each of the `regions`, then each of the `points`. For
`segmentationForTrack`, 0 is the track's detection and the `points` start at 1. When everything in the image is
segmented, this is the index of the grid point instead, counted along each row from the top left. A prompt that found
nothing has no results, and the others keep their numbers.
     */
    public Integer getPromptIndex() {
        return promptIndex;
    }
    /**
     * The index of the prompt that produced this segment. Prompts are numbered from 0 in this order: each of the `texts` (or
a single prompt for the exemplars, if there are no texts), then each of the `regions`, then each of the `points`. For
`segmentationForTrack`, 0 is the track's detection and the `points` start at 1. When everything in the image is
segmented, this is the index of the grid point instead, counted along each row from the top left. A prompt that found
nothing has no results, and the others keep their numbers.
     */
    public void setPromptIndex(Integer promptIndex) {
        this.promptIndex = promptIndex;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final SegmentationResult that = (SegmentationResult) obj;
        return Objects.equals(segment, that.segment)
            && Objects.equals(regionIndex, that.regionIndex)
            && Objects.equals(promptLabel, that.promptLabel)
            && Objects.equals(promptIndex, that.promptIndex);
    }

    @Override
    public int hashCode() {
        return Objects.hash(segment, regionIndex, promptLabel, promptIndex);
    }


    public static SegmentationResult.Builder builder() {
        return new SegmentationResult.Builder();
    }

    public static class Builder {

        private Segment segment;
        private Integer regionIndex;
        private String promptLabel;
        private Integer promptIndex;

        public Builder() {
        }

        /**
         * The actual segment
         */
        public Builder setSegment(Segment segment) {
            this.segment = segment;
            return this;
        }

        /**
         * The index of the region in the provided regions array that selected the segment. Only applicable if `regions` was specified in the original query.
         */
        public Builder setRegionIndex(Integer regionIndex) {
            this.regionIndex = regionIndex;
            return this;
        }

        /**
         * The text that this segment matches. Only present for segments found by `texts`.
         */
        public Builder setPromptLabel(String promptLabel) {
            this.promptLabel = promptLabel;
            return this;
        }

        /**
         * The index of the prompt that produced this segment. Prompts are numbered from 0 in this order: each of the `texts` (or
a single prompt for the exemplars, if there are no texts), then each of the `regions`, then each of the `points`. For
`segmentationForTrack`, 0 is the track's detection and the `points` start at 1. When everything in the image is
segmented, this is the index of the grid point instead, counted along each row from the top left. A prompt that found
nothing has no results, and the others keep their numbers.
         */
        public Builder setPromptIndex(Integer promptIndex) {
            this.promptIndex = promptIndex;
            return this;
        }


        public SegmentationResult build() {
            return new SegmentationResult(segment, regionIndex, promptLabel, promptIndex);
        }

    }
}
