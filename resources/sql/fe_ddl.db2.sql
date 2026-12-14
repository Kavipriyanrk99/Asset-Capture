SET SCHEMA CUSTOMEXTN;

-- ac_asset_config
CREATE TABLE ac_asset_config (
    config_id VARCHAR(40) NOT NULL,
    asset_category VARCHAR(20) NOT NULL,
    asset_subcategory VARCHAR(30) NOT NULL,
    version INTEGER NOT NULL,
    schema_version INTEGER NOT NULL,
    definition_json CLOB(1M) NOT NULL,
    created_at TIMESTAMP NOT NULL,

    CONSTRAINT pk_ac_asset_config
        PRIMARY KEY (config_id),

    CONSTRAINT uq_asset_subcategory_version
        UNIQUE (asset_subcategory, version)
);

-- ac_assignment
CREATE TABLE ac_assignment (
    assignment_id VARCHAR(20) NOT NULL,
    task_type VARCHAR(10) NOT NULL,
    account_no VARCHAR(20) NOT NULL,
    config_id VARCHAR(40) NOT NULL,
    capture_id VARCHAR(36),
    assigned_to VARCHAR(50) NOT NULL,
    status VARCHAR(30) NOT NULL,
    row_version INTEGER NOT NULL DEFAULT 0,
    assigned_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT pk_ac_assignment
        PRIMARY KEY (assignment_id),

    CONSTRAINT fk_assignment_asset_config
        FOREIGN KEY (config_id)
        REFERENCES ac_asset_config (config_id)
);

ALTER TABLE ac_assignment
ADD CONSTRAINT chk_assignment_task_type
CHECK (task_type IN ('CAPTURE', 'VERIFY'));

-- ac_asset_capture
CREATE TABLE ac_asset_capture (
    capture_id VARCHAR(36) NOT NULL,
    assignment_id VARCHAR(20) NOT NULL,
    config_id VARCHAR(40) NOT NULL,
    field_values_json CLOB(1M) NOT NULL,
    gps_lat DECIMAL(10,7),
    gps_lng DECIMAL(10,7),
    gps_accuracy_m DECIMAL(8,2),
    gps_captured_at TIMESTAMP,
    gps_is_mock CHAR(1),
    captured_by VARCHAR(50) NOT NULL,
    captured_at TIMESTAMP NOT NULL,
    received_at TIMESTAMP NOT NULL,

    CONSTRAINT pk_ac_asset_capture
        PRIMARY KEY (capture_id),

    CONSTRAINT uq_capture_assignment
        UNIQUE (assignment_id),

    CONSTRAINT fk_capture_assignment
        FOREIGN KEY (assignment_id)
        REFERENCES ac_assignment (assignment_id),

    CONSTRAINT fk_capture_config
        FOREIGN KEY (config_id)
        REFERENCES ac_asset_config (config_id),

    CONSTRAINT chk_capture_gps_mock
        CHECK (gps_is_mock IN ('Y', 'N'))
);

-- ac_evidence
CREATE TABLE ac_evidence (
    evidence_id VARCHAR(36) NOT NULL,
    capture_id VARCHAR(36) NOT NULL,
    kind VARCHAR(10) NOT NULL,
    slot_code VARCHAR(40) NOT NULL,
    object_key VARCHAR(300) NOT NULL,
    content_type VARCHAR(60) NOT NULL,
    size_bytes BIGINT NOT NULL,
    sha256 VARCHAR(64) NOT NULL,
    captured_at TIMESTAMP NOT NULL,

    CONSTRAINT pk_ac_evidence
        PRIMARY KEY (evidence_id),

    CONSTRAINT fk_evidence_capture
        FOREIGN KEY (capture_id)
        REFERENCES ac_asset_capture (capture_id),

    CONSTRAINT chk_evidence_kind
        CHECK (kind IN ('PHOTO', 'DOCUMENT')),

    CONSTRAINT chk_evidence_size
        CHECK (size_bytes >= 0)
);

-- ac_verification
CREATE TABLE ac_verification (
    verification_id VARCHAR(36) NOT NULL,
    assignment_id VARCHAR(20) NOT NULL,
    capture_id VARCHAR(36) NOT NULL,
    outcome VARCHAR(10) NOT NULL,
    reason_code VARCHAR(40),
    remarks VARCHAR(1000),
    gps_lat DECIMAL(10,7),
    gps_lng DECIMAL(10,7),
    verified_by VARCHAR(50) NOT NULL,
    verified_at TIMESTAMP NOT NULL,
    received_at TIMESTAMP NOT NULL,

    CONSTRAINT pk_ac_verification
        PRIMARY KEY (verification_id),

    CONSTRAINT uq_verification_assignment
        UNIQUE (assignment_id),

    CONSTRAINT fk_verification_assignment
        FOREIGN KEY (assignment_id)
        REFERENCES ac_assignment (assignment_id),

    CONSTRAINT fk_verification_capture
        FOREIGN KEY (capture_id)
        REFERENCES ac_asset_capture (capture_id),

    CONSTRAINT chk_verification_outcome
        CHECK (outcome IN ('APPROVED', 'REJECTED'))
);

-- ac_audit_log
CREATE TABLE ac_audit_log (
    id BIGINT NOT NULL
        GENERATED ALWAYS AS IDENTITY
        (START WITH 1 INCREMENT BY 1),

    entity_type VARCHAR(20) NOT NULL,
    entity_id VARCHAR(36) NOT NULL,
    action VARCHAR(40) NOT NULL,
    actor VARCHAR(50) NOT NULL,
    occurred_at TIMESTAMP NOT NULL,
    details_json CLOB(1M),

    CONSTRAINT pk_ac_audit_log
        PRIMARY KEY (id)
);

COMMIT;