

# ScheduleRunFilterInput


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**startTimeFrom** | **Object** | Only schedules with a run that started at or after this time, in milliseconds since epoch. |  [optional] |
|**startTimeTo** | **Object** | Only schedules with a run that started before this time, in milliseconds since epoch. Must be later than start_time_from; otherwise the request fails with a 400 error. |  [optional] |
|**condition** | [**List&lt;ConditionEnum&gt;**](#List&lt;ConditionEnum&gt;) | HAS_FAILED_RUNS: only schedules with at least one failed run, including runs that hit their deadline. |  [optional] |



## Enum: List&lt;ConditionEnum&gt;

| Name | Value |
|---- | -----|
| HAS_FAILED_RUNS | &quot;HAS_FAILED_RUNS&quot; |


## Implemented Interfaces

* Serializable


