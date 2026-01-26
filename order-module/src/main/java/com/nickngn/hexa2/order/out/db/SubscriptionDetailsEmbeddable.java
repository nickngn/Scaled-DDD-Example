package com.nickngn.hexa2.order.out.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class SubscriptionDetailsEmbeddable {
    @Enumerated(EnumType.STRING)
    @Column(name = "subscription_frequency")
    private SubscriptionFrequency frequency;

    @Column(name = "subscription_start_date")
    private LocalDate startDate;

    @Column(name = "subscription_end_date")
    private LocalDate endDate;

    @Column(name = "subscription_max_occurrences")
    private int maxOccurrences;

    @Column(name = "subscription_current_occurrence")
    private int currentOccurrence;

    public enum SubscriptionFrequency {
        WEEKLY,
        BIWEEKLY,
        MONTHLY,
        QUARTERLY
    }
}
