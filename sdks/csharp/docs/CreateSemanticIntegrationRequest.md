# ThoughtSpot.RestApi.Sdk.Model.CreateSemanticIntegrationRequest

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ConnectionIdentifier** | **string** | ID or name of the CDW connection. | 
**Name** | **string** | Name of the semantic integration. Must be unique. | 
**DatabaseName** | **string** | Database name in the CDW. | 
**SchemaName** | **string** | Schema name in the CDW. | 
**SemanticViewName** | **string** | Semantic view name in the CDW. | 
**Type** | **string** | CDW connector type. | 
**Description** | **string** | Optional description of the semantic integration. | [optional] 
**ConversionType** | **string** | How the semantic view is imported. &#x60;CONVERT&#x60; creates a model based on the semantic view after importing its underlying data, and queries use standard SQL. &#x60;DIRECT_QUERY&#x60; creates a model based on the semantic view without importing its underlying data, and queries use semantic SQL. Defaults to &#x60;CONVERT&#x60;.    Version: 27.3.0.cl or later  | [optional] [default to ConversionTypeEnum.CONVERT]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

