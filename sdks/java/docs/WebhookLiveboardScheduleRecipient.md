

# WebhookLiveboardScheduleRecipient

Recipient of a scheduled Liveboard event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | Kind of recipient: &#x60;USER&#x60; for a ThoughtSpot user, &#x60;EXTERNAL_EMAIL&#x60; for an email address that is not a ThoughtSpot user. |  |
|**id** | **String** | GUID of the ThoughtSpot user. Sent only when &#x60;type&#x60; is &#x60;USER&#x60;. |  [optional] |
|**name** | **String** | Display name of the recipient. Sent only when known. |  [optional] |
|**email** | **String** | Email address of the recipient. |  |
|**locale** | **String** | Locale of the recipient, such as &#x60;en_US&#x60;. May be an empty string. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| USER | &quot;USER&quot; |
| EXTERNAL_EMAIL | &quot;EXTERNAL_EMAIL&quot; |


## Implemented Interfaces

* Serializable


