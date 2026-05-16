📘 RAKSHA-KAVACH (Worker Safety Auditor App)
Complete Standard Operating Procedure (SOP) & Development Blueprint
MindMatrix VTU Internship Program – Project #42
________________________________________
📑 TABLE OF CONTENTS
1.	Project Overview
2.	Problem Statement & Vision
3.	Tech Stack
4.	Design Theme & UI Guidelines
5.	Complete Screen-by-Screen Prompts (UI/UX)
6.	App Flow Chart (Screen Connections)
7.	Backend Architecture
8.	Database Schema
9.	API Endpoints (Complete List)
10.	Authentication Flow (Phone + OTP)
11.	Project File Structure
12.	Step-by-Step Working Logic
13.	Features Checklist
14.	Deliverables for Antigravity AI
________________________________________
1. 🎯 PROJECT OVERVIEW
App Name: Raksha-Kavach (रक्षा-कवच — "Shield of Protection")
Category: Worker Safety Auditor / Industrial Healthcare
Platform: Android (Native — Kotlin / Jetpack Compose) OR Flutter
Target Users: Construction Workers, Factory Workers, Site Supervisors
Goal: A visual safety tool that ensures PPE compliance, builds safety-first culture, and reduces workplace injuries.
________________________________________
2. 🚨 PROBLEM STATEMENT & VISION
Problem: Construction and factory workers in small towns often neglect Safety Gear (PPE) because they find it cumbersome. There's no visual, engaging way to show them the actual "Risk Level" of their task.
Vision: Raksha-Kavach is a Worker Safety Auditor — a visual tool used by site supervisors and workers themselves. By selecting a task (Welding, Height Work, etc.), the app shows a 3D Avatar wearing the mandatory gear, includes a Daily Safety Quiz, and tracks safety scores to build a culture of caution.
________________________________________
3. 🛠️ TECH STACK
Layer	Technology
Frontend	Android Studio (Kotlin) + Jetpack Compose
Animations	Lottie Animations
3D Avatar	SceneView / Filament / Static SVG layers
Local DB	Room Database
Backend	Node.js + Express.js (or Firebase)
Cloud DB	MongoDB / Firebase Firestore
Auth	Firebase Phone Auth (OTP)
Notifications	Firebase Cloud Messaging (FCM)
Hosting	Render / Railway / Firebase
________________________________________
4. 🎨 DESIGN THEME & UI GUIDELINES
Color Palette (Industrial Theme)
Element	Color	Hex
Primary	Industrial Yellow	#FFD60A
Secondary	Jet Black	#1A1A1A
Accent (Wood/Sandal)	Sandal Brown	#C19A6B
Danger	Hazard Red	#E63946
Safe	Safety Green	#2A9D8F
Background	Cream / Off-White	#FAF3E0
Typography
•	Headings: Montserrat Bold
•	Body: Roboto / Poppins
•	High Visibility: Yellow text on Black background for warnings
General UI Rules
•	Large touch targets (workers may wear gloves)
•	High-contrast icons
•	Lottie animations for engagement
•	Hindi + English bilingual support
•	Minimal text, more visuals
________________________________________
5. 📱 COMPLETE SCREEN-BY-SCREEN PROMPTS
________________________________________
SCREEN 1: Splash Screen
text
PROMPT:
Create a splash screen with a black background (#1A1A1A). 
Center: Animated Lottie of a hard-hat (yellow #FFD60A) descending onto a worker's head.
Below: App title "RAKSHA-KAVACH" in bold yellow Montserrat font (size 32sp).
Subtitle: "Your Shield at Work" in white (size 14sp).
Bottom: Small loading spinner in yellow.
Duration: 2.5 seconds, then auto-navigate to Role Selection screen.
Animation: Fade-in logo, scale-up effect.
________________________________________
SCREEN 2: Role Selection Screen
text
PROMPT:
Background: Cream (#FAF3E0) with subtle industrial pattern (gears/bricks watermark).
Top: App logo (small) + tagline "Who are you?" in bold black.
Center: Two large CARDS side by side (or stacked on small screens):

CARD 1 — "WORKER":
- Icon: Lottie animation of a worker with helmet
- Background: Yellow (#FFD60A) with black border
- Text: "I am a Worker" (Bold black, 20sp)
- Subtext: "Track my safety daily"
- Tap effect: Ripple + slight bounce

CARD 2 — "SUPERVISOR":
- Icon: Lottie of clipboard + checkmark
- Background: Black (#1A1A1A) with yellow border
- Text: "I am a Supervisor" (Bold yellow, 20sp)
- Subtext: "Monitor my team"

Bottom: "Powered by MindMatrix" small text.
Action: On tap, navigate to Phone Number screen with role passed as parameter.
________________________________________
SCREEN 3: Phone Number Entry Screen
text
PROMPT:
Background: Cream with curved yellow header (top 25%).
Header: Back arrow (top-left), title "Enter Phone Number".
Center:
- Lottie animation of a phone with signal waves
- Country code dropdown (default +91) — black bordered box
- Phone number input field (10 digits, large font 22sp)
- Helper text: "We'll send you an OTP"
Bottom: 
- Big yellow button "SEND OTP" (full-width, black text, rounded corners 12dp)
- Disabled until 10 digits entered

Action: Validates phone, calls Firebase Auth, navigates to OTP screen.
________________________________________
SCREEN 4: OTP Verification Screen
text
PROMPT:
Background: Cream.
Header: Back arrow + "Verify OTP".
Center:
- Lottie of a shield with lock
- Text: "Enter 6-digit OTP sent to +91-XXXXXXXXXX"
- 6 separate OTP boxes (auto-jump on input, yellow border when focused)
- Resend OTP timer (30s countdown) — turns into clickable "Resend" after expiry

Bottom:
- Yellow "VERIFY" button
- On success: Confetti Lottie + navigate to respective dashboard (Worker or Supervisor)
- On failure: Red shake animation + error message
________________________________________
SCREEN 5: Worker Home Dashboard
text
PROMPT:
Background: Cream.
Top App Bar: 
- Yellow band with worker's name "Hi, Ramesh 👷" 
- Profile icon (right) + Notification bell (with badge)

Body (Scrollable):
1. SAFETY SCORE CARD (top, large):
   - Circular progress ring (animated)
   - Score: "85 / 100" big bold
   - Label: "Your Safety Score"
   - Subtext: "Keep it up! 🔥 5-day streak"
   - Background: Gradient yellow → sandal

2. TODAY'S TASK CARD:
   - Title: "Select Today's Task"
   - Big yellow button: "CHOOSE TASK" → navigates to Task Selector

3. QUICK ACTIONS GRID (2x2):
   - Safety Checklist (helmet icon)
   - Risk Meter (gauge icon)
   - Daily Quiz (question mark icon)
   - Report Incident (alert icon)
   Each card: white bg, yellow border, black icon

4. AVATAR PREVIEW CARD:
   - Mini 3D avatar with current gear status
   - "Tap to view full" → opens Avatar screen

Bottom Navigation Bar:
- Home | Tasks | Avatar | Reports | Profile
________________________________________
SCREEN 6: Task Selector Screen
text
PROMPT:
Background: Cream.
Header: Yellow band "Select Your Task Today".

Body: Vertical list of TASK CARDS (large):
Each card has:
- Lottie/Icon (left, 60x60)
- Task name (bold, 18sp)
- Risk level badge (HIGH/MEDIUM/LOW with color)
- Required gear icons (small row)

Tasks:
1. 🔥 Welding (HIGH RISK) — Helmet, Goggles, Gloves, Apron
2. ⛏️ Digging Trench (MEDIUM RISK) — Helmet, Boots, Gloves
3. 🏗️ Height Work (HIGH RISK) — Helmet, Harness, Boots
4. 🔨 Demolition (HIGH RISK) — Helmet, Goggles, Mask, Boots
5. 🧱 Masonry (LOW RISK) — Helmet, Gloves
6. ⚡ Electrical (HIGH RISK) — Insulated Gloves, Boots, Goggles

Action: Tap task → navigate to Safety Gear Checklist with task data.
________________________________________
SCREEN 7: Safety Gear Checklist Screen
text
PROMPT:
Background: Cream.
Header: Yellow band "Safety Check: [Task Name]".

Body:
- Top: Animated Lottie of safety gear floating
- List of REQUIRED GEAR (specific to task):
  Each row:
  - Gear icon (left, large)
  - Gear name (e.g., "Helmet")
  - Big circular CHECKBOX (right) — yellow when checked, black outline when unchecked
  - Tap = toggle + sound effect "click"
  
Example for Welding:
  ☑ Helmet
  ☑ Welding Goggles
  ☐ Gloves
  ☐ Fire-Resistant Apron

- Live Risk Meter (bottom): Updates in real-time based on checks
- Progress: "3 / 4 items checked"

Bottom Buttons:
- "CONFIRM & PROCEED" (yellow, disabled until all checked OR shows warning if not all)
- If not all checked: Red warning popup "⚠ HIGH RISK — Proceed Anyway?"

Action: Saves checklist data → navigates to Avatar screen.
________________________________________
SCREEN 8: Risk Meter Screen
text
PROMPT:
Background: Black (#1A1A1A) for high visibility.
Header: Yellow text "RISK METER".

Center:
- Large animated GAUGE (semi-circular, like speedometer)
- Needle moves dynamically:
  - Green zone (0-30%): "SAFE"
  - Yellow zone (31-70%): "CAUTION"
  - Red zone (71-100%): "DANGER"
- Below gauge: Big text showing current level
  e.g., "🔴 DANGER — Likely Injury: Burns & Eye Damage"

Below:
- Missing gear list with red icons
- Suggestion: "Wear Welding Goggles to reduce risk by 40%"

Bottom: "FIX MY GEAR" button (yellow) → returns to Checklist.
________________________________________
SCREEN 9: 3D Avatar Screen (Safety Compliance Visual)
text
PROMPT:
Background: Workshop scene (sandal/wood texture).
Header: "Your Safety Avatar".

Center:
- 3D/2D Avatar of worker (use SceneView OR layered SVG)
- Avatar wears ONLY gear that user has checked
- Missing gear shown as RED OUTLINE on body part with ⚠ icon
  (e.g., no helmet → red glow on head)

Side Panel (right):
- Gear status list with green ✓ or red ✗
- Compliance %: "75% Compliant"

Bottom:
- Rotate avatar buttons (← →)
- "SHARE" button (share image to supervisor)
- "DONE" button (yellow) → returns to Home
________________________________________
SCREEN 10: Daily Safety Quiz Screen
text
PROMPT:
Background: Cream with yellow accents.
Header: "Daily Safety Quiz" + Day streak indicator (🔥 Day 5).

Body:
- Question card (large white box, black border):
  - Question text (18sp bold)
  - Optional image/Lottie
- 4 OPTION BUTTONS (vertical stack):
  - Each option: White bg, black border
  - On tap: Correct = green flash, Wrong = red shake

- Progress bar (top): "Question 3 / 5"
- Timer (optional): 30s per question

After quiz:
- Result screen: "You scored 4/5! +20 Safety Points"
- Lottie celebration animation
- "CONTINUE" button → Home
________________________________________
SCREEN 11: Incident Report Screen (Near-Miss Log)
text
PROMPT:
Background: Cream.
Header: Red band "Report Incident / Near-Miss".

Form Fields:
1. Date & Time (auto-filled, editable)
2. Incident Type (dropdown):
   - Near-Miss
   - Minor Injury
   - Equipment Failure
   - Unsafe Condition
3. Location (text + GPS auto-fetch button)
4. Description (multi-line text area)
5. Photo Upload (camera/gallery — optional)
6. Severity Slider (Low/Medium/High)

Bottom:
- "SUBMIT REPORT" button (yellow)
- On submit: Generates unique TREE ID (e.g., RK-2025-0012)
- Shows success Lottie + "Report submitted to Supervisor"

Data saved locally (Room DB) + synced to backend.
________________________________________
SCREEN 12: Safety Score / Profile Screen
text
PROMPT:
Background: Cream.
Header: User photo + name + role.

Cards:
1. SAFETY SCORE — Big circular gauge (animated)
2. STREAK — "🔥 7 Days Safe Streak"
3. BADGES EARNED — Row of unlocked badges (Helmet Hero, Quiz Master, etc.)
4. STATISTICS:
   - Total tasks completed
   - Quizzes attempted
   - Incidents reported
   - Avg compliance %

5. HISTORY (List):
   - Date | Task | Score | Compliance %

Bottom:
- "Logout" button (red outlined)
- "Edit Profile" button
________________________________________
SCREEN 13: Supervisor Dashboard
text
PROMPT:
Background: Cream with black header band.
Top: "Supervisor Dashboard" + Profile icon.

Summary Cards (Top Row, horizontal scroll):
- Total Workers: 24
- Today Active: 18
- Avg Safety Score: 82
- Open Incidents: 3 (red)

Body:
1. WORKER LIST (Card-style):
   - Each worker: Photo, Name, Today's Task, Safety Score, Compliance ✓/✗
   - Tap → Worker Detail screen

2. RECENT INCIDENTS (List):
   - Tree ID, Worker name, Type, Date
   - Tap → Incident Detail

3. QUICK ACTIONS:
   - Send Safety Reminder (FCM Notification)
   - Generate Report (PDF)
   - View Analytics

Bottom Nav: Dashboard | Workers | Reports | Alerts | Profile
________________________________________
SCREEN 14: Worker Detail (Supervisor View)
text
PROMPT:
Header: Worker photo + name + phone.
Body:
- Today's Task + Compliance status
- Safety Score history (line graph)
- Quiz performance
- Incident history
- "Send Alert" button (sends FCM to worker)
________________________________________
SCREEN 15: Reports Screen (Supervisor)
text
PROMPT:
Header: "Safety Reports".
Filters: Date range, Worker, Task type.
Body: List of generated reports + "Export PDF" button.
Charts: Bar graph of weekly safety compliance, pie chart of incident types.
________________________________________
SCREEN 16: Notifications / Alerts Screen
text
PROMPT:
List of FCM notifications:
- Start-of-Day Safety Reminders
- Quiz available
- Supervisor alerts
- Incident updates
Each row: Icon + title + time + read/unread indicator.
________________________________________
6. 🔄 APP FLOW CHART (Screen Connections)
text
┌─────────────────┐
│  SPLASH SCREEN  │
└────────┬────────┘
         ▼
┌─────────────────┐
│ ROLE SELECTION  │
└────┬────────┬───┘
     │        │
   WORKER  SUPERVISOR
     │        │
     ▼        ▼
┌─────────────────┐
│  PHONE NUMBER   │
└────────┬────────┘
         ▼
┌─────────────────┐
│  OTP VERIFY     │
└────────┬────────┘
         │
   ┌─────┴─────┐
   ▼           ▼
[WORKER]   [SUPERVISOR]
   │           │
   ▼           ▼
┌──────────┐  ┌──────────────┐
│ WORKER   │  │ SUPERVISOR   │
│ HOME     │  │ DASHBOARD    │
└─┬────────┘  └─┬────────────┘
  │             │
  ├─► Task Selector            ├─► Worker List → Worker Detail
  │     └─► Safety Checklist   ├─► Reports
  │           └─► Risk Meter   ├─► Alerts
  │           └─► 3D Avatar    └─► Profile
  ├─► Daily Quiz
  ├─► Incident Report
  ├─► Safety Score / Profile
  └─► Notifications
________________________________________
7. 🖥️ BACKEND ARCHITECTURE
text
CLIENT (Android) 
    ↕ HTTPS / REST APIs
BACKEND (Node.js + Express)
    ↕
DATABASE (MongoDB)
    ↕
FIREBASE SERVICES (Auth + FCM + Storage)
Backend Modules
1.	Auth Module — Phone OTP via Firebase
2.	User Module — Worker/Supervisor profiles
3.	Task Module — Manages task definitions
4.	Checklist Module — Saves daily safety checks
5.	Quiz Module — Stores questions, evaluates answers
6.	Incident Module — Logs near-miss reports (with Tree ID generation)
7.	Score Module — Calculates and updates safety scores
8.	Notification Module — FCM push notifications
9.	Report Module — Generates PDF reports for supervisors
________________________________________
8. 🗄️ DATABASE SCHEMA
Collection: users
JSON
{
  "_id": "ObjectId",
  "phone": "+919876543210",
  "name": "Ramesh Kumar",
  "role": "worker | supervisor",
  "profilePic": "url",
  "supervisorId": "ObjectId (only for workers)",
  "safetyScore": 85,
  "streak": 5,
  "badges": ["Helmet Hero"],
  "createdAt": "Date",
  "lastLogin": "Date"
}
Collection: tasks
JSON
{
  "_id": "ObjectId",
  "name": "Welding",
  "riskLevel": "HIGH",
  "requiredGear": ["Helmet", "Goggles", "Gloves", "Apron"],
  "icon": "url",
  "likelyInjury": "Burns, Eye Damage"
}
Collection: safetyLogs
JSON
{
  "_id": "ObjectId",
  "userId": "ObjectId",
  "taskId": "ObjectId",
  "date": "Date",
  "checkedGear": ["Helmet", "Goggles"],
  "compliancePercent": 50,
  "riskLevel": "DANGER"
}
Collection: incidents
JSON
{
  "_id": "ObjectId",
  "treeId": "RK-2025-0012",
  "userId": "ObjectId",
  "type": "Near-Miss",
  "location": "Site A, Bangalore",
  "description": "Loose scaffolding...",
  "photo": "url",
  "severity": "Medium",
  "timestamp": "Date",
  "status": "Open | Resolved"
}
Collection: quizzes
JSON
{
  "_id": "ObjectId",
  "question": "What gear is mandatory for welding?",
  "options": ["A", "B", "C", "D"],
  "correctAnswer": 1,
  "category": "Welding"
}
Collection: quizResults
JSON
{
  "_id": "ObjectId",
  "userId": "ObjectId",
  "date": "Date",
  "score": 4,
  "total": 5,
  "pointsEarned": 20
}
________________________________________
9. 🌐 API ENDPOINTS
Authentication
Method	Endpoint	Purpose
POST	/api/auth/send-otp	Send OTP to phone
POST	/api/auth/verify-otp	Verify OTP, return JWT
POST	/api/auth/register	Save new user with role
User
Method	Endpoint	Purpose
GET	/api/user/profile	Get user profile
PUT	/api/user/profile	Update profile
GET	/api/user/score	Get safety score
Tasks & Checklist
Method	Endpoint	Purpose
GET	/api/tasks	List all tasks
POST	/api/checklist/save	Save daily checklist
GET	/api/checklist/history/:userId	Get user history
Quiz
Method	Endpoint	Purpose
GET	/api/quiz/daily	Get daily quiz
POST	/api/quiz/submit	Submit answers
Incidents
Method	Endpoint	Purpose
POST	/api/incident/report	Submit incident
GET	/api/incident/all	All incidents (Supervisor)
GET	/api/incident/:treeId	Single incident
Supervisor
Method	Endpoint	Purpose
GET	/api/supervisor/workers	List workers
GET	/api/supervisor/dashboard	Dashboard stats
POST	/api/supervisor/alert	Send FCM alert
GET	/api/supervisor/report/pdf	Generate PDF
________________________________________
10. 🔐 AUTHENTICATION FLOW (Phone + OTP)
text
1. User enters phone number
2. App calls Firebase Auth → sendOTP()
3. Firebase sends 6-digit OTP via SMS
4. User enters OTP
5. App verifies → receives Firebase ID Token
6. App sends token to backend → /api/auth/verify-otp
7. Backend verifies token with Firebase Admin SDK
8. If new user → save to DB with role
9. If existing user → load all previous data
10. Backend returns JWT + user data
11. App stores JWT in EncryptedSharedPreferences
12. Auto-login on next launch using stored JWT
________________________________________
11. 📁 PROJECT FILE STRUCTURE
Android App (Kotlin + Jetpack Compose)
text
RakshaKavach/
├── app/
│   ├── src/main/
│   │   ├── java/com/mindmatrix/rakshakavach/
│   │   │   ├── MainActivity.kt
│   │   │   ├── ui/
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   ├── Theme.kt
│   │   │   │   │   └── Type.kt
│   │   │   │   ├── screens/
│   │   │   │   │   ├── SplashScreen.kt
│   │   │   │   │   ├── RoleSelectionScreen.kt
│   │   │   │   │   ├── PhoneNumberScreen.kt
│   │   │   │   │   ├── OtpVerifyScreen.kt
│   │   │   │   │   ├── worker/
│   │   │   │   │   │   ├── WorkerHomeScreen.kt
│   │   │   │   │   │   ├── TaskSelectorScreen.kt
│   │   │   │   │   │   ├── ChecklistScreen.kt
│   │   │   │   │   │   ├── RiskMeterScreen.kt
│   │   │   │   │   │   ├── AvatarScreen.kt
│   │   │   │   │   │   ├── QuizScreen.kt
│   │   │   │   │   │   ├── IncidentReportScreen.kt
│   │   │   │   │   │   └── ProfileScreen.kt
│   │   │   │   │   └── supervisor/
│   │   │   │   │       ├── SupervisorDashboard.kt
│   │   │   │   │       ├── WorkerDetailScreen.kt
│   │   │   │   │       ├── ReportsScreen.kt
│   │   │   │   │       └── AlertsScreen.kt
│   │   │   │   └── components/
│   │   │   │       ├── RiskGauge.kt
│   │   │   │       ├── GearCheckbox.kt
│   │   │   │       └── ScoreRing.kt
│   │   │   ├── data/
│   │   │   │   ├── local/
│   │   │   │   │   ├── AppDatabase.kt
│   │   │   │   │   ├── dao/
│   │   │   │   │   └── entities/
│   │   │   │   ├── remote/
│   │   │   │   │   ├── ApiService.kt
│   │   │   │   │   └── RetrofitClient.kt
│   │   │   │   └── repository/
│   │   │   │       ├── AuthRepository.kt
│   │   │   │       ├── TaskRepository.kt
│   │   │   │       └── IncidentRepository.kt
│   │   │   ├── viewmodel/
│   │   │   │   ├── AuthViewModel.kt
│   │   │   │   ├── WorkerViewModel.kt
│   │   │   │   └── SupervisorViewModel.kt
│   │   │   ├── navigation/
│   │   │   │   └── AppNavGraph.kt
│   │   │   └── utils/
│   │   │       ├── Constants.kt
│   │   │       ├── PrefsManager.kt
│   │   │       └── NotificationHelper.kt
│   │   ├── res/
│   │   │   ├── drawable/ (icons, gear images)
│   │   │   ├── raw/ (Lottie JSON files)
│   │   │   └── values/ (colors, strings)
│   │   └── AndroidManifest.xml
│   └── build.gradle
└── google-services.json
Backend (Node.js + Express)
text
raksha-kavach-backend/
├── src/
│   ├── server.js
│   ├── config/
│   │   ├── db.js
│   │   └── firebase.js
│   ├── models/
│   │   ├── User.js
│   │   ├── Task.js
│   │   ├── SafetyLog.js
│   │   ├── Incident.js
│   │   ├── Quiz.js
│   │   └── QuizResult.js
│   ├── routes/
│   │   ├── auth.routes.js
│   │   ├── user.routes.js
│   │   ├── task.routes.js
│   │   ├── checklist.routes.js
│   │   ├── quiz.routes.js
│   │   ├── incident.routes.js
│   │   └── supervisor.routes.js
│   ├── controllers/
│   │   ├── authController.js
│   │   ├── userController.js
│   │   ├── taskController.js
│   │   ├── checklistController.js
│   │   ├── quizController.js
│   │   ├── incidentController.js
│   │   └── supervisorController.js
│   ├── middleware/
│   │   ├── authMiddleware.js
│   │   └── errorHandler.js
│   └── utils/
│       ├── treeIdGenerator.js
│       ├── scoreCalculator.js
│       └── pdfGenerator.js
├── .env
├── package.json
└── README.md
________________________________________
12. ⚙️ STEP-BY-STEP WORKING LOGIC
First Time User
1.	Open app → Splash
2.	Choose Role (Worker/Supervisor)
3.	Enter phone → Receive OTP
4.	Verify OTP → Backend creates user
5.	Land on respective dashboard
Returning User
1.	Open app → Splash
2.	JWT check → Auto-login → Direct to dashboard
3.	All previous data (score, history, incidents) loaded
Worker Daily Flow
1.	Login → Home Dashboard shows score
2.	Tap "Choose Task" → Select task (e.g., Welding)
3.	Safety Checklist appears (specific to Welding)
4.	User checks gear items
5.	Risk Meter updates live
6.	Tap "Confirm" → Avatar shown with current gear
7.	Optionally take Daily Quiz
8.	If incident occurs → Report it (gets Tree ID)
9.	Score recalculated and synced to backend
Supervisor Daily Flow
1.	Login → Dashboard shows team stats
2.	View list of workers + today's compliance
3.	Tap worker → See detailed history
4.	Send safety reminders/alerts via FCM
5.	Generate weekly PDF report
Score Calculation Logic
text
Base Score: 50
+ Full PPE Compliance: +5/day
+ Quiz Completed: +5/day
+ Quiz All Correct: +10/day
+ Streak Bonus (every 5 days): +10
- Missing PPE: -10
- Incident Reported (own fault): -5
Max: 100
Tree ID Generation
text
Format: RK-YYYY-XXXX
Example: RK-2025-0012
Auto-incremented per year, stored in DB.
________________________________________
13. ✅ FEATURES CHECKLIST
Worker Features
•	 Phone + OTP login
•	 Task selection (6 task types)
•	 Task-specific safety checklist
•	 Live Risk Meter
•	 3D/Visual Avatar with gear
•	 Daily Safety Quiz
•	 Incident Report (Near-Miss)
•	 Safety Score & streaks
•	 Badges & achievements
•	 Start-of-Day reminder notification
Supervisor Features
•	 Dashboard with team stats
•	 Worker monitoring list
•	 Individual worker detail
•	 Incident tracking
•	 PDF report generation
•	 Send alerts/reminders
•	 Analytics (graphs)
Technical Features
•	 Firebase Phone Auth
•	 Room DB (offline-first)
•	 MongoDB sync
•	 FCM Notifications
•	 Lottie Animations
•	 Bilingual (Hindi/English)
•	 High-visibility UI (Yellow/Black)
•	 Sandal/Wood accent palette
________________________________________
14. 📦 DELIVERABLES FOR ANTIGRAVITY AI
When you give this SOP to Antigravity, it will produce:
1.	Complete Android Studio Project (Kotlin + Jetpack Compose)
2.	Node.js Backend with all API endpoints
3.	MongoDB Schema Setup (with seed data)
4.	Firebase Configuration (Auth + FCM)
5.	Lottie Animation Assets integrated
6.	All 16 screens designed per UI prompts
7.	Complete navigation graph
8.	Postman Collection for APIs
9.	README.md with setup instructions
10.	Sample APK for testing

