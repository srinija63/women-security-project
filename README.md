# SecureShe — Women Safety & Accident Detection System

An Android application that monitors real-time sensor data to detect possible accidents and automatically alerts emergency contacts, ambulance drivers, hospitals, and police with live GPS location.

**Repository:** [github.com/srinija63/women-security-project](https://github.com/srinija63/women-security-project)

---

## Overview

SecureShe (internal name: *Accident Detection System*) is a personal safety app designed for travelers — especially useful for women traveling alone. When the user starts tracking, the app continuously reads phone sensors. If a potential accident is detected, a 30-second alarm allows the user to cancel false positives. If not cancelled, the app automatically sends SMS alerts and logs the incident on Firebase for admin monitoring.

---

## Features

- **User registration & authentication** — Firebase Auth with email/password and password reset
- **Emergency profile** — Blood group, address, and three emergency contact numbers
- **Real-time accident detection** — Multi-sensor fusion (accelerometer, GPS speed, microphone, weather pressure)
- **False-alarm protection** — 30-second countdown before alerts are sent
- **Automatic SMS alerts** — Sends victim details and Google Maps GPS link to contacts and ambulance drivers
- **Ambulance coordination** — Drivers reply `YES` via SMS; first responder is recorded, others are notified
- **Admin dashboard** — Hospital, police, and ambulance roles can view pending/all incidents and mark them as safe
- **Live GPS tracking** — Location, speed, and address resolution during active tracking

---

## User Roles

| Role | Login | Capabilities |
|------|-------|--------------|
| **Regular user** | Firebase email/password | Register, update profile, start/stop tracking |
| **Hospital** | Email containing `hospital` | View accidents, mark as safe, open GPS in Maps |
| **Police** | Email containing `police` | View pending/all accidents |
| **Ambulance** | Email containing `ambulance` | View pending accidents, respond via SMS |

---

## Accident Detection

The app combines four inputs to reduce false positives:

| Source | Measurement | Threshold |
|--------|-------------|-----------|
| Accelerometer | G-force (impact) | ≥ 1.99g |
| GPS | Speed | ≥ 24 km/h |
| Microphone | Sound level | ≥ 80 dB |
| OpenWeatherMap API | Atmospheric pressure | ≥ 1010 hPa |

Detection uses a weighted multi-sensor formula — an incident is flagged only when several signals align, not from a single spike.

---

## Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java |
| Platform | Android SDK (minSdk 16, targetSdk 30) |
| Build | Gradle 4.1.3 |
| Authentication | Firebase Auth |
| Database | Firebase Firestore, Firebase Realtime Database |
| Location | Google Play Services Location, Geocoder |
| Networking | Volley, SmsManager |
| UI | Material Design, Navigation Component, RecyclerView, Glide |
| Local storage | SharedPreferences, Gson |

---

## Project Structure

```
app/src/main/java/com/example/accidentdetectionsystem/
├── Login_Activity.java          # Login & role routing
├── Register_Activity.java       # User registration
├── MainActivity.java            # Main drawer navigation
├── AdminActivity.java           # Hospital / police / ambulance dashboard
├── ListAccidentActivity.java    # Accident list (RecyclerView)
├── HomeFragment.java            # Core tracking & detection logic
├── ProfileFragment.java         # Emergency profile management
├── MyReceiver.java              # Incoming SMS handler (ambulance replies)
├── PendingAccidentAdapter.java  # Admin accident list adapter
└── ui/home/HospitalData.java    # Hospital & driver data loader
```

---

## Firebase Data Model

**Firestore**

- `users/{userId}` — Profile, blood group, emergency contacts
- `hospital Details/{id}` — Hospital information
- `Drivers Details/{hospitalId}/Drivers/{id}` — Ambulance driver details
- `accident detected/{hospitalKey}` — Confirmed pickup records

**Realtime Database**

- `Accidents/{key}` — Live incident records (status: `Pending` / `Safe`)

---

## Permissions

The app requires:

- `INTERNET`
- `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION`
- `RECORD_AUDIO`
- `SEND_SMS` / `RECEIVE_SMS` / `READ_SMS`
- `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE`

---

## Setup

### Prerequisites

- Android Studio (Arctic Fox or later recommended)
- JDK 8+
- A Firebase project with Auth, Firestore, and Realtime Database enabled
- `google-services.json` placed in `app/`

### Run locally

1. Clone the repository:
   ```bash
   git clone https://github.com/srinija63/women-security-project.git
   cd women-security-project
   ```

2. Open the project in Android Studio.

3. Add your Firebase `google-services.json` to the `app/` directory.

4. Configure Firestore collections (`users`, `hospital Details`, `Drivers Details`) and Realtime Database rules.

5. Build and run on a physical device (sensors, GPS, and SMS require real hardware).

```bash
./gradlew assembleDebug
```

---

## Application Flow

```
Splash → Login/Register → Profile Setup → Start Tracking
                                              ↓
                                    Sensor Monitoring
                                              ↓
                                    Accident Detected?
                                         ↓         ↓
                                       No          Yes → 30s Alarm
                                         ↓                    ↓
                                    Continue          Cancel / Send Alerts
                                                           ↓
                                              SMS + Firebase + Admin View
```

---

## Screens

- Splash screen
- Login & registration
- Home (tracking dashboard with live sensor readings)
- Profile (emergency details)
- Reset password
- Admin dashboard (recent & all accidents)

---

## Known Limitations

- Admin roles are determined by email keywords rather than Firebase custom claims
- Weather pressure is fetched for a fixed city (Bangalore) instead of device location
- Tracking stops when the app is backgrounded (no foreground service)
- API keys are embedded in source — use environment config or a backend proxy for production

---

## License

This project is provided as-is for educational and safety-awareness purposes. Contact the repository owner for licensing details.

---

## Author

**srinija63** — [GitHub](https://github.com/srinija63)
