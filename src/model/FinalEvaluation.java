package model;

public record FinalEvaluation(int workPerformance, int professionalism,
                              int communication, String comment) {
    public FinalEvaluation {
        for (int score : new int[]{workPerformance, professionalism, communication}) {
            if (score < 1 || score > 5) throw new IllegalArgumentException("Use scores from 1 to 5");
        }
        if (comment == null || comment.isBlank()) throw new IllegalArgumentException("Enter a comment");
    }
}
