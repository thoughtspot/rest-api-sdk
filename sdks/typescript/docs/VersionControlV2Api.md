# ThoughtSpotRestApiSdk.VersionControlV2Api

All URIs are relative to *CLUSTER_URL*

Method | HTTP request | Description
------------- | ------------- | -------------
[**createCommit**](VersionControlV2Api.md#createCommit) | **POST** /api/rest/2.0/version-control/commit | 
[**createVersionControlConfig**](VersionControlV2Api.md#createVersionControlConfig) | **POST** /api/rest/2.0/version-control/config/create | 
[**deleteVersionControlConfig**](VersionControlV2Api.md#deleteVersionControlConfig) | **POST** /api/rest/2.0/version-control/config/delete | 
[**deployRevision**](VersionControlV2Api.md#deployRevision) | **POST** /api/rest/2.0/version-control/deploy | 
[**promoteBranch**](VersionControlV2Api.md#promoteBranch) | **POST** /api/rest/2.0/version-control/branch/promote | 
[**restoreRevision**](VersionControlV2Api.md#restoreRevision) | **POST** /api/rest/2.0/version-control/commit/restore | 
[**searchVersionControlConfigs**](VersionControlV2Api.md#searchVersionControlConfigs) | **POST** /api/rest/2.0/version-control/config/search | 
[**searchVersionControlRuns**](VersionControlV2Api.md#searchVersionControlRuns) | **POST** /api/rest/2.0/version-control/runs/search | 
[**updateVersionControlConfig**](VersionControlV2Api.md#updateVersionControlConfig) | **POST** /api/rest/2.0/version-control/config/update | 


# **createCommit**
> VersionControlCommitResponse createCommit(createCommitRequest)

 Version: 26.12.0.cl or later   Starts a versioning run that exports the named objects, such as Liveboards, Answers and Models, and commits them to the branch your Org versions to. Name each object by GUID, object ID, or name with its type; it is resolved in your Org and committed by its cross-Org object ID, so object IDs must be enabled on the cluster. A table, Model, view or SQL view is named with the type `LOGICAL_TABLE` and committed to a file named by its own type, such as `model/<object ID>.model.tml`. An object named more than once is committed once. The run is asynchronous: the response is an admission receipt carrying a `run_id`, and nothing is committed or pushed before it returns.  When your Org\'s `write_mode` is `PULL_REQUEST`, the run commits to a pull request into that branch instead of pushing to the branch. Commits from your Org share one open pull request: each run adds to it until it is merged or closed. The run\'s `pull_request` in run search links to it.  The run also checks the files already on the branch. If this commit renames or removes a column, or deletes a Model or table, that other files on the branch still use, or adds a join, in a table, Model, view or SQL view, to a table that is neither on the branch nor in the commit, `broken_reference_policy` decides what happens: `WARN`, the default, pushes the commit, and `FAIL` fails the run, not the request, so nothing is committed or pushed. Either way the run\'s `broken_references` in run search names those files, to commit along with this one: it lists at most 100 issues, and `issue_count` holds the total. A file committed before this check existed, from an older cluster, or edited by hand has no record of the columns it uses, so it is counted in `unchecked_count` rather than checked until it is committed again.  A refused commit shows in run search as a `FAILED` run with no `revision`, whose `message` is the refusal, starting with \"Not committed:\". Every object the commit would have written is `FAILED` with that message, while an object that had already failed export or was skipped keeps its own outcome, and `broken_references` has `policy` `FAIL` and `status` `ISSUES_FOUND`. `FAIL` refuses only what the check finds: a check that does not finish (`NOT_CHECKED`) lets the commit through, and files counted in `unchecked_count` are not checked.  Admission is all or nothing, so a 4xx means nothing was admitted and the request is safe to correct and retry. Read the per-object outcomes from the run search endpoint using the returned `run_id`.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, CreateCommitRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.createCommit(
  // CreateCommitRequest
  {
    objects: [
      {
        identifier: "identifier_example",
        type: "LIVEBOARD",
      },
    ],
    commit_message: "commit_message_example",
    prune_deleted_object_files: false,
    broken_reference_policy: "WARN",
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **createCommitRequest** | **CreateCommitRequest**|  |


### Return type

**VersionControlCommitResponse**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The request was admitted and the versioning run has started. The body is a receipt, not a result: nothing is committed or pushed yet. |  -  |
**400** | Invalid request, and nothing was admitted. Covers a malformed body, object ids not enabled, an object that does not resolve or has no object id, a name given without its type, a type that does not match the object, a LOGICAL_TABLE that is not a table, Model, view or SQL view, a paused repository, an org whose disabled_operations holds COMMIT, and a broken_reference_policy other than WARN or FAIL. error.message names the reason. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**404** | The caller\&#39;s org has no version control configuration. |  -  |
**409** | Conflict. A name matches more than one object of the given type; name the object by GUID or object id instead. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **createVersionControlConfig**
> VersionControlConfig createVersionControlConfig(createVersionControlConfigRequest)

 Version: 26.12.0.cl or later   Configures version control for your Org, connecting it to a Git repository and the branch that versioning runs commit to.  Use this once per Org before any commit, deploy or restore. To stop versioning without discarding the settings, send `disabled_operations` on the update endpoint instead of deleting the configuration.  If the branch takes changes only through pull requests, set `write_mode` to `PULL_REQUEST`. Commits and promotions then go to a separate branch and a pull request, which people review and merge in the provider. The token also needs permission to read and write pull requests.  The token must be able to write the way `write_mode` says: push to the branch for `DIRECT_TO_BRANCH`, the default, or open pull requests for `PULL_REQUEST`.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, CreateVersionControlConfigRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.createVersionControlConfig(
  // CreateVersionControlConfigRequest
  {
    provider: "GITHUB",
    repository_url: "repository_url_example",
    commit_branch: "commit_branch_example",
    root_dir: "root_dir_example",
    credential: null,
    disabled_operations: [
      "COMMIT",
    ],
    write_mode: "DIRECT_TO_BRANCH",
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **createVersionControlConfigRequest** | **CreateVersionControlConfigRequest**|  |


### Return type

**VersionControlConfig**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The stored configuration. |  -  |
**400** | Invalid request. Also returned when write_mode is sent and the token cannot write that way. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**409** | Conflict. The org is already configured, another org already commits to this repository and branch, or the org is still served by the legacy Callosum VCS surface. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **deleteVersionControlConfig**
> void deleteVersionControlConfig()

 Version: 26.12.0.cl or later   Revokes version control for your Org. The configuration is deleted, the stored credential is destroyed, and any versioning run in flight for the Org fails.  Use this to disconnect an Org from its repository for good. To stop versioning but keep the settings and credential, set `disabled_operations` on the update endpoint instead.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, DeleteVersionControlConfigRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.deleteVersionControlConfig().then((data:any) => {
  console.log('API called successfully. Returned data: ' + JSON.stringify(data));
}).catch((error:any) => console.error(error));


```


### Parameters
This endpoint does not need any parameter.


### Return type

**void**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**204** | Successfully revoked version control for the Org. |  -  |
**400** | Operation failed |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**500** | Operation failed |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **deployRevision**
> VersionControlDeployResponse deployRevision(deployRevisionRequest)

 Version: 26.12.0.cl or later   Starts a run that imports repository content from the branch your Org versions to into the Org itself. The run is asynchronous: the response is an admission receipt carrying a `run_id` and the pinned revision.  Use this to publish changes to the Org, for example after you promote them from development to production.  If your Org has an open pull request, the deploy still runs. The run\'s `message` in run search warns that it may replace edits that are waiting there. To keep those edits, merge the pull request before you deploy. If that pull request holds a restore, the deploy is refused instead, until you merge or close the pull request. `VALIDATE_ONLY` still runs.  When your Org\'s `write_mode` is `PULL_REQUEST`, a `target_revision` that is only a commit inside a pull request is refused.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, DeployRevisionRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.deployRevision(
  // DeployRevisionRequest
  {
    target_revision: "target_revision_example",
    deploy_type: "DELTA",
    deploy_policy: "ALL_OR_NONE",
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **deployRevisionRequest** | **DeployRevisionRequest**|  |


### Return type

**VersionControlDeployResponse**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The request was admitted and the deploy run has started. The body is a receipt, not a result: nothing is imported yet. |  -  |
**400** | Invalid request, and nothing was admitted. Covers a malformed body, an unknown, ambiguous or unreachable target_revision, a paused repository, and an org whose disabled_operations holds DEPLOY. When the org\&#39;s write_mode is PULL_REQUEST, it also covers a target_revision that is only a commit inside a pull request. Unless deploy_policy is VALIDATE_ONLY, it also covers an org whose open pull request holds a restore. error.message names the reason. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**404** | The caller\&#39;s org has no version control configuration. |  -  |
**409** | Conflict. Another deploy, restore or versioning run is already in flight for the caller\&#39;s org. Nothing was started; retry once it finishes. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **promoteBranch**
> VersionControlPromotionResponse promoteBranch(promoteBranchRequest)

 Version: 26.12.0.cl or later   Merges content from another Org\'s branch, or from a branch named directly, into the branch your Org versions to, and pushes the result. This is a repository-only operation: no Org\'s live content changes until a deploy.  Use this to move changes from development to production: promote them into the production Org\'s branch, then deploy them.  `dry_run` defaults to true, so a request that omits it reports what would change and writes nothing. Name the source by Org or by branch; a branch must be the one some Org in your repository versions to, and the source Org must use the same repository as yours. Promoting from any Org other than your own also requires tenant administration privilege, or `ADMINISTRATION` privilege in the source Org.  When your Org\'s `write_mode` is `PULL_REQUEST`, the result goes to a pull request into that branch instead, one for each source and target. The response then has `pull_request` and no `revision_details`, since the branch has not moved. Promoting again updates the pull request. If someone else pushed to its branch, the promotion is refused rather than discard their commits. `FAST_FORWARD` is refused in this mode.  If the source Org has an open pull request of its own, its changes are not on the source branch yet, so they are not promoted. `message` says so, with a link to that pull request, on a dry run too. When the promotion itself goes to a pull request, `pull_request.message` warns you as well.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, PromoteBranchRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.promoteBranch(
  // PromoteBranchRequest
  {
    source: null,
    strategy: null,
    commit_message: "commit_message_example",
    dry_run: true,
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **promoteBranchRequest** | **PromoteBranchRequest**|  |


### Return type

**VersionControlPromotionResponse**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The promotion was carried out, or with dry_run true would have been. Conflicting content appears here only when conflict_policy resolved it. When the org\&#39;s write_mode is PULL_REQUEST, this means that the pull request is up to date, not that the branch has moved. |  -  |
**400** | The promotion could not be carried out, and nothing was written. Covers a source that names both or neither of an org and a branch, a cherry-pick with no source_revision, a source org that versions to a different repository, a source_branch that no org in the caller\&#39;s repository versions to, an unknown branch or commit, content that conflicts while conflict_policy is FAIL_REQUEST, which is equally a 400 on a dry run because the real promotion could not have completed either, branches with unrelated histories, and a target branch the provider protects. When the org\&#39;s write_mode is PULL_REQUEST, it also covers FAST_FORWARD, and a pull request branch that someone else pushed to. error.message names the reason. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. Also returned when the caller is neither a tenant administrator nor an administrator of the source org. |  -  |
**404** | An org involved has no version control configuration: the caller\&#39;s org, which then has no branch to promote into, or the org named by source.org_identifier, which then has none to promote from. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **restoreRevision**
> VersionControlRestoreResponse restoreRevision(restoreRevisionRequest)

 Version: 26.12.0.cl or later   Starts a run that restores the objects an earlier revision changed, in your Org and on the branch it versions to. The revision must be reachable from the configured branch and must not be its head. The run is asynchronous and returns an admission receipt carrying a `run_id`.  Use this to bring back an earlier version of specific objects, for example to undo a bad change to a Liveboard. Choose the revision that committed the version you want.  Only the objects that the target revision itself added or modified are restored, to their content at that revision. Edits made to those objects in your Org since then are overwritten, and an object deleted since then is created again.  This is not a rollback of the whole Org or branch. Objects changed only by other revisions keep their current content, objects added after the target revision stay in your Org and on the branch, and nothing is deleted.  If the branch already holds the restored content, the run succeeds without creating a commit.  If your Org\'s `write_mode` is `PULL_REQUEST`, or it still has an open pull request, the Org is restored first and the restore commit then goes to that pull request, or to a new one. `SUCCESS` then means the commit is on the pull request, not on the branch yet. Until the pull request is merged or closed, a deploy that would apply anything is refused, because it could undo the restore. If the restore commit fails, the run\'s `message` says how to recover. While a pull request is open, the head of the branch can be restored too.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, RestoreRevisionRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.restoreRevision(
  // RestoreRevisionRequest
  {
    target_revision: "target_revision_example",
    restore_policy: "ALL_OR_NONE",
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **restoreRevisionRequest** | **RestoreRevisionRequest**|  |


### Return type

**VersionControlRestoreResponse**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The request was admitted and the restore run has started. The body is a receipt, not a result: nothing is committed or imported yet. |  -  |
**400** | Invalid request, and nothing was admitted. Covers a malformed body, a target_revision that is unknown, ambiguous, unreachable from the branch or is its head, a paused repository, and an org whose disabled_operations holds COMMIT or DEPLOY. error.message names the reason. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**404** | The caller\&#39;s org has no version control configuration. |  -  |
**409** | Conflict. Another restore, deploy or versioning run is already in flight for the caller\&#39;s org. Nothing was started; retry once it finishes. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **searchVersionControlConfigs**
> VersionControlConfigList searchVersionControlConfigs()

 Version: 26.12.0.cl or later   Returns your Org\'s version control configuration, or an empty list when the Org is not configured. The stored credential is never included; only its type and username are reported.  Use this to confirm which repository and branch an Org versions to before starting a run. The response is a list because the scope will widen to several Orgs in a later release.  `write_mode` says whether the Org\'s commits go straight to its branch or through pull requests.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, SearchVersionControlConfigsRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.searchVersionControlConfigs().then((data:any) => {
  console.log('API called successfully. Returned data: ' + JSON.stringify(data));
}).catch((error:any) => console.error(error));


```


### Parameters
This endpoint does not need any parameter.


### Return type

**VersionControlConfigList**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Zero or one configuration. |  -  |
**400** | Invalid request. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **searchVersionControlRuns**
> VersionControlRunList searchVersionControlRuns(searchVersionControlRunsRequest)

 Version: 26.12.0.cl or later   Returns the commit, deploy and restore runs for your Org, newest first, each with its current state and its per-object outcomes. This is the only place per-object results are reported: a commit, deploy or restore receipt carries only a `run_id`.  Use this to follow a run to completion, to explain a `PARTIAL_SUCCESS`, or to read an Org\'s commit history by filtering on `run_type` `COMMIT`. Filters combine with AND. Filter by object using object IDs; a deleted object can still be named, so its history stays searchable. Page through the results with `record_offset` and `record_size`, which accepts between 1 and 100 runs.  A commit run that checked the branch for broken references also carries `broken_references`: the policy it used, whether the check found any issues, and the files the commit would leave referring to removed columns or missing tables: at most 100 issues, with `issue_count` holding the total. A commit that `broken_reference_policy` `FAIL` refused ends `FAILED` with no `revision`, and its `message` is the refusal, starting with \"Not committed:\".  A commit or restore run whose commit went to a pull request carries `pull_request`. `SUCCESS` then means the commit is on the pull request, not on the branch yet, and `revision` is absent until the pull request is merged. It is then the run\'s own commit if the branch holds it, or else the commit that brought the pull request in.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, SearchVersionControlRunsRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.searchVersionControlRuns(
  // SearchVersionControlRunsRequest
  {
    run_identifiers: [
      "run_identifiers_example",
    ],
    run_type: "COMMIT",
    objects: [
      {
        identifier: "identifier_example",
        type: "LIVEBOARD",
      },
    ],
    record_offset: 0,
    record_size: 10,
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **searchVersionControlRunsRequest** | **SearchVersionControlRunsRequest**|  |


### Return type

**VersionControlRunList**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | The runs\&#39; current outcomes. A run identifier that does not exist in the caller\&#39;s org is left out, not reported as an error. |  -  |
**400** | Invalid request. Covers a malformed body, a run identifier that is not a UUID, more than 100 run_identifiers, more than 50 objects, an object identifier that is not a well-formed object id, an object type other than LIVEBOARD, ANSWER, LOGICAL_TABLE, LOGICAL_COLUMN or TEMPLATE_VARIABLE, an unknown run_type, and a record_offset or record_size out of range. |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**500** | Unexpected error |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

# **updateVersionControlConfig**
> void updateVersionControlConfig(updateVersionControlConfigRequest)

 Version: 26.12.0.cl or later   Changes your Org\'s version control configuration. Every field is optional and an omitted field keeps its stored value, so nothing is reset by leaving it out.  Use this to rotate a credential, move to a different branch, or turn individual operations off through `disabled_operations`. Changing the provider, repository, branch, directory or credential fails any versioning run already in flight.  When you send `write_mode`, the token must be able to write that way: push to the branch for `DIRECT_TO_BRANCH`, or open pull requests for `PULL_REQUEST`. The same applies when an Org whose `write_mode` is `PULL_REQUEST` gets a new token, repository or branch.  Changing `write_mode` also fails any versioning run already in flight. If a pull request is in progress, it keeps taking new changes, and the new mode applies once it is merged or closed.  Changing the repository, branch or directory also means that your Org\'s open pull requests are no longer followed, and their runs never get a `revision`. Merge or close them first, and wait until run search shows it.  Requires `ADMINISTRATION` (**Can administer ThoughtSpot**) privilege.      

### Example


```typescript
import { createBearerAuthenticationConfig, VersionControlV2Api, UpdateVersionControlConfigRequest } from '@thoughtspot/rest-api-sdk';

const configuration = createBearerAuthenticationConfig("CLUSTER_SERVER_URL", {
    username: "YOUR_USERNAME",
    password: "YOUR_PASSWORD",
});
const apiInstance = new VersionControlV2Api(configuration);

apiInstance.updateVersionControlConfig(
  // UpdateVersionControlConfigRequest
  {
    provider: "GITHUB",
    repository_url: "repository_url_example",
    commit_branch: "commit_branch_example",
    root_dir: "root_dir_example",
    credential: null,
    disabled_operations: [
      "COMMIT",
    ],
    write_mode: "DIRECT_TO_BRANCH",
  } 
).then((data:any) => {
  console.log('API called successfully. Returned data: ' + data);
}).catch((error:any) => console.error(error));


```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **updateVersionControlConfigRequest** | **UpdateVersionControlConfigRequest**|  |


### Return type

**void**

### Authorization

[orgSelector](README.md#orgSelector), [bearerAuth](README.md#bearerAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
**204** | Successfully updated the version control configuration for the Org. |  -  |
**400** | Operation failed |  -  |
**401** | Unauthorized access. |  -  |
**403** | Forbidden access. |  -  |
**500** | Operation failed |  -  |

[[Back to top]](#) [[Back to API list]](README.md#documentation-for-api-endpoints) [[Back to Model list]](README.md#documentation-for-models) [[Back to README]](README.md)

