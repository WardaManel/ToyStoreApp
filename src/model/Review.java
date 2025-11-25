package model;

public class Review {
    private String opinion;
    private int rating;

    public Review(String opinion, int rating) {
        this.opinion = opinion;
        this.rating = rating;
    }

    public String getOpinion() { return opinion; }
    public int getRating() { return rating; }
}