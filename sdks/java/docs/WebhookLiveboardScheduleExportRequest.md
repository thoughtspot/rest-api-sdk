

# WebhookLiveboardScheduleExportRequest

Export settings of the schedule. Only the top-level fields are typed: the nested parameter objects follow ThoughtSpot export options and can gain fields between releases.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**objectType** | **String** | Type of object exported. &#x60;LIVEBOARD&#x60; for Liveboard schedules. |  [optional] |
|**requestType** | **String** | Type of export request. &#x60;SCHEDULE&#x60; for scheduled exports. |  [optional] |
|**outputType** | **String** | Format of the exported files, such as &#x60;PDF&#x60;, &#x60;CSV&#x60; or &#x60;XLSX&#x60;. More values may be added as ThoughtSpot supports more export formats. |  [optional] |
|**pdfParams** | **Object** | PDF options, such as &#x60;orientation&#x60; and &#x60;page_size&#x60;. Sent for PDF exports. |  [optional] |
|**liveboardParams** | **Object** | Liveboard options, such as &#x60;layout_type&#x60;, &#x60;liveboard_viz_selection&#x60; and &#x60;print_document_params&#x60;. |  [optional] |


## Implemented Interfaces

* Serializable


