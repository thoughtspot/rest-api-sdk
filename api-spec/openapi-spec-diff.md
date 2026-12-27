# API Changelog - 26.12.0.cl vs. 26.11.0.cl


## API Changes

### POST /api/rest/2.0/ai/agent/conversation/create
-  added the new optional request property `additional_instructions`
-  added the new optional request property `spotter_experience_version`
-  the request property `conversation_settings` became optional


### POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send
- :warning: added `#/components/schemas/AgentMessagesResponse, #/components/schemas/AgentTurnResponse` to the response body `oneOf` list for the response status `200`
- :warning: the response's body `type` changed from `object` to `any` for status `200`
-  added the new optional request property `spotter_experience_version`


### POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/send/stream
- :warning: the response body was restructured into a oneOf, so a field that was previously guaranteed may no longer be present
- :warning: removed the required property `success` from the response with the `201` status
- :warning: removed the optional property `message` from the response with the `201` status
-  added the new optional request property `spotter_experience_version`


### POST /api/rest/2.0/ai/agent/conversation/{conversation_identifier}/stop-response
-  added optional request body


### GET /api/rest/2.0/ai/agent/conversations
-  added the new optional `query` request parameter `spotter_experience_version`


### DELETE /api/rest/2.0/ai/agent/conversations/{conversation_identifier}/delete
-  added the new optional `query` request parameter `spotter_experience_version`


### POST /api/rest/2.0/auth/session/login
-  added the new optional request property `no_url_redirection`
-  added the new optional request property `redirect_url`
-  the response header `location` was added for the status `204`
-  added the non-success response with the status `302`


### POST /api/rest/2.0/auth/token/full
-  added the new optional request property `org_identifier`
-  request property `org_id` deprecated


### POST /api/rest/2.0/auth/token/object
-  added the new optional request property `org_identifier`
-  request property `org_id` deprecated


### POST /api/rest/2.0/customization/custom-actions
-  endpoint deprecated


### POST /api/rest/2.0/customization/custom-actions/search
-  endpoint deprecated


### POST /api/rest/2.0/customization/custom-actions/{custom_action_identifier}/delete
-  endpoint deprecated


### POST /api/rest/2.0/customization/custom-actions/{custom_action_identifier}/update
-  endpoint deprecated


### POST /api/rest/2.0/customization/email
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_analyst`
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_spotter`
-  added the optional property `template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `template_properties/replacement_value_for_spotter` to the response with the `200` status


### POST /api/rest/2.0/customization/email/search
-  added the optional property `items/template_properties/replacement_value_for_analyst` to the response with the `200` status
-  added the optional property `items/template_properties/replacement_value_for_spotter` to the response with the `200` status


### POST /api/rest/2.0/customization/email/update
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_analyst`
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_spotter`


### POST /api/rest/2.0/customization/links/search
- :warning: added the new `DATA_APP_SHARE_URL` enum value to the `items/templates/items/type` response property for the response status `200`


### POST /api/rest/2.0/customization/links/update
-  added the new `DATA_APP_SHARE_URL` enum value to the request property `templates/items/type`


### POST /api/rest/2.0/customization/styles/search
-  added the optional property `items/app_color_theme` to the response with the `200` status


### POST /api/rest/2.0/customization/styles/update
-  added the new optional request property `app_color_theme`
-  added the new `APP_COLOR_THEME` enum value to the request property `reset_options/allOf[#/components/schemas/StyleResetOptionsInput]/style/items/`


### POST /api/rest/2.0/groups/create
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/groups/import
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `groups/items/privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `groups/items/privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `groups/items/privileges/items/`


### POST /api/rest/2.0/groups/search
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/groups/{group_identifier}/update
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/roles/create
- :warning: added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the `privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the `privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the `privileges/items/` response property for the response status `200`
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/roles/search
- :warning: added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the `items/privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the `items/privileges/items/` response property for the response status `200`
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/roles/{role_identifier}/update
- :warning: added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the `privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the `privileges/items/` response property for the response status `200`
- :warning: added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the `privileges/items/` response property for the response status `200`
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/users/search
-  added the new `CAN_CREATE_AGENTSPOT_AGENTS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_APPS` enum value to the request property `privileges/items/`
-  added the new `CAN_CREATE_AGENTSPOT_WORKFLOWS` enum value to the request property `privileges/items/`


### POST /api/rest/2.0/version-control/branch/promote
-  endpoint added


### POST /api/rest/2.0/version-control/commit
-  endpoint added


### POST /api/rest/2.0/version-control/commit/restore
-  endpoint added


### POST /api/rest/2.0/version-control/config/create
-  endpoint added


### POST /api/rest/2.0/version-control/config/delete
-  endpoint added


### POST /api/rest/2.0/version-control/config/search
-  endpoint added


### POST /api/rest/2.0/version-control/config/update
-  endpoint added


### POST /api/rest/2.0/version-control/deploy
-  endpoint added


### POST /api/rest/2.0/version-control/runs/search
-  endpoint added






