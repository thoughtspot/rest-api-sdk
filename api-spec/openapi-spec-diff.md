# API Changelog - app_ib_dev vs. 27.1.0.cl


## API Changes

### POST /api/rest/2.0/ai/context/export
- :warning: api path removed without deprecation


### POST /api/rest/2.0/ai/context/import
- :warning: api path removed without deprecation


### POST /api/rest/2.0/ai/memory/export
-  endpoint deprecated


### POST /api/rest/2.0/ai/memory/import
-  endpoint deprecated


### POST /api/rest/2.0/ai/ontology/export
-  endpoint added


### POST /api/rest/2.0/ai/ontology/import
-  endpoint added


### POST /api/rest/2.0/auth/token/custom
- :warning: removed the enum value `FILTER_RULES` of the request property `reset_option/items/`
-  added the new `ALL` enum value to the request property `reset_option/items/`
-  added the new `VARIABLE_VALUES` enum value to the request property `reset_option/items/`


### POST /api/rest/2.0/auth/token/object
-  endpoint deprecated


### POST /api/rest/2.0/connection-configurations/create
- :warning: added the new `DORIS` enum value to the `data_warehouse_type` response property for the response status `200`
- :warning: added the new `SPOTTER` enum value to the `policy_processes/items/` response property for the response status `200`
-  added the new `SPOTTER` enum value to the request property `policy_processes/items/`


### POST /api/rest/2.0/connection-configurations/search
- :warning: added the new `DORIS` enum value to the `items/data_warehouse_type` response property for the response status `200`
- :warning: added the new `SPOTTER` enum value to the `items/policy_processes/items/` response property for the response status `200`


### POST /api/rest/2.0/connection-configurations/{configuration_identifier}/update
-  added the new `OAUTH_WITH_PEZ` enum value to the request property `authentication_type`
-  added the new `SPOTTER` enum value to the request property `policy_processes/items/`


### POST /api/rest/2.0/connection/create
- :warning: added the new `DORIS` enum value to the `data_warehouse_type` response property for the response status `200`
-  added the new `DORIS` enum value to the request property `data_warehouse_type`


### POST /api/rest/2.0/connection/search
- :warning: added the new `DORIS` enum value to the `items/data_warehouse_type` response property for the response status `200`
-  added the new `DORIS` enum value to the request property `data_warehouse_types/items/`


### POST /api/rest/2.0/customization/links/search
- :warning: added the new `DATA_APP_SHARE_URL` enum value to the `items/templates/items/type` response property for the response status `200`


### POST /api/rest/2.0/customization/links/update
-  added the new `DATA_APP_SHARE_URL` enum value to the request property `templates/items/type`


### POST /api/rest/2.0/metadata/headers/update
-  added the new `VISUALIZATION` enum value to the request property `headers_update/items/type`


### POST /api/rest/2.0/metadata/update-obj-id
-  added the new `VISUALIZATION` enum value to the request property `metadata/items/type`


### POST /api/rest/2.0/schedules/run
-  endpoint added


### POST /api/rest/2.0/schedules/search
-  added the new optional request property `run_filter`


### POST /api/rest/2.0/security/metadata/publish
-  added the non-success response with the status `409`


### POST /api/rest/2.0/version-control/commit
-  added the new optional request property `broken_reference_policy`
-  added the new `LOGICAL_TABLE` enum value to the request property `objects/items/type`


### POST /api/rest/2.0/version-control/runs/search
-  added the optional property `runs/items/broken_references` to the response with the `200` status




## Components
-  removed the schema `ContextExportSummary`
-  removed the schema `ContextImportSummary`
-  removed the schema `ContextScope`
-  removed the schema `ExportContextRequest`
-  removed the schema `ExportContextResponse`
-  removed the schema `ImportContextRequest`
-  removed the schema `ImportContextResponse`




