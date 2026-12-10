# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleData
Details of a scheduled Liveboard run, sent in the `data` field of the event.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ScheduleDetails** | [**WebhookLiveboardScheduleDetails**](WebhookLiveboardScheduleDetails.md) | Schedule that ran and the settings of this run. | 
**Recipients** | [**List&lt;WebhookLiveboardScheduleRecipient&gt;**](WebhookLiveboardScheduleRecipient.md) | Recipients this event is for. | 
**AiHighlights** | **string** | AI-generated highlights of the Liveboard, when AI highlights are enabled for the schedule. Otherwise an empty string. | 
**MsgUniqueId** | **string** | Unique identifier of the message, for tracing and de-duplicating deliveries. | 
**ChannelID** | **string** | Identifier of the webhook configuration that received the event. | 
**ChannelType** | **string** | Delivery channel. Always &#x60;webhook&#x60;. | 
**CommunicationType** | **string** | Internal notification type. Always &#x60;LiveboardSchedules&#x60; for this event. | 
**ViewInfo** | [**WebhookLiveboardScheduleViewInfo**](WebhookLiveboardScheduleViewInfo.md) | Personalized view the schedule runs on. Usually not sent here; read &#x60;scheduleDetails.viewInfo&#x60; instead, which is always present. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

