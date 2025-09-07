package springai.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PredictionRequestDto {

    private Double fixedAcidity;

    private Double volatileAcidity;

    private Double citricAcid;

    private Double residualSugar;

    private Double chlorides;

    private Double freeSulfurDioxide;

    private Double totalSulfurDioxide;

    private Double density;
    @JsonProperty("pH")
    private Double ph;

    private Double sulphates;

    private Double alcohol;

    public PredictionRequestDto() {}

    public Double getFixedAcidity() {
        return fixedAcidity;
    }

    public void setFixedAcidity(Double fixedAcidity) {
        this.fixedAcidity = fixedAcidity;
    }

    public Double getVolatileAcidity() {
        return volatileAcidity;
    }

    public void setVolatileAcidity(Double volatileAcidity) {
        this.volatileAcidity = volatileAcidity;
    }

    public Double getCitricAcid() {
        return citricAcid;
    }

    public void setCitricAcid(Double citricAcid) {
        this.citricAcid = citricAcid;
    }

    public Double getResidualSugar() {
        return residualSugar;
    }

    public void setResidualSugar(Double residualSugar) {
        this.residualSugar = residualSugar;
    }

    public Double getChlorides() {
        return chlorides;
    }

    public void setChlorides(Double chlorides) {
        this.chlorides = chlorides;
    }

    public Double getFreeSulfurDioxide() {
        return freeSulfurDioxide;
    }

    public void setFreeSulfurDioxide(Double freeSulfurDioxide) {
        this.freeSulfurDioxide = freeSulfurDioxide;
    }

    public Double getTotalSulfurDioxide() {
        return totalSulfurDioxide;
    }

    public void setTotalSulfurDioxide(Double totalSulfurDioxide) {
        this.totalSulfurDioxide = totalSulfurDioxide;
    }

    public Double getDensity() {
        return density;
    }

    public void setDensity(Double density) {
        this.density = density;
    }
    @JsonProperty("pH")
    public Double getPh() {
        return ph;
    }
    @JsonProperty("pH")
    public void setPh(Double ph) {
        this.ph = ph;
    }

    public Double getSulphates() {
        return sulphates;
    }

    public void setSulphates(Double sulphates) {
        this.sulphates = sulphates;
    }

    public Double getAlcohol() {
        return alcohol;
    }

    public void setAlcohol(Double alcohol) {
        this.alcohol = alcohol;
    }
}