

# CreateSemanticIntegrationRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**connectionIdentifier** | **String** | ID or name of the CDW connection. |  |
|**name** | **String** | Name of the semantic integration. Must be unique. |  |
|**databaseName** | **String** | Database name in the CDW. |  |
|**schemaName** | **String** | Schema name in the CDW. |  |
|**semanticViewName** | **String** | Semantic view name in the CDW. |  |
|**type** | [**TypeEnum**](#TypeEnum) | CDW connector type. |  |
|**description** | **String** | Optional description of the semantic integration. |  [optional] |
|**conversionType** | [**ConversionTypeEnum**](#ConversionTypeEnum) | How the semantic view is imported. &#x60;CONVERT&#x60; creates a model based on the semantic view after importing its underlying data, and queries use standard SQL. &#x60;DIRECT_QUERY&#x60; creates a model based on the semantic view without importing its underlying data, and queries use semantic SQL. Defaults to &#x60;CONVERT&#x60;.    Version: 27.3.0.cl or later  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| RDBMS_SNOWFLAKE | &quot;RDBMS_SNOWFLAKE&quot; |
| RDBMS_DATABRICKS | &quot;RDBMS_DATABRICKS&quot; |



## Enum: ConversionTypeEnum

| Name | Value |
|---- | -----|
| CONVERT | &quot;CONVERT&quot; |
| DIRECT_QUERY | &quot;DIRECT_QUERY&quot; |


## Implemented Interfaces

* Serializable


