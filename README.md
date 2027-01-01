# UPGB HRMS — Android starter project

- App title: UPGB HRMS
- Package: `com.upgb.hrms`
- Theme: bank blue and leaf green
- Uses the supplied Uttar Pradesh Gramin Bank logo in the login screen and supplied leaf mark on the dashboard.
- Includes employee login UI and dashboard modules: Personal Details, Family Details, Salary Account, Salary Slip, Salary & Tax, NPS, Nominee, Service, Leave, HRMS Requests, Documents, Notifications.
- Attendance is intentionally excluded.
- Salary Slip screen has Month + Year selection, Download action placement, and preview area.

## Important integration status
This is a UI starter/prototype, not a production banking HRMS connection. Login is currently a demo transition and Download/Preview are placeholders. Real employee authentication, employee-wise data, salary PDF retrieval, leave/request APIs, and secure backend must be supplied or authorized by UPGB. Do not enter real employee credentials into this prototype.

## Build
Open this folder in Android Studio (JDK 17, Android SDK 35), allow Gradle sync, then Build > Build APK(s).

## Build APK with GitHub Actions
1. Create a new **private** GitHub repository.
2. Upload/push the contents of this project folder to the repository (the `.github/workflows/android-apk.yml` file must be included).
3. Open the repository's **Actions** tab and select **Build UPGB HRMS APK**.
4. Run **Run workflow** (or push to `main`/`master`).
5. When the run succeeds, open that run and download **UPGB-HRMS-debug-apk** under Artifacts. It contains `app-debug.apk`.

The demo login currently accepts Employee ID `112933` and the demo password supplied by the user. This is hardcoded in the prototype and is NOT secure authentication. Do not publish this demo build or use real bank data. Replace it with an authorized backend login before wider distribution.


## Personal demo salary-slip archive

This demo build bundles 81 original one-page salary-slip PDFs supplied by the user, from February 2020 through November 2026. May 2022 is not present in the supplied 81-page PDF and is intentionally not fabricated. The Salary Slip screen lets the user select an available month/year, export that original PDF using Android's document picker, and open it in an installed PDF viewer.

**Privacy warning:** these PDFs contain personal payroll and bank-account information. Do not push this build to a public GitHub repository or distribute the APK publicly. Keep the repository private and share the APK only with authorized people. This embedded archive is a local demo feature, not secure multi-employee HRMS authentication or a bank-authorized backend.
