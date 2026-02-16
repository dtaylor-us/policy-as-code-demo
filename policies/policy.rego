package summit.authz

default allow := false
default reason := "DENY: no matching rule"

is_admin if { "admin" in input.user.roles }
is_manager if { "manager" in input.user.roles }
is_owner if { input.user.id == input.resource.ownerId }
same_department if { input.user.department == input.resource.department }

# One deterministic allow decision
allow if {
  is_admin
} else if {
  input.action == "read"
  is_owner
} else if {
  input.action == "read"
  is_manager
  same_department
} 
else if {
  input.action == "delete"
  is_manager
  same_department
}

# One deterministic reason that matches the same rule ordering
reason := "ALLOW: admin" if {
  is_admin
} else := "ALLOW: owner can read" if {
  input.action == "read"
  is_owner
} else := "ALLOW: manager can read in department" if {
  input.action == "read"
  is_manager
  same_department
} else := "ALLOW: manager can delete in department" if {
  input.action == "delete"
  is_manager
  same_department
} else := "DENY: no matching rule"
