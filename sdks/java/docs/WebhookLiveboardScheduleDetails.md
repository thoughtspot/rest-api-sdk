

# WebhookLiveboardScheduleDetails

Schedule that ran and the settings of this run. Every field is always sent; text fields that have no value are empty strings.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**scheduleId** | **String** | GUID of the schedule. |  |
|**name** | **String** | Name of the schedule. |  |
|**description** | **String** | Description of the schedule, or an empty string. |  |
|**authorId** | **String** | GUID of the user who created the schedule. |  |
|**creationTime** | **String** | When the schedule was created, as an RFC 3339 string in UTC. Empty when not known. |  |
|**runId** | **String** | Identifier of this run of the schedule. |  |
|**fileFormat** | **String** | Format of the exported files as set on the schedule, such as &#x60;pdf&#x60;, &#x60;csv&#x60; or &#x60;xlsx&#x60;. |  |
|**status** | **String** | Status of the schedule. Currently always &#x60;SCHEDULED&#x60;. |  |
|**userIds** | **List&lt;String&gt;** | GUIDs of the users the schedule sends to. |  |
|**groupIds** | **List&lt;String&gt;** | GUIDs of the groups the schedule sends to. |  |
|**emailIds** | **List&lt;String&gt;** | Email addresses added to the schedule as recipients. |  |
|**exportRequest** | [**WebhookLiveboardScheduleExportRequest**](WebhookLiveboardScheduleExportRequest.md) | Export settings used to produce the files, or &#x60;null&#x60; when not available. |  |
|**viewInfo** | [**WebhookLiveboardScheduleViewInfo**](WebhookLiveboardScheduleViewInfo.md) | Personalized view the schedule runs on, or &#x60;null&#x60; for the default view. |  |


## Implemented Interfaces

* Serializable


