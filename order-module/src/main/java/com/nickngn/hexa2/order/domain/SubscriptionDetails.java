package com.nickngn.hexa2.order.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDetails {
    private SubscriptionFrequency frequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private int maxOccurrences;
    private int currentOccurrence;

    public enum SubscriptionFrequency {
        WEEKLY,
        BIWEEKLY,
        MONTHLY,
        QUARTERLY
    }
}
