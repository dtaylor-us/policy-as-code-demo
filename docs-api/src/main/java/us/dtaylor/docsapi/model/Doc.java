package us.dtaylor.docsapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "docs")
@Schema(description = "Document entity representing a document in the system")
public class Doc {

    @Id
    @Schema(description = "Unique identifier for the document", example = "doc-1", required = true)
    private String id;

    @Schema(description = "Title of the document", example = "Grid Study Notes", required = true)
    private String title;

    @Schema(description = "ID of the user who owns the document", example = "u-alice", required = true)
    private String ownerId;

    @Schema(description = "Department the document belongs to", example = "Planning", required = true)
    private String department;

    public Doc() {}

    public Doc(String id, String title, String ownerId, String department) {
        this.id = id;
        this.title = title;
        this.ownerId = ownerId;
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
