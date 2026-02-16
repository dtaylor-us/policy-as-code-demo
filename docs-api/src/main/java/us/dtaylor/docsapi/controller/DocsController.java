package us.dtaylor.docsapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import us.dtaylor.docsapi.model.Doc;
import us.dtaylor.docsapi.service.AuthzService;
import us.dtaylor.docsapi.service.DocService;
import us.dtaylor.docsapi.service.UserService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/docs")
@Tag(name = "Document Management", description = "APIs for managing documents with OPA authorization")
public class DocsController {

    private final DocService docService;
    private final UserService userService;
    private final AuthzService authz;

    public DocsController(DocService docService, UserService userService, AuthzService authz) {
        this.docService = docService;
        this.userService = userService;
        this.authz = authz;
    }

    @Operation(
            summary = "Get all documents",
            description = "Retrieves a list of all documents. Requires X-User header for authentication."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list of documents"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            )
    })
    @GetMapping
    public ResponseEntity<List<Doc>> getAllDocs(
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        // Validate user exists
        userService.getUserById(userId);
        return ResponseEntity.ok(docService.getAllDocs());
    }

    @Operation(
            summary = "Get document by ID",
            description = "Retrieves a specific document by ID. Requires OPA authorization check for 'read' action."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved document with authorization details"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User not authorized to read this document"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Document not found"
            )
    })
    @GetMapping("/{docId}")
    public ResponseEntity<Map<String, Object>> readDoc(
            @Parameter(description = "ID of the document to retrieve", required = true)
            @PathVariable String docId,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        var user = userService.getUserById(userId);
        var doc = docService.getDocById(docId);

        var decision = authz.require(user, "read", doc);

        return ResponseEntity.ok(Map.of(
                "doc", doc,
                "authz", decision
        ));
    }

    @Operation(
            summary = "Create a new document",
            description = "Creates a new document in the system"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Document created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            )
    })
    @PostMapping
    public ResponseEntity<Map<String, Object>> createDoc(
            @Parameter(description = "Document object to create", required = true)
            @RequestBody Doc doc,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        var user = userService.getUserById(userId);
        var created = docService.createDoc(doc);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "doc", created,
                "createdBy", user.getId()
        ));
    }

    @Operation(
            summary = "Update an existing document",
            description = "Updates a document. Requires OPA authorization check for 'update' action."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Document updated successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User not authorized to update this document"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Document not found"
            )
    })
    @PutMapping("/{docId}")
    public ResponseEntity<Map<String, Object>> updateDoc(
            @Parameter(description = "ID of the document to update", required = true)
            @PathVariable String docId,
            @Parameter(description = "Updated document object", required = true)
            @RequestBody Doc doc,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        var user = userService.getUserById(userId);
        var existing = docService.getDocById(docId);

        var decision = authz.require(user, "update", existing);

        var updated = docService.updateDoc(docId, doc);

        return ResponseEntity.ok(Map.of(
                "doc", updated,
                "authz", decision
        ));
    }

    @Operation(
            summary = "Delete a document",
            description = "Deletes a document. Requires OPA authorization check for 'delete' action."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Document deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User not authorized to delete this document"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Document not found"
            )
    })
    @DeleteMapping("/{docId}")
    public ResponseEntity<Map<String, Object>> deleteDoc(
            @Parameter(description = "ID of the document to delete", required = true)
            @PathVariable String docId,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        var user = userService.getUserById(userId);
        var doc = docService.getDocById(docId);

        var decision = authz.require(user, "delete", doc);

        docService.deleteDoc(docId);

        return ResponseEntity.ok(Map.of(
                "deleted", docId,
                "authz", decision
        ));
    }

    @Operation(
            summary = "Get documents by owner",
            description = "Retrieves all documents owned by a specific user"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved documents"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            )
    })
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Doc>> getDocsByOwner(
            @Parameter(description = "Owner ID to filter by", required = true)
            @PathVariable String ownerId,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        // Validate user exists
        userService.getUserById(userId);
        return ResponseEntity.ok(docService.getDocsByOwnerId(ownerId));
    }

    @Operation(
            summary = "Get documents by department",
            description = "Retrieves all documents belonging to a specific department"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved documents"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid or missing X-User header"
            )
    })
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Doc>> getDocsByDepartment(
            @Parameter(description = "Department name to filter by", required = true)
            @PathVariable String department,
            @Parameter(description = "User ID for authentication", required = true)
            @RequestHeader(name = "X-User") String userId
    ) {
        // Validate user exists
        userService.getUserById(userId);
        return ResponseEntity.ok(docService.getDocsByDepartment(department));
    }
}
