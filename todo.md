# Work Hour Tracker: Backend Feature List

This document outlines the necessary data models, API endpoints, and business logic for the backend to support the Work Hour Tracker application.

---

## 1. User & Authentication

*   **Data Model (`User`):**
    *   `id`: Primary Key
    *   `email`: String (unique)
    *   `name`: String
    *   `auth_provider`: Enum ('google', 'apple')
    *   `created_at`, `updated_at`: Timestamps

*   **Functionality:**
    *   **Authentication:**
        *   Implement token-based authentication (e.g., JWT).
        *   Endpoint to handle user creation/login via OAuth providers (Google, Apple). The endpoint should receive a provider token and return a JWT for our application.
    *   **User Management:**
        *   Endpoint to fetch the profile of the currently authenticated user.
        *   Endpoint for a user to delete their own account and all associated data (cascading delete).

---

## 2. Jobs

*   **Data Model (`Job`):**
    *   `id`: Primary Key
    *   `user_id`: Foreign Key to `User`
    *   `name`: String
    *   `rate`: Decimal (for hourly pay)
    *   `color`: String (for frontend display)
    *   `created_at`, `updated_at`: Timestamps

*   **Functionality:**
    *   **Adding:** Create a new job associated with the authenticated user.
    *   **Listing:** Retrieve all jobs for the authenticated user.
    *   **Editing:** Update a job's `name` and `rate`.
    *   **Deletion:**
        *   When a job is deleted, all associated `Shifts` and `PastIncomes` should **not** be deleted. Instead, their `job_id` field should be set to `null`. This preserves historical earnings data while correctly disassociating it from the deleted job.

---

## 3. Shifts & Time Tracking

*   **Data Model (`Shift`):**
    *   `id`: Primary Key
    *   `user_id`: Foreign Key to `User`
    *   `job_id`: Foreign Key to `Job` (nullable)
    *   `start_time`: DateTime
    *   `end_time`: DateTime (nullable, indicates an active shift if null)
    *   `created_at`, `updated_at`: Timestamps

*   **Data Model (`Break`):**
    *   `id`: Primary Key
    *   `shift_id`: Foreign Key to `Shift`
    *   `start_time`: DateTime
    *   `end_time`: DateTime (nullable, indicates an active break if null)
    *   `is_paid`: Boolean
    *   `created_at`, `updated_at`: Timestamps

*   **Functionality:**
    *   **Clock-In/Clock-Out:**
        *   **Clock In:** Create a new `Shift` with a `start_time` and a `null` `end_time`. A user cannot have more than one active shift.
        *   **Clock Out:** Update the active shift by setting its `end_time`. If there is an active `Break`, it must also be ended.
    *   **Break Management:**
        *   **Start Break:** Create a `Break` associated with the active `Shift`. A shift cannot have more than one active break.
        *   **End Break:** Update the active `Break` by setting its `end_time`.
    *   **Manual Entry:** Endpoint to create a completed `Shift` with a defined `start_time` and `end_time`.
    *   **Listing:** Retrieve all shifts for the user, with pagination and date-range filtering.
    *   **Deletion:** Allow a single shift to be deleted.

---

## 4. Past Income

*   **Data Model (`PastIncome`):**
    *   `id`: Primary Key
    *   `user_id`: Foreign Key to `User`
    *   `job_id`: Foreign Key to `Job` (nullable)
    *   `amount`: Decimal
    *   `date`: Date
    *   `description`: String
    *   `entry_type`: Enum ('day', 'month')
    *   `created_at`, `updated_at`: Timestamps

*   **Functionality:**
    *   **Adding:** Create a new `PastIncome` entry.
    *   **Listing:** Retrieve all past income entries for the user.
    *   **Editing:** Update any field of a past income entry.
    *   **Deletion:** Allow a single past income entry to be deleted.

---

## 5. Settings

*   **Data Model (`UserSettings`):**
    *   `user_id`: Foreign Key to `User` (Primary Key)
    *   `theme`: Enum ('dark', 'light')
    *   `currency`: String (e.g., '$', '€')
    *   `overtime_threshold`: Integer (hours)
    *   `overtime_multiplier`: Decimal

*   **Functionality:**
    *   **Get Settings:** Retrieve the settings for the authenticated user. If none exist, return a default set.
    *   **Update Settings:** Update one or more settings for the user (UPSERT operation).

---

## 6. Statistics & Dashboard (Calculation Endpoints)

*   These endpoints are crucial for offloading complex calculations from the client. They should read data and return computed results.
*   **Functionality:**
    *   **Dashboard Summary:**
        *   An endpoint that calculates and returns totals (earnings, hours worked) for the "Last 7 Days" and "This Month".
    *   **Statistics View:**
        *   **Stat Cards:** An endpoint to calculate and return "Total Earnings (all time)", "Today's Earnings", and "Projected Monthly Earnings".
        *   **Charts:** An endpoint that accepts a `period` parameter (`weekly`, `monthly`, `yearly`) and returns an array of aggregated earnings data suitable for a bar chart. This involves grouping all `Shifts` and `PastIncomes` by day, month, or year and summing the earnings. All earnings calculations must use the user's `overtime_threshold` and `overtime_multiplier` from their settings.

---

## 7. Data Management

*   **Functionality:**
    *   **Export Data:** An endpoint that fetches all of a user's data (`Jobs`, `Shifts`, `Breaks`, `PastIncomes`) and returns it as a single JSON object.
    *   **Import Data:** An endpoint that accepts a JSON file. It should perform validation and then bulk-insert the data, handling potential conflicts and associating it with the authenticated user.
    *   **Clear All Data:** An endpoint to delete all `Jobs`, `Shifts`, `Breaks`, and `PastIncomes` for a user without deleting the user account itself.
