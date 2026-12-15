package com.finastra.api.v1.assetcapture;

import java.util.List;

import javax.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.finastra.api.v1.assetcapture.model.*;

@Controller
@Validated
public interface AssetCaptureAPI {

    // 1. Get assignments for the logged-in user
    @RequestMapping(
        method = RequestMethod.GET,
        value = AssetCaptureAPIConstants.PATH_GET_ASSIGNMENTS,
        produces = { "application/json" }
    )
    ResponseEntity<List<Assignments>> getAssignments(
        @PathVariable("user") String user
    );


    // 2. Get a particular asset configuration
    @RequestMapping(
        method = RequestMethod.GET,
        value = AssetCaptureAPIConstants.PATH_GET_ASSET_CONFIG,
        produces = { "application/json" }
    )
    ResponseEntity<AssetConfiguration> getAssetConfig(
        @PathVariable("configId") String configId
    );


    // 3. Submit captured asset information
    @RequestMapping(
        method = RequestMethod.PUT,
        value = AssetCaptureAPIConstants.PATH_SUBMIT_CAPTURE,
        consumes = { "application/json" },
        produces = { "application/json" }
    )
    ResponseEntity<SubmitCaptureResponse> submitCapture(
        @PathVariable("captureId") String captureId,
        @Valid @RequestBody SubmitCaptureRequest request
    );


    // 4. Presigned PUT URLs for the listed evidence
    @RequestMapping(
        method = RequestMethod.POST,
        value = AssetCaptureAPIConstants.PATH_SUBMIT_CAPTURE_PRESIGNED_URLS,
        consumes = { "application/json" },
        produces = { "application/json" }
    )
    ResponseEntity<SubmitCaptureResponse> submitCapturePresignedUrls(
        @PathVariable("captureId") String captureId,
        @Valid @RequestBody SubmitCaptureRequest request
    );


    // 5. Get captured asset details
    @RequestMapping(
        method = RequestMethod.GET,
        value = AssetCaptureAPIConstants.PATH_GET_CAPTURE,
        produces = { "application/json" }
    )
    ResponseEntity<AssetCapture> getCapture(
        @PathVariable("captureId") String captureId
    );


    // 6. Submit verification decision
    @RequestMapping(
        method = RequestMethod.POST,
        value = AssetCaptureAPIConstants.PATH_SUBMIT_VERIFICATION,
        consumes = { "application/json" },
        produces = { "application/json" }
    )
    ResponseEntity<SubmitVerificationResponse> submitVerification(
        @PathVariable("verificationId") String verificationId,
        @Valid @RequestBody SubmitVerificationRequest request
    );

}