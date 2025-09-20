Crowdfund (Java Swing + CSV) — MVC (ข้อ 1)

Run (Windows PowerShell / CMD):
  javac -d out src\com\exam\**\*.java  (PowerShell: use Get-ChildItem, see below)
  # PowerShell compile:
  javac -d out (Get-ChildItem -Recurse -Include *.java src\com\exam)
  java -cp out com.exam.App

Folders:
  src/com/exam/model        - data classes
  src/com/exam/csv          - CSV storage (FileDb + repositories)
  src/com/exam/controller   - controllers (Auth, Projects, Pledges)
  src/com/exam/view         - Swing views (Login, ProjectList, ProjectDetail, Stats)
  data/*.csv                - storage files (auto-seeded on first run)

Notes:
  • ไม่ใช้ Maven / ไม่ต้องโหลด library เพิ่ม
  • เก็บข้อมูลใน CSV: users.csv, projects.csv, reward_tiers.csv, pledges.csv
  • ตรงตามข้อกำหนด "ข้อ 1" ของข้อสอบ Exit Exam MVC (Crowdfunding).
