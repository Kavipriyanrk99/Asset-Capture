
package com.finastra.api.v1.assetcapture.model;

import java.sql.Timestamp;

public class AssetConfiguration {

    private String configId;
    private String assetCategory;
    private String assetSubcategory;
    private Integer version;
    private Integer schemaVersion;
    private String definitionJson;
    private Timestamp createdAt;

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getAssetCategory() {
        return assetCategory;
    }

    public void setAssetCategory(String assetCategory) {
        this.assetCategory = assetCategory;
    }

    public String getAssetSubcategory() {
        return assetSubcategory;
    }

    public void setAssetSubcategory(String assetSubcategory) {
        this.assetSubcategory = assetSubcategory;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Integer getSchemaVersion() {
        return schemaVersion;
    }

    public void setSchemaVersion(Integer schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    public String getDefinitionJson() {
        return definitionJson;
    }

    public void setDefinitionJson(String definitionJson) {
        this.definitionJson = definitionJson;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
