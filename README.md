# Online Grocery Management System

A complete Java EE web application (Servlets + JSP + JDBC) for an online
grocery store. Customers can browse products, search, and manage a
wishlist/cart; administrators can manage products and create additional
admin accounts.

No frameworks. No Maven. Plain Servlet API 4.0 + SQLite.

---

## Stack

| Component           | Version / Notes                                   |
|---------------------|---------------------------------------------------|
| Java                | 8 or later                                        |
| Servlet API         | 4.0 (provided by Tomcat 9)                        |
| Apache Tomcat       | 9.0.71                                            |
| Database            | SQLite (file `WEB-INF/grocery.db`)                |
| JDBC driver         | `sqlite-jdbc-3.2.7.jar` (or any 3.x release)      |
| Front-end           | JSP + Bootstrap 5 (CDN)                           |

---

## Project Layout

```
Online_Grocery_Shopping/
├── WebContent/
│   ├── WEB-INF/
│   │   ├── web.xml                    (servlets, filter, listener)
│   │   ├── lib/
│   │   │   └── sqlite-jdbc-3.2.7.jar  (you provide this — see below)
│   │   └── grocery.db                 (auto-created on first run)
│   ├── css/style.css
│   ├── index.jsp                      (redirects to /login)
│   ├── login.jsp
│   ├── register.jsp
│   ├── navbar.jsp                     (shared, role-aware)
│   ├── admin/
│   │   ├── admin-index.jsp
│   │   ├── add-admin.jsp
│   │   ├── add-product.jsp
│   │   ├── view-products.jsp
│   │   └── update-product.jsp
│   └── customer/
│       ├── customer-index.jsp
│       ├── wishlist.jsp
│       └── profile.jsp
└── src/
    └── com/grocery/
        ├── model/        (User, Product, Wishlist)
        ├── dao/          (DBConnection, DBInitializer, *DAO)
        └── servlet/      (13 servlets + SessionFilter)
```

---

## One-Time Setup

### 1. Download the SQLite JDBC driver

The driver jar is **not** committed to git. Download
`sqlite-jdbc-3.2.7.jar` (or any 3.x version) from

  https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/

and drop it into:

```
WebContent/WEB-INF/lib/sqlite-jdbc-3.2.7.jar
```

Delete the placeholder `PLACE_SQLITE_JDBC_JAR_HERE.txt` after copying.

### 2. The database file

Nothing to do. `DBInitializer` (a `ServletContextListener`) is registered
in `web.xml` and runs on application startup. It will:

1. Resolve `WEB-INF/grocery.db` to an absolute path.
2. Create the `users`, `products`, and `wishlist` tables if they do not
   already exist.
3. Seed a super admin (`username: root`, `password: root`) using
   `INSERT OR IGNORE`.

---

## Deployment Guide — Eclipse + Tomcat 9.0.71

### Prerequisites

- JDK 8+ installed and configured in Eclipse
  (Window -> Preferences -> Java -> Installed JREs)
- Apache Tomcat 9.0.71 downloaded and extracted somewhere on disk
  (Window -> Preferences -> Server -> Runtime Environments -> Add)
- Eclipse IDE for Enterprise Java and Web Developers

### Step 1 — Import the project

1. `File -> Import -> Git -> Projects from Git -> Clone URI` and clone
   the repository, **or** download the source as a zip and extract it.
2. After cloning, choose `Import as general project` (or
   `Import existing projects`).

### Step 2 — Convert to a Dynamic Web Project

If Eclipse did not detect this as a web project automatically:

1. Right-click the project -> `Configure` -> `Convert to Faceted Form`.
2. Tick **Dynamic Web Module 4.0** and **Java 1.8** (or higher).
3. Click `Further configuration available` and set:
   - **Content directory**: `WebContent`
   - **Source directory**: `src`
4. Apply and Close.

If `Convert to Faceted Form` is missing, instead use
`File -> New -> Dynamic Web Project`, choose the existing folder, and
ensure the source/content directories match the values above.

### Step 3 — Add the SQLite JDBC jar

1. Make sure `sqlite-jdbc-3.2.7.jar` is inside `WebContent/WEB-INF/lib/`.
2. Right-click the project -> `Properties` -> `Deployment Assembly`.
3. Confirm an entry exists mapping `WebContent/WEB-INF/lib` to
   `WEB-INF/lib`. If not, add it.
4. Right-click the project -> `Build Path` -> `Configure Build Path` ->
   `Libraries` tab and confirm the jar is on the build path. If not,
   `Add JARs...` and select it.

### Step 4 — Configure Tomcat 9 in Eclipse

1. `Window -> Show View -> Servers`.
2. Right-click in the Servers view -> `New -> Server`.
3. Pick `Apache Tomcat v9.0` and point it at your local Tomcat install.
4. Finish.

### Step 5 — Deploy

1. Right-click the project -> `Run As -> Run on Server`.
2. Choose the Tomcat 9 server you just configured.
3. Eclipse will start Tomcat and open the app at
   `http://localhost:8080/Online_Grocery_Shopping/` (the context path
   matches your project name; rename the project in Eclipse if you want
   a different URL).

You should be redirected to `/login`.

### Step 6 — First Login

Use the seeded super admin to log in:

- Username: `root`
- Password: `root`

From there you can:

- Add products (`Add Product`)
- View / edit / delete products (`View Products`)
- Create another admin (`Add Admin`)

To test the customer side, go back to `/login`, click `Register here`,
create a customer account, and log in with it.

---

## URL Map

| Path                          | Method  | Role required |
|-------------------------------|---------|---------------|
| `/login`                      | GET/POST| public        |
| `/register`                   | GET/POST| public        |
| `/logout`                     | GET/POST| any logged-in |
| `/admin/dashboard`            | GET     | admin         |
| `/admin/add-admin`            | GET/POST| admin         |
| `/admin/add-product`          | GET/POST| admin         |
| `/admin/products`             | GET     | admin         |
| `/admin/update-product?id=N`  | GET/POST| admin         |
| `/admin/delete-product`       | POST    | admin         |
| `/customer/index`             | GET     | customer      |
| `/customer/search?query=..`   | GET     | customer      |
| `/customer/profile`           | GET     | customer      |
| `/customer/wishlist`          | GET     | customer      |
| `/customer/add-wishlist`      | POST    | customer      |
| `/customer/update-wishlist`   | POST    | customer      |
| `/customer/remove-wishlist`   | POST    | customer      |

`SessionFilter` enforces:

- Anonymous access is allowed only for `/`, `/index.jsp`, `/login`,
  `/register`, `/logout`, and any `/css/*`, `/js/*`, `/images/*`.
- Anything under `/admin/*` requires an admin session.
- Anything under `/customer/*` requires a customer session.

---

## Validation Summary

| Field                 | Rule                                          |
|-----------------------|-----------------------------------------------|
| `username`            | Not blank, unique                             |
| `password`            | Not blank                                     |
| `email`               | Matches `^[\w.-]+@[\w.-]+\.[a-zA-Z]{2,}$`, unique |
| `full_name`           | Not blank                                     |
| `product_name`        | Not blank (whitespace-only rejected)          |
| `description`         | Not blank                                     |
| `price`               | `> 0` and `<= 100000`                         |
| `stock`               | Integer `>= 0`                                |
| `quantity` (wishlist) | `>= 1`                                        |
| `user_role` (register)| Hardcoded to `customer`                       |
| `user_role` (add-admin)| Hardcoded to `admin`                         |

---

## Troubleshooting

**`SQLite JDBC driver not found`** at startup
> The jar is missing from `WebContent/WEB-INF/lib/`. Drop it in and
> republish the application.

**`org.apache.jasper.JasperException: ... cannot be resolved`** for a
model class
> The compiled classes in `build/classes` (or `WEB-INF/classes`) are
> stale. In Eclipse: `Project -> Clean...` then `Run on Server`.

**Database changes not visible**
> The DB file is reused across restarts. To reset everything, stop
> Tomcat and delete `WebContent/WEB-INF/grocery.db`. It will be
> regenerated on the next startup with only the seeded super admin.

**Filter loops or "Too many redirects"**
> Make sure the project's context path does not collide with another
> deployed app on the same Tomcat instance.

---

## Notes

- Passwords are stored in plain text. This is an academic project; do
  not use this code in production without adding password hashing
  (BCrypt, Argon2, etc.) and CSRF protection.
- The super admin (`root` / `root`) is seeded via `INSERT OR IGNORE`
  on every startup; deleting them in the DB will only re-seed them on
  the next restart.
