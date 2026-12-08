public class Grade {
    private final String category;
    private final double score;
    private final double weight;

    public Grade(String category, double score, double weight) {
        this.category = category;
        this.score = score;
        this.weight = weight;
    }

    public String getCategory() {
        return category;
    }

    public double getScore() {
        return score;
    }

    public double getWeight() {
        return weight;
    }
}