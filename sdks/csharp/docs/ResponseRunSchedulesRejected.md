# ThoughtSpot.RestApi.Sdk.Model.ResponseRunSchedulesRejected
Schedule for which no run was queued.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ScheduleIdentifier** | **string** | Schedule identifier as given in the request. | 
**ScheduleId** | **string** | GUID of the schedule. Returned only with reason RUN_FAILED, for a schedule you can run whose run could not be queued. | [optional] 
**Reason** | **string** | Reason the run was not queued. | 
**Message** | **string** | Details of the reason. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

