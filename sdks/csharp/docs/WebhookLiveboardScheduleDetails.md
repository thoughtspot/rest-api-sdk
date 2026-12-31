# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleDetails
Schedule that ran and the settings of this run. Every field is always sent; text fields that have no value are empty strings.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ScheduleId** | **string** | GUID of the schedule. | 
**Name** | **string** | Name of the schedule. | 
**Description** | **string** | Description of the schedule, or an empty string. | 
**AuthorId** | **string** | GUID of the user who created the schedule. | 
**CreationTime** | **string** | When the schedule was created, as an RFC 3339 string in UTC. Empty when not known. | 
**RunId** | **string** | Identifier of this run of the schedule. | 
**FileFormat** | **string** | Format of the exported files as set on the schedule, such as &#x60;pdf&#x60;, &#x60;csv&#x60; or &#x60;xlsx&#x60;. | 
**Status** | **string** | Status of the schedule. Currently always &#x60;SCHEDULED&#x60;. | 
**UserIds** | **List&lt;string&gt;** | GUIDs of the users the schedule sends to. | 
**GroupIds** | **List&lt;string&gt;** | GUIDs of the groups the schedule sends to. | 
**EmailIds** | **List&lt;string&gt;** | Email addresses added to the schedule as recipients. | 
**ExportRequest** | [**WebhookLiveboardScheduleExportRequest**](WebhookLiveboardScheduleExportRequest.md) | Export settings used to produce the files, or &#x60;null&#x60; when not available. | 
**ViewInfo** | [**WebhookLiveboardScheduleViewInfo**](WebhookLiveboardScheduleViewInfo.md) | Personalized view the schedule runs on, or &#x60;null&#x60; for the default view. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

