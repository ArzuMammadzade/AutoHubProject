package model;

import repository.Identifiable;

import java.time.LocalDate;
import java.util.UUID;

public final class Review implements Identifiable {
    private final UUID id;
    private final UUID carId;
    private final String reviewerName;
    private final int rating; // 1..5
    private final String comment;
    private final LocalDate date;

    public Review(UUID carId, String reviewerName, int rating, String comment) {
        this.id = UUID.randomUUID();
        this.carId = carId;
        this.reviewerName = reviewerName;
        this.rating = rating;
        this.comment = comment;
        this.date = LocalDate.now();
    }

    public UUID getId() { return id; }
    public UUID getCarId() { return carId; }
    public String getReviewerName() { return reviewerName; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return String.format("%s rated %d★: \"%s\" on %s", reviewerName, rating, comment, date);
    }
}
