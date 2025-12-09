package com.exprivia.nest.cruud.model;

import com.exprivia.nest.cruud.dto.urbandataset.context.CoordinatesDto;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

/**
 * Extraction Event model
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("Extractions")
public class Extraction {

    @Id
    private String id;

    @NonNull
    @Indexed(unique = true)
    private String extractionName;

    @NonNull
    private String propertyName;

    private String sourceRestApi;

    private String sourceFilesPath;

    private String outputFilesPath;

    private char separator;

    private String producerID;

    private CoordinatesDto coordinates;

    @Builder.Default
    private Boolean autoClean = Boolean.FALSE;

    @Builder.Default
    private Boolean autoConvert = Boolean.FALSE;

    /**
     * Time zone of the source CSV in IANA format (e.g. "Europe/Rome", "America/New_York").
     * This defines how the local timestamps in the CSV should be interpreted when
     * converting to a fixed UTC offset on the resulting UrbanDataset.
     */
    private String csvTimezone;

    /**
     * Fixed UTC offset for the target UrbanDataset in the form "UTC±H[MM]" (e.g. "UTC+2", "UTC-01:30").
     * All timestamps in the resulting UD will be converted to this offset regardless of the
     * timezone of the input CSV.
     */
    private String udUtc;

    /**
     * Enable handling of daylight saving time (DST) transitions. When true the timeline
     * extracted from the CSV will be adjusted to remove gaps (spring forward) or overlaps
     * (fall back) so that the resulting UD is continuous and monotonic. When false
     * timestamps will be converted without attempting to correct for DST transitions.
     */
    @Builder.Default
    private Boolean handle = Boolean.FALSE;

    @Builder.Default
    private Date createdAt = new Date();

}
