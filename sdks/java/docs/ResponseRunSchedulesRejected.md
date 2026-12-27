

# ResponseRunSchedulesRejected

Schedule for which no run was queued.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**scheduleIdentifier** | **String** | Schedule identifier as given in the request. |  |
|**scheduleId** | **String** | GUID of the schedule. Returned only with reason RUN_FAILED, for a schedule you can run whose run could not be queued. |  [optional] |
|**reason** | [**ReasonEnum**](#ReasonEnum) | Reason the run was not queued. |  |
|**message** | **String** | Details of the reason. |  [optional] |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| SCHEDULE_NOT_FOUND | &quot;SCHEDULE_NOT_FOUND&quot; |
| AMBIGUOUS_NAME | &quot;AMBIGUOUS_NAME&quot; |
| ACCESS_DENIED | &quot;ACCESS_DENIED&quot; |
| RUN_FAILED | &quot;RUN_FAILED&quot; |
| LIMIT_EXCEEDED | &quot;LIMIT_EXCEEDED&quot; |


## Implemented Interfaces

* Serializable


