package com.demo.sse.gen.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import org.springframework.lang.Nullable;

/**
 * FolderDto
 */

@JsonTypeName("Folder")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public class FolderDto {

  private String id;

  private String name;

  private String ownerId;

  private Set<String> sharedWithUserIds = new LinkedHashSet<>();

  public FolderDto() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public FolderDto(String id, String name, String ownerId, Set<String> sharedWithUserIds) {
    this.id = id;
    this.name = name;
    this.ownerId = ownerId;
    this.sharedWithUserIds = sharedWithUserIds;
  }

  public FolderDto id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @NotNull 
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(String id) {
    this.id = id;
  }

  public FolderDto name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @NotNull 
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(String name) {
    this.name = name;
  }

  public FolderDto ownerId(String ownerId) {
    this.ownerId = ownerId;
    return this;
  }

  /**
   * Get ownerId
   * @return ownerId
   */
  @NotNull 
  @JsonProperty("ownerId")
  public String getOwnerId() {
    return ownerId;
  }

  @JsonProperty("ownerId")
  public void setOwnerId(String ownerId) {
    this.ownerId = ownerId;
  }

  public FolderDto sharedWithUserIds(Set<String> sharedWithUserIds) {
    this.sharedWithUserIds = sharedWithUserIds;
    return this;
  }

  public FolderDto addSharedWithUserIdsItem(String sharedWithUserIdsItem) {
    if (this.sharedWithUserIds == null) {
      this.sharedWithUserIds = new LinkedHashSet<>();
    }
    this.sharedWithUserIds.add(sharedWithUserIdsItem);
    return this;
  }

  /**
   * Get sharedWithUserIds
   * @return sharedWithUserIds
   */
  @NotNull 
  @JsonProperty("sharedWithUserIds")
  public Set<String> getSharedWithUserIds() {
    return sharedWithUserIds;
  }

  @JsonDeserialize(as = LinkedHashSet.class)
  @JsonProperty("sharedWithUserIds")
  public void setSharedWithUserIds(Set<String> sharedWithUserIds) {
    this.sharedWithUserIds = sharedWithUserIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderDto folder = (FolderDto) o;
    return Objects.equals(this.id, folder.id) &&
        Objects.equals(this.name, folder.name) &&
        Objects.equals(this.ownerId, folder.ownerId) &&
        Objects.equals(this.sharedWithUserIds, folder.sharedWithUserIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, ownerId, sharedWithUserIds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FolderDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    ownerId: ").append(toIndentedString(ownerId)).append("\n");
    sb.append("    sharedWithUserIds: ").append(toIndentedString(sharedWithUserIds)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

