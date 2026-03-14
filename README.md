# Hibernate Skill 3 — HQL: Sorting, Pagination & Aggregates

## 📁 Project Structure
```
HibernateSkill3/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/hibernate/skill3/
        │       ├── entity/
        │       │   └── Product.java          ← Entity class
        │       ├── util/
        │       │   └── HibernateUtil.java    ← SessionFactory helper
        │       └── main/
        │           └── MainApp.java          ← All HQL queries (Tasks 2–9)
        └── resources/
            └── hibernate.cfg.xml            ← DB config
```

---

## ⚙️ Prerequisites

- Java 11+
- Eclipse IDE with Maven support
- MySQL Server running on `localhost:3306`
- MySQL username: `root`, password: `root` (update in `hibernate.cfg.xml` if different)

---

## 🚀 How to Import into Eclipse

1. Open **Eclipse IDE**
2. Go to **File → Import**
3. Select **Maven → Existing Maven Projects** → Click **Next**
4. Click **Browse** and select the unzipped `HibernateSkill3` folder
5. Ensure `pom.xml` is checked → Click **Finish**
6. Eclipse will automatically download all dependencies (Hibernate, MySQL Connector)
7. Wait for the build to complete (check the bottom status bar)

---

## 🗄️ Database Setup

1. Make sure MySQL is running
2. Open `src/main/resources/hibernate.cfg.xml`
3. Update your DB credentials if needed:
   ```xml
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">root</property>
   ```
4. The database `hibernate_skill3` will be **created automatically** on first run

---

## ▶️ How to Run

1. Right-click on `MainApp.java`
2. Select **Run As → Java Application**
3. Output will appear in the Eclipse Console

---

## 📋 Tasks Covered

| Task | Description |
|------|-------------|
| Task 2 | Insert 8 Product records |
| Task 3a | Sort by price ascending |
| Task 3b | Sort by price descending |
| Task 4 | Sort by quantity descending |
| Task 5a | Pagination — First 3 products |
| Task 5b | Pagination — Next 3 products |
| Task 6a | COUNT all products |
| Task 6b | COUNT products with quantity > 0 |
| Task 6c | COUNT products grouped by description |
| Task 6d | MIN and MAX price |
| Task 7 | GROUP BY description |
| Task 8 | WHERE — filter by price range |
| Task 9a | LIKE — names starting with letter |
| Task 9b | LIKE — names ending with letter |
| Task 9c | LIKE — names containing substring |
| Task 9d | LIKE — names with exact character length |

---

## 🐙 How to Push to GitHub

### Step 1: Initialize Git in the Project Folder
Open a terminal (or Git Bash), navigate to your project folder, then run:

```bash
cd path/to/HibernateSkill3
git init
git add .
git commit -m "Initial commit - Hibernate Skill 3: HQL Sorting, Pagination & Aggregates"
```

### Step 2: Create a GitHub Repository
1. Go to [https://github.com](https://github.com) and log in
2. Click the **+** icon (top right) → **New repository**
3. Name it: `HibernateSkill3`
4. Leave it **Public** or Private (your choice)
5. **Do NOT** initialize with README (we already have one)
6. Click **Create repository**

### Step 3: Link and Push
Copy the remote URL shown on GitHub, then run:

```bash
git remote add origin https://github.com/YOUR_USERNAME/HibernateSkill3.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your actual GitHub username.

### Step 4: Verify
Visit `https://github.com/YOUR_USERNAME/HibernateSkill3` — your project should be visible!

---

### 💡 One-Time Git Config (if not done before)
```bash
git config --global user.name "Your Name"
git config --global user.email "your@email.com"
```
