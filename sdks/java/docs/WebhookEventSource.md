

# WebhookEventSource

ThoughtSpot instance and Org that sent a webhook event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**applicationName** | **String** | Name of the sending application. Always &#x60;ThoughtSpot&#x60;. |  |
|**applicationUrl** | **String** | URL of the ThoughtSpot instance. Omitted when it is not known. |  [optional] |
|**instanceId** | **String** | Identifier of the ThoughtSpot instance that sent the event. |  |
|**orgId** | **String** | Identifier of the Org the event belongs to. |  |


## Implemented Interfaces

* Serializable


