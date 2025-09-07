package springai.services;

import springai.dtos.PredictionRequestDto;
import springai.dtos.PredictionResponseDto;

public interface PredictionService {
    PredictionResponseDto predict(PredictionRequestDto request);
}