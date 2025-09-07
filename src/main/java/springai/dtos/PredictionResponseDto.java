package springai.dtos;

public class PredictionResponseDto {
    private double prediction;


    public PredictionResponseDto() {}

    public PredictionResponseDto(double prediction) {
        this.prediction = prediction;
    }

    public double getPrediction() { return prediction; }
    public void setPrediction(Integer prediction) { this.prediction = prediction; }

}