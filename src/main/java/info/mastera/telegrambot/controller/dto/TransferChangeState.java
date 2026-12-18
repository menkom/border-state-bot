package info.mastera.telegrambot.controller.dto;

import org.springframework.lang.NonNull;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * @param estimatedCallAt local time of the waiting zone; null, like the other forecast fields, when the collector has no forecast
 */
public record TransferChangeState(
        @NotBlank String regNum,
        @NonNull StateChangeType changeType,
        @NonNull Status previousStatus,
        @NonNull Status actualStatus,
        @NonNull Integer previousOrderId,
        @NonNull Integer actualOrderId,
        Integer vehiclesLastHour,
        Integer vehiclesLastDay,
        LocalDateTime estimatedCallAt
) {
}
