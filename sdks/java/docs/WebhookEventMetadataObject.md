

# WebhookEventMetadataObject

ThoughtSpot object that a webhook event is about.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**objectType** | [**ObjectTypeEnum**](#ObjectTypeEnum) | Type of the object. Always &#x60;LIVEBOARD&#x60; for Liveboard schedule events. |  |
|**id** | **String** | GUID of the object. Omitted when ThoughtSpot cannot determine it. |  [optional] |
|**name** | **String** | Name of the object as shown in the notification. |  |
|**url** | **String** | Link to the object in ThoughtSpot. |  |



## Enum: ObjectTypeEnum

| Name | Value |
|---- | -----|
| LIVEBOARD | &quot;LIVEBOARD&quot; |


## Implemented Interfaces

* Serializable


