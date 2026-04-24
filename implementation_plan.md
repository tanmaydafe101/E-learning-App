# Android E-learning Application Plan

This document outlines the architecture, navigation flow, and components to extend your basic Android project into a complete E-learning UI application with dummy data. We will focus extensively on Material Design, dark+blue aesthetics, structured beginner-friendly code, and complete user flows for both Students and Teachers.

## Proposed Application Flow

1. **SplashActivity** -> Delays for 2 seconds and goes to `RoleSelectionActivity`.
2. **RoleSelectionActivity** -> User chooses between "Student" or "Teacher". The selection is passed as an intent extra to `LoginActivity` & `RegisterActivity`.
3. **LoginActivity** -> Authenticative dummy logic. On success, routes to respective Dashboard based on role.
4. **RegisterActivity** -> Dummy registration, leads back to Login or straight to Dashboard.

### Student Dashboard Architecture

We will implement a `StudentDashboardActivity` featuring a clean grid (`CardView` + `GridLayout` or `LinearLayout` holding `CardViews`) with the following sections (each navigating to a new Activity):
- **Live Lectures (`StudentLiveActivity`)**: A mock UI for viewing a current or upcoming live stream layout.
- **Recorded Lectures (`StudentRecordedActivity`)**: A `RecyclerView` listing recorded classes with thumbnails. Clicking one opens a simulated Video Player UI (`VideoPlayerActivity`).
- **Notes (`StudentNotesActivity`)**: A `RecyclerView` showing PDF icons and topic names.
- **Assignments (`StudentAssignmentsActivity`)**: Displays pending vs submitted assignments.
- **Tests (`StudentTestsActivity`)**: Shows a list of available mock tests.
- **Results (`StudentResultsActivity`)**: Displays dummy scores.

### Teacher Dashboard Architecture

A `TeacherDashboardActivity` using a similar grid layout but different functions:
- **Conduct Live Lecture (`TeacherConductLiveActivity`)**: A form to setup and "start" a live session.
- **Upload Recorded Session (`TeacherUploadLectureActivity`)**: UI to select file, input title/description, and "Upload".
- **Upload Assignments (`TeacherUploadAssignmentActivity`)**: A detailed form for assignment creation.
- **Check Assignments (`TeacherCheckAssignmentsActivity`)**: `RecyclerView` of submissions by students.
- **Create Tests (`TeacherCreateTestActivity`)**: Form to add quiz questions.

## Theming & Resources

- **Colors**: Implement a modern dark-blue color palette.
  - Background: Very dark blue (e.g., `#0F172A`)
  - Primary: Vibrant blue (e.g., `#3B82F6`)
  - Surface: Dark card color (e.g., `#1E293B`)
- **Themes**: Configure `themes.xml` (night & day) to utilize this custom dark theme as default.
- **Layouts**: Use `ConstraintLayout` and `CardView` extensively. Round the corners, apply subtle elevations.

## Important Note

This architecture prioritizes being **beginner-friendly**. As such, we will use individual `Activity` classes for different screens rather than complex nested `Fragments` or `Navigation Component`. This makes understanding the code and intents straightforward. Dummy data models (like `Course`, `Video`, `Assignment`) will be crafted inside the adapters or specific activities.

## Verification Plan

- **Code Review**: I will add all the mentioned layout files (`res/layout/`) and source files (`java/com/.../`).
- **Build**: We can compile and build `gradlew assembleDebug` to verify no errors exist.
- **Visuals**: Review the UI rendering.

## User Review Required

> [!IMPORTANT]
> - Do you prefer using **Fragments** with a Bottom Navigation Bar for the main Dashboard, or a **Grid Menu of CardViews** inside a single Dashboard Activity for navigation? Grid Menu + Activities is generally easier for beginners to digest, but Bottom Nav is slightly more modern. I've designed the plan around a Grid Menu of Activities.
> - Please confirm the package name we are using (`com.example.e_learningapp`) and if you have any preferred icons, or if I should use standard Material Icons and shapes.
