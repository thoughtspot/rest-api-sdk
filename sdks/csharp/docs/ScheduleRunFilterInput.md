# ThoughtSpot.RestApi.Sdk.Model.ScheduleRunFilterInput

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**StartTimeFrom** | **Object** | Only schedules with a run that started at or after this time, in milliseconds since epoch. | [optional] 
**StartTimeTo** | **Object** | Only schedules with a run that started before this time, in milliseconds since epoch. Must be later than start_time_from; otherwise the request fails with a 400 error. | [optional] 
**Condition** | **List&lt;ScheduleRunFilterInput.ConditionEnum&gt;** | HAS_FAILED_RUNS: only schedules with at least one failed run, including runs that hit their deadline. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

