

# WebhookLiveboardScheduleData

Details of a scheduled Liveboard run, sent in the `data` field of the event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**scheduleDetails** | [**WebhookLiveboardScheduleDetails**](WebhookLiveboardScheduleDetails.md) | Schedule that ran and the settings of this run. |  |
|**recipients** | [**List&lt;WebhookLiveboardScheduleRecipient&gt;**](WebhookLiveboardScheduleRecipient.md) | Recipients this event is for. |  |
|**aiHighlights** | **String** | AI-generated highlights of the Liveboard, when AI highlights are enabled for the schedule. Otherwise an empty string. |  |
|**msgUniqueId** | **String** | Unique identifier of the message, for tracing and de-duplicating deliveries. |  |
|**channelID** | **String** | Identifier of the webhook configuration that received the event. |  |
|**channelType** | **String** | Delivery channel. Always &#x60;webhook&#x60;. |  |
|**communicationType** | **String** | Internal notification type. Always &#x60;LiveboardSchedules&#x60; for this event. |  |
|**viewInfo** | [**WebhookLiveboardScheduleViewInfo**](WebhookLiveboardScheduleViewInfo.md) | Personalized view the schedule runs on. Usually not sent here; read &#x60;scheduleDetails.viewInfo&#x60; instead, which is always present. |  [optional] |


## Implemented Interfaces

* Serializable


