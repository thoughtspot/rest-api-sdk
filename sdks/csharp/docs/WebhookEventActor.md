# ThoughtSpot.RestApi.Sdk.Model.WebhookEventActor
Who or what triggered a webhook event.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ActorType** | **string** | Type of actor. &#x60;SYSTEM&#x60; for events that ThoughtSpot triggers, such as schedules. | 
**Id** | **string** | Identifier of the actor. Not sent for &#x60;SYSTEM&#x60; events. | [optional] 
**Name** | **string** | Name of the actor. Not sent for &#x60;SYSTEM&#x60; events. | [optional] 
**Email** | **string** | Email address of the actor. Not sent for &#x60;SYSTEM&#x60; events. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

