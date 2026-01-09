# MailMyNotes

A secure Chrome Extension for sending notes and files without logging in, powered by a Spring Boot backend.

## Prerequisites
1. **Java 17+** installed.
2. **Maven** installed.
3. **SMTP Credentials** (e.g., Gmail App Password).

## Setup Instructions

### 1. Configure Backend
Open `backend/src/main/resources/application.properties` and update the mail settings:

```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

> **Important**: Do NOT use your personal Gmail password.
> 1. Go to your [Google Account Security Settings](https://myaccount.google.com/security).
> 2. Enable **2-Step Verification** if not already on.
> 3. Search for "App Passwords" in the search bar.
> 4. Create a new App Password (name it "MailMyNotes").
> 5. Use that 16-character code as the password above.


### 2. Run Backend
Navigate to the `backend` directory and run:

```bash
cd backend
mvn spring-boot:run
```
The server will start at `http://localhost:8080`.

### 3. Load Extension
1. Open Chrome and go to `chrome://extensions`.
2. Enable **Developer mode** (top right).
3. Click **Load unpacked**.
4. Select the `extension` folder from this project.

## Usage
1. Click the **MailMyNotes** icon in your browser toolbar.
2. The popup will open (loading the UI from your local backend).
3. Enter the receiver's email, write a note, and attach up to 3 files.
4. Click **Send Securely**.
