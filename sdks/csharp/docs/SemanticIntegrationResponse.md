# ThoughtSpot.RestApi.Sdk.Model.SemanticIntegrationResponse
Response object for a semantic integration.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Id** | **string** | Unique identifier of the semantic integration. | [optional] 
**Name** | **string** | Name of the semantic integration. | [optional] 
**ModelId** | **string** | Model GUID generated for this integration. | [optional] 
**ModelName** | **string** | Model name generated for this integration. | [optional] 
**ConversionType** | **string** | How the semantic view was imported for this integration: &#x60;CONVERT&#x60; or &#x60;DIRECT_QUERY&#x60;.    Version: 27.3.0.cl or later  | [optional] 
**SemanticReport** | [**SemanticIntegrationReport**](SemanticIntegrationReport.md) |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

