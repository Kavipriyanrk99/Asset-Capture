package com.finastra.api.v1.assetcapture.service;

import com.finastra.api.v1.assetcapture.AssetCaptureAPIConstants;
import com.finastra.api.v1.assetcapture.model.*;

import com.misys.fbp.common.util.FBPService;

@FBPService(
    serviceId = AssetCaptureAPIConstants.SERVICE_BEAN_NAME,
    applicationId = AssetCaptureAPIConstants.APPLICATION_ID
)
public class AssetCaptureAPIService {


    // 1. Get assignments
    public GetAssignmentsResponse getAssignments() {

        // TODO: Add service logic

        return null;
    }


    // 2. Get asset configuration
    public GetAssetConfigResponse getAssetConfig(String configId) {

        // TODO: Add service logic

        return null;
    }


    // 3. Submit asset capture
    public SubmitCaptureResponse submitCapture(
            SubmitCaptureRequest request) {

        // TODO: Add service logic

        return null;
    }


    // 4. Get captured asset details
    public GetCaptureResponse getCapture(String captureId) {

        // TODO: Add service logic

        return null;
    }


    // 5. Submit verification
    public SubmitVerificationResponse submitVerification(
            SubmitVerificationRequest request) {

        // TODO: Add service logic

        return null;
    }

}