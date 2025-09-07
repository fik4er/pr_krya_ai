package springai.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import springai.dtos.PredictionRequestDto;
import springai.dtos.PredictionResponseDto;
import springai.services.PredictionService;

@RestController
public class PredictionController {

    private final PredictionService predictionService;

    @Autowired
    public PredictionController(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping("/predict")
    public PredictionResponseDto getPrediction(@RequestBody PredictionRequestDto requestDto) {
        return predictionService.predict(requestDto);
    }
}
