# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleRecipient
Recipient of a scheduled Liveboard event.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Type** | **string** | Kind of recipient: &#x60;USER&#x60; for a ThoughtSpot user, &#x60;EXTERNAL_EMAIL&#x60; for an email address that is not a ThoughtSpot user. | 
**Id** | **string** | GUID of the ThoughtSpot user. Sent only when &#x60;type&#x60; is &#x60;USER&#x60;. | [optional] 
**Name** | **string** | Display name of the recipient. Sent only when known. | [optional] 
**Email** | **string** | Email address of the recipient. | 
**Locale** | **string** | Locale of the recipient, such as &#x60;en_US&#x60;. May be an empty string. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

