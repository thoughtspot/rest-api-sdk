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
 * ScheduleRunFilterInput
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class ScheduleRunFilterInput implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_START_TIME_FROM = "start_time_from";
  @SerializedName(SERIALIZED_NAME_START_TIME_FROM)
  @javax.annotation.Nullable
  private Object startTimeFrom = null;

  public static final String SERIALIZED_NAME_START_TIME_TO = "start_time_to";
  @SerializedName(SERIALIZED_NAME_START_TIME_TO)
  @javax.annotation.Nullable
  private Object startTimeTo = null;

  /**
   * Gets or Sets condition
   */
  @JsonAdapter(ConditionEnum.Adapter.class)
  public enum ConditionEnum {
    HAS_FAILED_RUNS("HAS_FAILED_RUNS");

    private String value;

    ConditionEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static ConditionEnum fromValue(String value) {
      for (ConditionEnum b : ConditionEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<ConditionEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final ConditionEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public ConditionEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return ConditionEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      ConditionEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_CONDITION = "condition";
  @SerializedName(SERIALIZED_NAME_CONDITION)
  @javax.annotation.Nullable
  private List<ConditionEnum> condition;

  public ScheduleRunFilterInput() {
  }

  public ScheduleRunFilterInput startTimeFrom(@javax.annotation.Nullable Object startTimeFrom) {
    this.startTimeFrom = startTimeFrom;
    return this;
  }

  /**
   * Only schedules with a run that started at or after this time, in milliseconds since epoch.
   * @return startTimeFrom
   */
  @javax.annotation.Nullable
  public Object getStartTimeFrom() {
    return startTimeFrom;
  }

  public void setStartTimeFrom(@javax.annotation.Nullable Object startTimeFrom) {
    this.startTimeFrom = startTimeFrom;
  }


  public ScheduleRunFilterInput startTimeTo(@javax.annotation.Nullable Object startTimeTo) {
    this.startTimeTo = startTimeTo;
    return this;
  }

  /**
   * Only schedules with a run that started before this time, in milliseconds since epoch. Must be later than start_time_from; otherwise the request fails with a 400 error.
   * @return startTimeTo
   */
  @javax.annotation.Nullable
  public Object getStartTimeTo() {
    return startTimeTo;
  }

  public void setStartTimeTo(@javax.annotation.Nullable Object startTimeTo) {
    this.startTimeTo = startTimeTo;
  }


  public ScheduleRunFilterInput condition(@javax.annotation.Nullable List<ConditionEnum> condition) {
    this.condition = condition;
    return this;
  }

  public ScheduleRunFilterInput addConditionItem(ConditionEnum conditionItem) {
    if (this.condition == null) {
      this.condition = new ArrayList<>();
    }
    this.condition.add(conditionItem);
    return this;
  }

  /**
   * HAS_FAILED_RUNS: only schedules with at least one failed run, including runs that hit their deadline.
   * @return condition
   */
  @javax.annotation.Nullable
  public List<ConditionEnum> getCondition() {
    return condition;
  }

  public void setCondition(@javax.annotation.Nullable List<ConditionEnum> condition) {
    this.condition = condition;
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
   * @return the ScheduleRunFilterInput instance itself
   */
  public ScheduleRunFilterInput putAdditionalProperty(String key, Object value) {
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
    ScheduleRunFilterInput scheduleRunFilterInput = (ScheduleRunFilterInput) o;
    return Objects.equals(this.startTimeFrom, scheduleRunFilterInput.startTimeFrom) &&
        Objects.equals(this.startTimeTo, scheduleRunFilterInput.startTimeTo) &&
        Objects.equals(this.condition, scheduleRunFilterInput.condition)&&
        Objects.equals(this.additionalProperties, scheduleRunFilterInput.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(startTimeFrom, startTimeTo, condition, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScheduleRunFilterInput {\n");
    sb.append("    startTimeFrom: ").append(toIndentedString(startTimeFrom)).append("\n");
    sb.append("    startTimeTo: ").append(toIndentedString(startTimeTo)).append("\n");
    sb.append("    condition: ").append(toIndentedString(condition)).append("\n");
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
    openapiFields.add("start_time_from");
    openapiFields.add("start_time_to");
    openapiFields.add("condition");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ScheduleRunFilterInput
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ScheduleRunFilterInput.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ScheduleRunFilterInput is not found in the empty JSON string", ScheduleRunFilterInput.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("condition") != null && !jsonObj.get("condition").isJsonNull() && !jsonObj.get("condition").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `condition` to be an array in the JSON string but got `%s`", jsonObj.get("condition").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ScheduleRunFilterInput.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ScheduleRunFilterInput' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ScheduleRunFilterInput> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ScheduleRunFilterInput.class));

       return (TypeAdapter<T>) new TypeAdapter<ScheduleRunFilterInput>() {
           @Override
           public void write(JsonWriter out, ScheduleRunFilterInput value) throws IOException {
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
           public ScheduleRunFilterInput read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             ScheduleRunFilterInput instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of ScheduleRunFilterInput given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ScheduleRunFilterInput
   * @throws IOException if the JSON string is invalid with respect to ScheduleRunFilterInput
   */
  public static ScheduleRunFilterInput fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ScheduleRunFilterInput.class);
  }

  /**
   * Convert an instance of ScheduleRunFilterInput to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

