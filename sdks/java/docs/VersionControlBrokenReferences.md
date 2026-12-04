

# VersionControlBrokenReferences

What a commit's broken-reference check found. It compares the Models and tables the commit changes or deletes with the files already on the branch, through the column uses recorded when each file was committed.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**policy** | [**PolicyEnum**](#PolicyEnum) | The policy the run used. |  |
|**status** | [**StatusEnum**](#StatusEnum) | Outcome of the check. |  |
|**message** | **String** | A summary, or why the check did not run. |  |
|**uncheckedCount** | **Integer** | How many files on the branch could use what the commit changes but were not checked, having no recorded column uses: committed before the check existed, from an older cluster, or edited by hand. Committing them records them. |  |
|**issueCount** | **Integer** | How many issues the check found in all, including any beyond the 100 in issues. |  |
|**issues** | [**List&lt;VersionControlBrokenReferenceIssue&gt;**](VersionControlBrokenReferenceIssue.md) | The files the commit would leave broken, sorted by file name: at most 100. issue_count holds the total. |  [optional] |



## Enum: PolicyEnum

| Name | Value |
|---- | -----|
| WARN | &quot;WARN&quot; |
| FAIL | &quot;FAIL&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NO_ISSUES_FOUND | &quot;NO_ISSUES_FOUND&quot; |
| ISSUES_FOUND | &quot;ISSUES_FOUND&quot; |
| NOT_CHECKED | &quot;NOT_CHECKED&quot; |


## Implemented Interfaces

* Serializable


