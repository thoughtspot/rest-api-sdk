

# ResponseRunSchedules

Result of a run schedules request.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**acceptedSchedules** | [**List&lt;ResponseRunSchedulesAccepted&gt;**](ResponseRunSchedulesAccepted.md) | Schedules for which a run was queued. Each run appears in its schedule&#39;s run history. |  |
|**rejectedSchedules** | [**List&lt;ResponseRunSchedulesRejected&gt;**](ResponseRunSchedulesRejected.md) | Schedules for which no run was queued, with the reason. |  |


## Implemented Interfaces

* Serializable


