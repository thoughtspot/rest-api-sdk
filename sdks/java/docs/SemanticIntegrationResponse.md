

# SemanticIntegrationResponse

Response object for a semantic integration.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier of the semantic integration. |  [optional] |
|**name** | **String** | Name of the semantic integration. |  [optional] |
|**modelId** | **String** | Model GUID generated for this integration. |  [optional] |
|**modelName** | **String** | Model name generated for this integration. |  [optional] |
|**conversionType** | [**ConversionTypeEnum**](#ConversionTypeEnum) | How the semantic view was imported for this integration: &#x60;CONVERT&#x60; or &#x60;DIRECT_QUERY&#x60;.    Version: 27.3.0.cl or later  |  [optional] |
|**semanticReport** | [**SemanticIntegrationReport**](SemanticIntegrationReport.md) |  |  [optional] |



## Enum: ConversionTypeEnum

| Name | Value |
|---- | -----|
| CONVERT | &quot;CONVERT&quot; |
| DIRECT_QUERY | &quot;DIRECT_QUERY&quot; |


## Implemented Interfaces

* Serializable


