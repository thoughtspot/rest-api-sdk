

# VersionControlBrokenReferenceIssue

One file the commit would leave referring to a removed column or a missing table.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**kind** | [**KindEnum**](#KindEnum) | What is broken. |  |
|**objId** | **String** | Object ID of the file&#39;s object. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Type of the file&#39;s object. |  [optional] |
|**fileName** | **String** | Repository path of the file. |  |
|**inCommit** | **Boolean** | True when the file is part of this commit. |  |
|**referencedObject** | [**VersionControlBrokenReferenceTarget**](VersionControlBrokenReferenceTarget.md) |  |  |
|**missingNames** | **List&lt;String&gt;** | Column names the commit renames or removes that the file still uses. STALE_DEPENDENT only, and absent when the referenced object is deleted. |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| STALE_DEPENDENT | &quot;STALE_DEPENDENT&quot; |
| MISSING_JOIN_TARGET | &quot;MISSING_JOIN_TARGET&quot; |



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


