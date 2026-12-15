package com.finastra.api.v1.assetcapture.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finastra.api.v1.assetcapture.AssetCaptureAPI;
import com.finastra.api.v1.assetcapture.AssetCaptureAPIConstants;
import com.finastra.api.v1.assetcapture.model.AssetCapture;
import com.finastra.api.v1.assetcapture.model.AssetConfiguration;
import com.finastra.api.v1.assetcapture.model.Assignments;
import com.finastra.api.v1.assetcapture.model.GetCaptureResponse;
import com.finastra.api.v1.assetcapture.model.SubmitCaptureRequest;
import com.finastra.api.v1.assetcapture.model.SubmitCaptureResponse;
import com.finastra.api.v1.assetcapture.model.SubmitVerificationRequest;
import com.finastra.api.v1.assetcapture.model.SubmitVerificationResponse;
import com.finastra.api.v1.assetcapture.service.AssetCaptureAPIService;
import com.misys.fbp.common.util.FBPServiceAppContext;

@RestController
@RequestMapping("/v1")
public class AssetCaptureAPIController implements AssetCaptureAPI {

    AssetCaptureAPIService assetCaptureAPIService = (AssetCaptureAPIService) FBPServiceAppContext
            .getInstance()
            .getApplicationContext()
            .getBean(AssetCaptureAPIConstants.SERVICE_BEAN_NAME);

    @Override
    public ResponseEntity<List<Assignments>> getAssignments(String user) {
        List<Assignments> assignments = assetCaptureAPIService.getAssignments(user);
        return new ResponseEntity<>(assignments, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<AssetConfiguration> getAssetConfig(String configId) {
        AssetConfiguration configuration = assetCaptureAPIService.getAssetConfig(configId);
        return new ResponseEntity<>(configuration, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<AssetCapture> getCapture(String captureId) {
        AssetCapture capture = assetCaptureAPIService.getCapture(captureId);
        return null;
    }

    @Override
    public ResponseEntity<SubmitCaptureResponse> submitCapture(String captureId, @Valid SubmitCaptureRequest request) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public ResponseEntity<SubmitCaptureResponse> submitCapturePresignedUrls(String captureId,
            @Valid SubmitCaptureRequest request) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public ResponseEntity<SubmitVerificationResponse> submitVerification(String verificationId,
            @Valid SubmitVerificationRequest request) {
        // TODO Auto-generated method stub
        return null;
    }
}