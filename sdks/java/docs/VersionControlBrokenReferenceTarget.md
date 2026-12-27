

# VersionControlBrokenReferenceTarget

The object a broken reference points at: the Model or table the commit changes or deletes, or the missing join destination.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**objId** | **String** | Object ID of the object. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Type of the object. |  [optional] |
|**name** | **String** | Name of the object. |  [optional] |
|**fileName** | **String** | Repository path of the object&#39;s file. Absent for a missing join destination. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| LIVEBOARD | &quot;LIVEBOARD&quot; |
| ANSWER | &quot;ANSWER&quot; |
| LOGICAL_TABLE | &quot;LOGICAL_TABLE&quot; |
| LOGICAL_COLUMN | &quot;LOGICAL_COLUMN&quot; |
| TEMPLATE_VARIABLE | &quot;TEMPLATE_VARIABLE&quot; |


## Implemented Interfaces

* Serializable


