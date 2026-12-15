package com.finastra.api.v1.assetcapture;

public class AssetCaptureAPIConstants {

        public static final String PATH_GET_ASSIGNMENTS = "/assetcapture/assignments/{user}";

        public static final String PATH_GET_ASSET_CONFIG = "/assetcapture/configs/{configId}";

        public static final String PATH_SUBMIT_CAPTURE = "/assetcapture/captures/{captureId}";

        public static final String PATH_SUBMIT_CAPTURE_PRESIGNED_URLS = "/captures/{captureId}/upload-urls";

        public static final String PATH_GET_CAPTURE = "/assetcapture/captures/{captureId}";

        public static final String PATH_SUBMIT_VERIFICATION = "/assetcapture/verifications/{verificationId}";

        public static final String SERVICE_BEAN_NAME = "AssetCaptureAPIService";

        public static final String APPLICATION_ID = "CUSTOMEXTN";

}