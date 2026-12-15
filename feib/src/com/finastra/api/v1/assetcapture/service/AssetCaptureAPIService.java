package com.finastra.api.v1.assetcapture.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.finastra.api.v1.assetcapture.AssetCaptureAPIConstants;
import com.finastra.api.v1.assetcapture.model.AssetCapture;
import com.finastra.api.v1.assetcapture.model.AssetConfiguration;
import com.finastra.api.v1.assetcapture.model.Assignments;
import com.finastra.api.v1.assetcapture.model.Evidence;
import com.finastra.api.v1.assetcapture.model.SubmitCaptureRequest;
import com.finastra.api.v1.assetcapture.model.SubmitCaptureResponse;
import com.finastra.api.v1.assetcapture.model.SubmitVerificationRequest;
import com.finastra.api.v1.assetcapture.model.SubmitVerificationResponse;
import com.misys.bankfusion.common.exception.ExceptionUtil;
import com.misys.fbp.common.util.FBPService;
import com.trapedza.bankfusion.servercommon.core.BankFusionThreadLocal;

@FBPService(serviceId = AssetCaptureAPIConstants.SERVICE_BEAN_NAME, applicationId = AssetCaptureAPIConstants.APPLICATION_ID)
public class AssetCaptureAPIService {
    private transient final static Log LOGGER = LogFactory.getLog(AssetCaptureAPIService.class.getName());

    private Connection getJdbcConnection() {
        return BankFusionThreadLocal.getPersistanceFactory().getJDBCConnection();
    }

    private static final String FIND_ASSIGNMENTS = "SELECT ASSIGNMENT_ID, TASK_TYPE, ACCOUNT_NO, CONFIG_ID, " +
            "CAPTURE_ID, ASSIGNED_TO, STATUS, ROW_VERSION, " +
            "ASSIGNED_AT, UPDATED_AT " +
            "FROM YOUR_TABLE_NAME WHERE ASSIGNED_TO = ?";

    // 1. Get assignments
    public List<Assignments> getAssignments(String user) {
        List<Assignments> assignmentList = new ArrayList<>();
        try (PreparedStatement ps = getJdbcConnection().prepareStatement(FIND_ASSIGNMENTS)) {
            ps.setString(1, user);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Assignments response = new Assignments();
                    response.setAssignmentId(rs.getString("ASSIGNMENT_ID"));
                    response.setTaskType(rs.getString("TASK_TYPE"));
                    response.setAccountNo(rs.getString("ACCOUNT_NO"));
                    response.setConfigId(rs.getString("CONFIG_ID"));
                    response.setCaptureId(rs.getString("CAPTURE_ID"));
                    response.setAssignedTo(rs.getString("ASSIGNED_TO"));
                    response.setStatus(rs.getString("STATUS"));
                    response.setRowVersion(rs.getInt("ROW_VERSION"));
                    response.setAssignedAt(rs.getTimestamp("ASSIGNED_AT"));
                    response.setUpdatedAt(rs.getTimestamp("UPDATED_AT"));

                    assignmentList.add(response);
                }
            }
        } catch (SQLException e) {
            LOGGER.error(ExceptionUtil.getExceptionAsString(e));
        }

        return assignmentList;
    }

    private static final String FIND_ASSET_CONFIGURATION = "SELECT CONFIG_ID, ASSET_CATEGORY, ASSET_SUBCATEGORY, " +
            "\"VERSION\", SCHEMA_VERSION, DEFINITION_JSON, CREATED_AT " +
            "FROM YOUR_TABLE_NAME WHERE CONFIG_ID = ?";

    // 2. Get asset configuration
    public AssetConfiguration getAssetConfig(String configId) {

        AssetConfiguration assetConfiguration = null;
        try (PreparedStatement ps = getJdbcConnection().prepareStatement(FIND_ASSET_CONFIGURATION)) {
            ps.setString(1, configId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    assetConfiguration = new AssetConfiguration();
                    assetConfiguration.setConfigId(
                            rs.getString("CONFIG_ID"));
                    assetConfiguration.setAssetCategory(
                            rs.getString("ASSET_CATEGORY"));
                    assetConfiguration.setAssetSubcategory(
                            rs.getString("ASSET_SUBCATEGORY"));
                    assetConfiguration.setVersion(
                            rs.getInt("VERSION"));
                    assetConfiguration.setSchemaVersion(
                            rs.getInt("SCHEMA_VERSION"));
                    // CLOB JSON is returned as String
                    assetConfiguration.setDefinitionJson(
                            rs.getString("DEFINITION_JSON"));
                    assetConfiguration.setCreatedAt(
                            rs.getTimestamp("CREATED_AT"));
                }
            }
        } catch (SQLException e) {
            LOGGER.error(ExceptionUtil.getExceptionAsString(e));
        }

        return assetConfiguration;
    }

    // 3. Submit asset capture
    public SubmitCaptureResponse submitCapture(
            SubmitCaptureRequest request) {

        // TODO: Add service logic

        return null;
    }

    private static final String FIND_ASSET_CAPTURES_BY_CAPTURE_ID = "SELECT " +
            "A.CAPTURE_ID, " +
            "A.ASSIGNMENT_ID, " +
            "A.CONFIG_ID, " +
            "A.FIELD_VALUES_JSON, " +
            "A.GPS_LAT, " +
            "A.GPS_LNG, " +
            "A.GPS_ACCURACY_M, " +
            "A.GPS_CAPTURED_AT, " +
            "A.GPS_IS_MOCK, " +
            "A.CAPTURED_BY, " +
            "A.CAPTURED_AT, " +
            "A.RECEIVED_AT, " +
            "B.EVIDENCE_ID, " +
            "B.KIND, " +
            "B.SLOT_CODE, " +
            "B.OBJECT_KEY, " +
            "B.CONTENT_TYPE, " +
            "B.SIZE_BYTES, " +
            "B.SHA256, " +
            "B.CAPTURED_AT AS EVIDENCE_CAPTURED_AT " +
            "FROM CUSTOMEXTN.AC_ASSET_CAPTURE A " +
            "LEFT JOIN CUSTOMEXTN.AC_EVIDENCE B " +
            "ON A.CAPTURE_ID = B.CAPTURE_ID " +
            "WHERE A.CAPTURE_ID = ? " +
            "ORDER BY A.CAPTURED_AT DESC";

    // 5. Get captured asset details
    public AssetCapture getCapture(String captureId) {
        AssetCapture assetCapture = null;

        try (PreparedStatement ps = getJdbcConnection()
                .prepareStatement(FIND_ASSET_CAPTURES_BY_CAPTURE_ID)) {
            ps.setString(1, captureId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // Create AssetCapture only once
                    if (assetCapture == null) {
                        assetCapture = new AssetCapture();
                        assetCapture.setCaptureId(rs.getString("CAPTURE_ID"));
                        assetCapture.setAssignmentId(rs.getString("ASSIGNMENT_ID"));
                        assetCapture.setConfigId(rs.getString("CONFIG_ID"));
                        assetCapture.setFieldValuesJson(rs.getString("FIELD_VALUES_JSON"));
                        assetCapture.setGpsLat(
                                rs.getBigDecimal("GPS_LAT") != null
                                        ? rs.getBigDecimal("GPS_LAT").doubleValue()
                                        : null);
                        assetCapture.setGpsLng(
                                rs.getBigDecimal("GPS_LNG") != null
                                        ? rs.getBigDecimal("GPS_LNG").doubleValue()
                                        : null);
                        assetCapture.setGpsAccuracyM(
                                rs.getBigDecimal("GPS_ACCURACY_M") != null
                                        ? rs.getBigDecimal("GPS_ACCURACY_M").doubleValue()
                                        : null);
                        assetCapture.setGpsCapturedAt(
                                rs.getTimestamp("GPS_CAPTURED_AT"));
                        assetCapture.setGpsIsMock(rs.getString("GPS_IS_MOCK"));
                        assetCapture.setCapturedBy(rs.getString("CAPTURED_BY"));
                        assetCapture.setCapturedAt(rs.getTimestamp("CAPTURED_AT"));
                        assetCapture.setReceivedAt(rs.getTimestamp("RECEIVED_AT"));
                    }

                    // Map Evidence records
                    String evidenceId = rs.getString("EVIDENCE_ID");

                    if (evidenceId != null) {
                        Evidence evidence = new Evidence();
                        evidence.setEvidenceId(evidenceId);
                        evidence.setKind(rs.getString("KIND"));
                        evidence.setSlotCode(rs.getString("SLOT_CODE"));
                        evidence.setObjectKey(rs.getString("OBJECT_KEY"));
                        evidence.setContentType(rs.getString("CONTENT_TYPE"));

                        long sizeBytes = rs.getLong("SIZE_BYTES");
                        evidence.setSizeBytes(rs.wasNull() ? null : sizeBytes);
                        evidence.setSha256(rs.getString("SHA256"));
                        evidence.setCapturedAt(
                                rs.getTimestamp("EVIDENCE_CAPTURED_AT"));
                        assetCapture.getEvidences().add(evidence);
                    }
                }
            }

        } catch (SQLException e) {
            LOGGER.error(ExceptionUtil.getExceptionAsString(e));
        }

        return assetCapture;
    }

    // 6. Submit verification
    public SubmitVerificationResponse submitVerification(
            SubmitVerificationRequest request) {

        // TODO: Add service logic

        return null;
    }

}