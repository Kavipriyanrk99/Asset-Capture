package com.finastra.api.v1.assetcapture.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AssetCapture {

    private String captureId;
    private String assignmentId;
    private String configId;
    private String fieldValuesJson;

    private Double gpsLat;
    private Double gpsLng;
    private Double gpsAccuracyM;
    private Timestamp gpsCapturedAt;
    private String gpsIsMock;

    private String capturedBy;
    private Timestamp capturedAt;
    private Timestamp receivedAt;

    private List<Evidence> evidences = new ArrayList<>();

    public String getCaptureId() {
        return captureId;
    }

    public void setCaptureId(String captureId) {
        this.captureId = captureId;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getFieldValuesJson() {
        return fieldValuesJson;
    }

    public void setFieldValuesJson(String fieldValuesJson) {
        this.fieldValuesJson = fieldValuesJson;
    }

    public Double getGpsLat() {
        return gpsLat;
    }

    public void setGpsLat(Double gpsLat) {
        this.gpsLat = gpsLat;
    }

    public Double getGpsLng() {
        return gpsLng;
    }

    public void setGpsLng(Double gpsLng) {
        this.gpsLng = gpsLng;
    }

    public Double getGpsAccuracyM() {
        return gpsAccuracyM;
    }

    public void setGpsAccuracyM(Double gpsAccuracyM) {
        this.gpsAccuracyM = gpsAccuracyM;
    }

    public Timestamp getGpsCapturedAt() {
        return gpsCapturedAt;
    }

    public void setGpsCapturedAt(Timestamp gpsCapturedAt) {
        this.gpsCapturedAt = gpsCapturedAt;
    }

    public String getGpsIsMock() {
        return gpsIsMock;
    }

    public void setGpsIsMock(String gpsIsMock) {
        this.gpsIsMock = gpsIsMock;
    }

    public String getCapturedBy() {
        return capturedBy;
    }

    public void setCapturedBy(String capturedBy) {
        this.capturedBy = capturedBy;
    }

    public Timestamp getCapturedAt() {
        return capturedAt;
    }

    public void setCapturedAt(Timestamp capturedAt) {
        this.capturedAt = capturedAt;
    }

    public Timestamp getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(Timestamp receivedAt) {
        this.receivedAt = receivedAt;
    }

    public List<Evidence> getEvidences() {
        return evidences;
    }

    public void setEvidences(List<Evidence> evidences) {
        this.evidences = evidences;
    }

}