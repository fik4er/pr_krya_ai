package springai.services.impl;

import ai.catboost.*;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import springai.dtos.PredictionRequestDto;
import springai.dtos.PredictionResponseDto;
import springai.services.PredictionService;

@Service
public class CatBoostPredictionServiceImpl implements PredictionService {

    private static final Logger logger = LoggerFactory.getLogger(CatBoostPredictionServiceImpl.class);

    @Value("${model.path}")
    private String modelPath;

    private CatBoostModel model;

    @PostConstruct
    public void init() {
        try {
            logger.info("Loading CatBoost model from: {}", modelPath);
            ClassPathResource resource = new ClassPathResource(modelPath);
            this.model = CatBoostModel.loadModel(resource.getInputStream());
            logger.info("CatBoost model loaded successfully");
        } catch (Exception e) {
            logger.error("Failed to load CatBoost model", e);
            throw new RuntimeException("Failed to load model", e);
        }
    }

    @Override
    public PredictionResponseDto predict(PredictionRequestDto request) {
        try {
            float[] features = {
                    request.getFixedAcidity().floatValue(),
                    request.getVolatileAcidity().floatValue(),
                    request.getCitricAcid().floatValue(),
                    request.getResidualSugar().floatValue(),
                    request.getChlorides().floatValue(),
                    request.getFreeSulfurDioxide().floatValue(),
                    request.getTotalSulfurDioxide().floatValue(),
                    request.getDensity().floatValue(),
                    request.getPh().floatValue(),
                    request.getSulphates().floatValue(),
                    request.getAlcohol().floatValue()
            };
            String[] categoricalFeatures = new String[0];
            CatBoostPredictions predictionResult = model.predict(features, categoricalFeatures);

            double predictedValue = predictionResult.get(0,0) >= 0 ? 1.0 : 0.0;

            return new PredictionResponseDto(predictedValue);

        } catch (Exception e) {
            throw new RuntimeException("Failed to get prediction", e);
        }
    }
}