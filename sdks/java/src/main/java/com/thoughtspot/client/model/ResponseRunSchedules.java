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
import com.thoughtspot.client.model.ResponseRunSchedulesAccepted;
import com.thoughtspot.client.model.ResponseRunSchedulesRejected;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
 * Result of a run schedules request.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class ResponseRunSchedules implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_ACCEPTED_SCHEDULES = "accepted_schedules";
  @SerializedName(SERIALIZED_NAME_ACCEPTED_SCHEDULES)
  @javax.annotation.Nonnull
  private List<ResponseRunSchedulesAccepted> acceptedSchedules;

  public static final String SERIALIZED_NAME_REJECTED_SCHEDULES = "rejected_schedules";
  @SerializedName(SERIALIZED_NAME_REJECTED_SCHEDULES)
  @javax.annotation.Nonnull
  private List<ResponseRunSchedulesRejected> rejectedSchedules;

  public ResponseRunSchedules() {
  }

  public ResponseRunSchedules acceptedSchedules(@javax.annotation.Nonnull List<ResponseRunSchedulesAccepted> acceptedSchedules) {
    this.acceptedSchedules = acceptedSchedules;
    return this;
  }

  public ResponseRunSchedules addAcceptedSchedulesItem(ResponseRunSchedulesAccepted acceptedSchedulesItem) {
    if (this.acceptedSchedules == null) {
      this.acceptedSchedules = new ArrayList<>();
    }
    this.acceptedSchedules.add(acceptedSchedulesItem);
    return this;
  }

  /**
   * Schedules for which a run was queued. Each run appears in its schedule&#39;s run history.
   * @return acceptedSchedules
   */
  @javax.annotation.Nonnull
  public List<ResponseRunSchedulesAccepted> getAcceptedSchedules() {
    return acceptedSchedules;
  }

  public void setAcceptedSchedules(@javax.annotation.Nonnull List<ResponseRunSchedulesAccepted> acceptedSchedules) {
    this.acceptedSchedules = acceptedSchedules;
  }


  public ResponseRunSchedules rejectedSchedules(@javax.annotation.Nonnull List<ResponseRunSchedulesRejected> rejectedSchedules) {
    this.rejectedSchedules = rejectedSchedules;
    return this;
  }

  public ResponseRunSchedules addRejectedSchedulesItem(ResponseRunSchedulesRejected rejectedSchedulesItem) {
    if (this.rejectedSchedules == null) {
      this.rejectedSchedules = new ArrayList<>();
    }
    this.rejectedSchedules.add(rejectedSchedulesItem);
    return this;
  }

  /**
   * Schedules for which no run was queued, with the reason.
   * @return rejectedSchedules
   */
  @javax.annotation.Nonnull
  public List<ResponseRunSchedulesRejected> getRejectedSchedules() {
    return rejectedSchedules;
  }

  public void setRejectedSchedules(@javax.annotation.Nonnull List<ResponseRunSchedulesRejected> rejectedSchedules) {
    this.rejectedSchedules = rejectedSchedules;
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
   * @return the ResponseRunSchedules instance itself
   */
  public ResponseRunSchedules putAdditionalProperty(String key, Object value) {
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
    ResponseRunSchedules responseRunSchedules = (ResponseRunSchedules) o;
    return Objects.equals(this.acceptedSchedules, responseRunSchedules.acceptedSchedules) &&
        Objects.equals(this.rejectedSchedules, responseRunSchedules.rejectedSchedules)&&
        Objects.equals(this.additionalProperties, responseRunSchedules.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(acceptedSchedules, rejectedSchedules, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResponseRunSchedules {\n");
    sb.append("    acceptedSchedules: ").append(toIndentedString(acceptedSchedules)).append("\n");
    sb.append("    rejectedSchedules: ").append(toIndentedString(rejectedSchedules)).append("\n");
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
    openapiFields.add("accepted_schedules");
    openapiFields.add("rejected_schedules");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("accepted_schedules");
    openapiRequiredFields.add("rejected_schedules");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ResponseRunSchedules
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ResponseRunSchedules.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ResponseRunSchedules is not found in the empty JSON string", ResponseRunSchedules.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ResponseRunSchedules.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the json data is an array
      if (!jsonObj.get("accepted_schedules").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `accepted_schedules` to be an array in the JSON string but got `%s`", jsonObj.get("accepted_schedules").toString()));
      }

      JsonArray jsonArrayacceptedSchedules = jsonObj.getAsJsonArray("accepted_schedules");
      // validate the required field `accepted_schedules` (array)
      for (int i = 0; i < jsonArrayacceptedSchedules.size(); i++) {
        ResponseRunSchedulesAccepted.validateJsonElement(jsonArrayacceptedSchedules.get(i));
      };
      // ensure the json data is an array
      if (!jsonObj.get("rejected_schedules").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `rejected_schedules` to be an array in the JSON string but got `%s`", jsonObj.get("rejected_schedules").toString()));
      }

      JsonArray jsonArrayrejectedSchedules = jsonObj.getAsJsonArray("rejected_schedules");
      // validate the required field `rejected_schedules` (array)
      for (int i = 0; i < jsonArrayrejectedSchedules.size(); i++) {
        ResponseRunSchedulesRejected.validateJsonElement(jsonArrayrejectedSchedules.get(i));
      };
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ResponseRunSchedules.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ResponseRunSchedules' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ResponseRunSchedules> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ResponseRunSchedules.class));

       return (TypeAdapter<T>) new TypeAdapter<ResponseRunSchedules>() {
           @Override
           public void write(JsonWriter out, ResponseRunSchedules value) throws IOException {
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
           public ResponseRunSchedules read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             ResponseRunSchedules instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of ResponseRunSchedules given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ResponseRunSchedules
   * @throws IOException if the JSON string is invalid with respect to ResponseRunSchedules
   */
  public static ResponseRunSchedules fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ResponseRunSchedules.class);
  }

  /**
   * Convert an instance of ResponseRunSchedules to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

