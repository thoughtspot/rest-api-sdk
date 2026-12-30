/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.io.Serializable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.thoughtspot.client.JSON;

/**
 * A pull request in the provider, as ThoughtSpot last read it: every few minutes, and before a run or promotion that depends on it. It is no longer read once the Org&#39;s configuration is deleted or points elsewhere.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class VersionControlPullRequest implements Serializable {
  private static final long serialVersionUID = 1L;

  /**
   * CLOSED: closed without being merged, or deleted. If someone reopens it within 14 days it is OPEN again, unless newer changes went elsewhere; then it stays CLOSED until it merges. NOT_CREATED: not open yet. Open it from create_url.
   */
  @JsonAdapter(StateEnum.Adapter.class)
  public enum StateEnum {
    OPEN("OPEN"),
    
    MERGED("MERGED"),
    
    CLOSED("CLOSED"),
    
    NOT_CREATED("NOT_CREATED");

    private String value;

    StateEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static StateEnum fromValue(String value) {
      for (StateEnum b : StateEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<StateEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final StateEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public StateEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return StateEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      StateEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @javax.annotation.Nonnull
  private StateEnum state;

  public static final String SERIALIZED_NAME_URL = "url";
  @SerializedName(SERIALIZED_NAME_URL)
  @javax.annotation.Nullable
  private String url;

  public static final String SERIALIZED_NAME_CREATE_URL = "create_url";
  @SerializedName(SERIALIZED_NAME_CREATE_URL)
  @javax.annotation.Nullable
  private String createUrl;

  public static final String SERIALIZED_NAME_HEAD_BRANCH = "head_branch";
  @SerializedName(SERIALIZED_NAME_HEAD_BRANCH)
  @javax.annotation.Nonnull
  private String headBranch;

  public static final String SERIALIZED_NAME_BASE_BRANCH = "base_branch";
  @SerializedName(SERIALIZED_NAME_BASE_BRANCH)
  @javax.annotation.Nonnull
  private String baseBranch;

  public static final String SERIALIZED_NAME_MERGE_REVISION = "merge_revision";
  @SerializedName(SERIALIZED_NAME_MERGE_REVISION)
  @javax.annotation.Nullable
  private String mergeRevision;

  public VersionControlPullRequest() {
  }

  public VersionControlPullRequest state(@javax.annotation.Nonnull StateEnum state) {
    this.state = state;
    return this;
  }

  /**
   * CLOSED: closed without being merged, or deleted. If someone reopens it within 14 days it is OPEN again, unless newer changes went elsewhere; then it stays CLOSED until it merges. NOT_CREATED: not open yet. Open it from create_url.
   * @return state
   */
  @javax.annotation.Nonnull
  public StateEnum getState() {
    return state;
  }

  public void setState(@javax.annotation.Nonnull StateEnum state) {
    this.state = state;
  }


  public VersionControlPullRequest url(@javax.annotation.Nullable String url) {
    this.url = url;
    return this;
  }

  /**
   * Page of the pull request in the provider. Absent when state is NOT_CREATED.
   * @return url
   */
  @javax.annotation.Nullable
  public String getUrl() {
    return url;
  }

  public void setUrl(@javax.annotation.Nullable String url) {
    this.url = url;
  }


  public VersionControlPullRequest createUrl(@javax.annotation.Nullable String createUrl) {
    this.createUrl = createUrl;
    return this;
  }

  /**
   * Page that opens the pull request by hand. Present only when state is NOT_CREATED.
   * @return createUrl
   */
  @javax.annotation.Nullable
  public String getCreateUrl() {
    return createUrl;
  }

  public void setCreateUrl(@javax.annotation.Nullable String createUrl) {
    this.createUrl = createUrl;
  }


  public VersionControlPullRequest headBranch(@javax.annotation.Nonnull String headBranch) {
    this.headBranch = headBranch;
    return this;
  }

  /**
   * Branch that holds the changes.
   * @return headBranch
   */
  @javax.annotation.Nonnull
  public String getHeadBranch() {
    return headBranch;
  }

  public void setHeadBranch(@javax.annotation.Nonnull String headBranch) {
    this.headBranch = headBranch;
  }


  public VersionControlPullRequest baseBranch(@javax.annotation.Nonnull String baseBranch) {
    this.baseBranch = baseBranch;
    return this;
  }

  /**
   * Branch the pull request merges into.
   * @return baseBranch
   */
  @javax.annotation.Nonnull
  public String getBaseBranch() {
    return baseBranch;
  }

  public void setBaseBranch(@javax.annotation.Nonnull String baseBranch) {
    this.baseBranch = baseBranch;
  }


  public VersionControlPullRequest mergeRevision(@javax.annotation.Nullable String mergeRevision) {
    this.mergeRevision = mergeRevision;
    return this;
  }

  /**
   * Revision of base_branch that brought the changes in, once merged. Deploy this revision to get them.
   * @return mergeRevision
   */
  @javax.annotation.Nullable
  public String getMergeRevision() {
    return mergeRevision;
  }

  public void setMergeRevision(@javax.annotation.Nullable String mergeRevision) {
    this.mergeRevision = mergeRevision;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the VersionControlPullRequest instance itself
   */
  public VersionControlPullRequest putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VersionControlPullRequest versionControlPullRequest = (VersionControlPullRequest) o;
    return Objects.equals(this.state, versionControlPullRequest.state) &&
        Objects.equals(this.url, versionControlPullRequest.url) &&
        Objects.equals(this.createUrl, versionControlPullRequest.createUrl) &&
        Objects.equals(this.headBranch, versionControlPullRequest.headBranch) &&
        Objects.equals(this.baseBranch, versionControlPullRequest.baseBranch) &&
        Objects.equals(this.mergeRevision, versionControlPullRequest.mergeRevision)&&
        Objects.equals(this.additionalProperties, versionControlPullRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(state, url, createUrl, headBranch, baseBranch, mergeRevision, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VersionControlPullRequest {\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    createUrl: ").append(toIndentedString(createUrl)).append("\n");
    sb.append("    headBranch: ").append(toIndentedString(headBranch)).append("\n");
    sb.append("    baseBranch: ").append(toIndentedString(baseBranch)).append("\n");
    sb.append("    mergeRevision: ").append(toIndentedString(mergeRevision)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>();
    openapiFields.add("state");
    openapiFields.add("url");
    openapiFields.add("create_url");
    openapiFields.add("head_branch");
    openapiFields.add("base_branch");
    openapiFields.add("merge_revision");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("state");
    openapiRequiredFields.add("head_branch");
    openapiRequiredFields.add("base_branch");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to VersionControlPullRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!VersionControlPullRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in VersionControlPullRequest is not found in the empty JSON string", VersionControlPullRequest.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : VersionControlPullRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      // validate the required field `state`
      StateEnum.validateJsonElement(jsonObj.get("state"));
      if ((jsonObj.get("url") != null && !jsonObj.get("url").isJsonNull()) && !jsonObj.get("url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("url").toString()));
      }
      if ((jsonObj.get("create_url") != null && !jsonObj.get("create_url").isJsonNull()) && !jsonObj.get("create_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `create_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("create_url").toString()));
      }
      if (!jsonObj.get("head_branch").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `head_branch` to be a primitive type in the JSON string but got `%s`", jsonObj.get("head_branch").toString()));
      }
      if (!jsonObj.get("base_branch").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `base_branch` to be a primitive type in the JSON string but got `%s`", jsonObj.get("base_branch").toString()));
      }
      if ((jsonObj.get("merge_revision") != null && !jsonObj.get("merge_revision").isJsonNull()) && !jsonObj.get("merge_revision").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `merge_revision` to be a primitive type in the JSON string but got `%s`", jsonObj.get("merge_revision").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!VersionControlPullRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'VersionControlPullRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<VersionControlPullRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(VersionControlPullRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<VersionControlPullRequest>() {
           @Override
           public void write(JsonWriter out, VersionControlPullRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public VersionControlPullRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             VersionControlPullRequest instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format("The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of VersionControlPullRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of VersionControlPullRequest
   * @throws IOException if the JSON string is invalid with respect to VersionControlPullRequest
   */
  public static VersionControlPullRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, VersionControlPullRequest.class);
  }

  /**
   * Convert an instance of VersionControlPullRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

