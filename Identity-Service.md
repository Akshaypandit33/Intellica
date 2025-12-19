# Global schema

## ER diagram

## ![My SVG](./assets/identity_service/global_schema.svg)
### **1. GLOBAL_USERS**

Represents **users at the global platform level** (not tenant-specific).

| Column             | Type      | Purpose                                                                   |
| ------------------ | --------- | ------------------------------------------------------------------------- |
| **id (PK)**        | UUID      | Unique global user ID.                                                    |
| **username (UK)**  | varchar   | Unique username for login.                                                |
| **email (UK)**     | varchar   | Unique email address.                                                     |
| **password_hash**  | varchar   | Hashed password (for authentication).                                     |
| **is_super_admin** | boolean   | Marks if the user has full platform control (bypasses tenant boundaries). |
| **created_at**     | timestamp | When the user was created.                                                |
| **updated_at**     | timestamp | When user info was last updated.                                          |

💡 **Usage:** Useful for shared identities across tenants, super-admins, or cross-tenant auditors.

---

### **2. GLOBAL_ACTIONS**

Defines **what can be done** — operations in the system.

| Column          | Type      | Purpose                                               |
| --------------- | --------- | ----------------------------------------------------- |
| **id (PK)**     | bigint    | Unique action ID.                                     |
| **name (UK)**   | varchar   | Short action name (e.g., `CREATE`, `READ`, `UPDATE`). |
| **description** | varchar   | Detailed explanation of the action.                   |
| **created_at**  | timestamp | When the action was defined.                          |
|                 |           |                                                       |

💡 **Usage:** Actions combine with resources to form permissions.

---

### **3. GLOBAL_RESOURCES**

Defines **what is being protected** — the objects/actions are performed on.

| Column                 | Type      | Purpose                                                |
| ---------------------- | --------- | ------------------------------------------------------ |
| **id (PK)**            | UUID      | Unique resource ID.                                    |
| **name (UK)**          | varchar   | Resource name (e.g., `COURSE`, `USER`, `QUIZ`).        |
| **resource_type**      | varchar   | Type of resource (entity, API endpoint, UI component). |
| **description**        | varchar   | Detailed description.                                  |
| **created_at**         | timestamp | When the resource was defined.                         |

💡 **Usage:** Used with actions to define permissions like `CREATE_COURSE`.

---

### **4. GLOBAL_PERMISSIONS**

Combines **action + resource** into a unique permission.

| Column               | Type      | Purpose                                        |
| -------------------- | --------- | ---------------------------------------------- |
| **id (PK)**          | bigint    | Unique permission ID.                          |
| **action_id (FK)**   | bigint    | References `GLOBAL_ACTIONS.id`.                |
| **resource_id (FK)** | bigint    | References `GLOBAL_RESOURCES.id`.              |
| **name (UK)**        | varchar   | Unique name (e.g., `COURSE_CREATE`).           |
| **description**      | varchar   | Explanation of the permission.                 |
| **category**         | varchar   | categorize permissions like course management. |
| **created_at**       | timestamp | When the permission was defined.               |

💡 **Usage:** Roles are made up of permissions from this table.

---

### **5. GLOBAL_ROLES**

Represents **collections of permissions** (at platform level).

| Column          | Type      | Purpose                                      |
| --------------- | --------- | -------------------------------------------- |
| **id (PK)**     | bigint    | Role ID.                                     |
| **name (UK)**   | varchar   | Role name (e.g., `ADMIN`, `TEACHER`).        |
| **description** | varchar   | Role description.                            |
| **is_template** | boolean   | True if this role can be cloned for tenants. |
| **created_at**  | timestamp | When the role was created.                   |
|                 |           |                                              |

💡 **Usage:** Allows for predefined and tenant-customizable roles.

---

### **6. GLOBAL_ROLE_PERMISSIONS**

Links **roles to permissions**.

|Column|Type|Purpose|
|---|---|---|
|**id (PK)**|bigint|Unique link ID.|
|**role_id (FK)**|bigint|References `GLOBAL_ROLES.id`.|
|**permission_id (FK)**|bigint|References `GLOBAL_PERMISSIONS.id`.|
|**created_at**|timestamp|When the link was created.|

💡 **Usage:** This is the role-permission mapping table.

---
