

# WebhookEventActor

Who or what triggered a webhook event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**actorType** | [**ActorTypeEnum**](#ActorTypeEnum) | Type of actor. &#x60;SYSTEM&#x60; for events that ThoughtSpot triggers, such as schedules. |  |
|**id** | **String** | Identifier of the actor. Not sent for &#x60;SYSTEM&#x60; events. |  [optional] |
|**name** | **String** | Name of the actor. Not sent for &#x60;SYSTEM&#x60; events. |  [optional] |
|**email** | **String** | Email address of the actor. Not sent for &#x60;SYSTEM&#x60; events. |  [optional] |



## Enum: ActorTypeEnum

| Name | Value |
|---- | -----|
| SYSTEM | &quot;SYSTEM&quot; |


## Implemented Interfaces

* Serializable


