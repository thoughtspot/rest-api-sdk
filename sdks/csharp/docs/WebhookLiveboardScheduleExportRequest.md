# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleExportRequest
Export settings of the schedule. Only the top-level fields are typed: the nested parameter objects follow ThoughtSpot export options and can gain fields between releases.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ObjectType** | **string** | Type of object exported. &#x60;LIVEBOARD&#x60; for Liveboard schedules. | [optional] 
**RequestType** | **string** | Type of export request. &#x60;SCHEDULE&#x60; for scheduled exports. | [optional] 
**OutputType** | **string** | Format of the exported files, such as &#x60;PDF&#x60;, &#x60;CSV&#x60; or &#x60;XLSX&#x60;. More values may be added as ThoughtSpot supports more export formats. | [optional] 
**PdfParams** | **Object** | PDF options, such as &#x60;orientation&#x60; and &#x60;page_size&#x60;. Sent for PDF exports. | [optional] 
**LiveboardParams** | **Object** | Liveboard options, such as &#x60;layout_type&#x60;, &#x60;liveboard_viz_selection&#x60; and &#x60;print_document_params&#x60;. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

