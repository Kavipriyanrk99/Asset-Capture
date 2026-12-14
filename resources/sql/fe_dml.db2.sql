-- Seed script for the two asset configurations and their capture assignments
-- Insert the CAR configuration
INSERT INTO ac_asset_config (
    config_id,
    asset_category,
    asset_subcategory,
    version,
    schema_version,
    definition_json,
    created_at
)
VALUES (
    'CAR_V1',
    'PHYSICAL',
    'CAR',
    1,
    1,
    '{}',
    CURRENT TIMESTAMP
);

-- Insert the LAND configuration
INSERT INTO ac_asset_config (
    config_id,
    asset_category,
    asset_subcategory,
    version,
    schema_version,
    definition_json,
    created_at
)
VALUES (
    'LAND_V1',
    'PROPERTY',
    'LAND',
    1,
    1,
    '{}',
    CURRENT TIMESTAMP
);

-- Assign the car capture task to fo1
INSERT INTO ac_assignment (
    assignment_id,
    task_type,
    account_no,
    config_id,
    capture_id,
    assigned_to,
    status,
    row_version,
    assigned_at,
    updated_at
)
VALUES (
    'AC001',
    'CAPTURE',
    'FIN10001',
    'CAR_V1',
    NULL,
    'fo1',
    'ASSIGNED',
    0,
    CURRENT TIMESTAMP,
    CURRENT TIMESTAMP
);

-- Assign the land capture task to fo1
INSERT INTO ac_assignment (
    assignment_id,
    task_type,
    account_no,
    config_id,
    capture_id,
    assigned_to,
    status,
    row_version,
    assigned_at,
    updated_at
)
VALUES (
    'AC002',
    'CAPTURE',
    'FIN10002',
    'LAND_V1',
    NULL,
    'fo1',
    'ASSIGNED',
    0,
    CURRENT TIMESTAMP,
    CURRENT TIMESTAMP
);

COMMIT;