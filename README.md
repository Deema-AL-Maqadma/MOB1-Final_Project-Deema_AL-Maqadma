# LexiconShelf - Multi-Domain Book Vault Showcase

**Course:** Mobile App Development 1 (ITNM3315)  
**Instructor:** Eng. Ibrahim O. I. Kaware  
**Student Name:** Deema Al-Maqadma  
**Institution:** Al-Aqsa University  
**Repository Name:** LexiconShelf  

## Project Overview
LexiconShelf is a modern, high-performance Native Android application developed in Java. It manages books across six domains (*Technology, Medicine, Psychology, Philosophy, Faith, Literature*) with local cover drawables, pre-populated Room storage, CRUD operations, soft-delete restore flow, and full Day/Night adaptive theming.

## Visual Showcase & Previews
### Light Mode Mockup
![LexiconShelf Light Mode Mockup.jpeg](https://github.com/Deema-AL-Maqadma/MOB1-Final_Project-Deema_AL-Maqadma/blob/master/LexiconShelf%20Light%20Mode%20Mockup.jpeg)

### Dark Mode Mockup
![[LexiconShelf Dark Mode Mockup]](https://github.com/Deema-AL-Maqadma/MOB1-Final_Project-Deema_AL-Maqadma/blob/master/LexiconShelf%20Dark%20Mode%20Mockup.jpeg)

## Implemented Features & Architecture (Criteria Met)
1. **Dynamic RecyclerView & Dual Layout Modes (Core)**
   - Uses `RecyclerView` with `LinearLayoutManager` and `GridLayoutManager` (2 columns).
   - Persists the user's selected layout mode (`Linear` / `Grid`) using `SharedPreferences` (`LayoutPrefsManager`).
2. **Responsive CardView Item Layout (Core)**
   - Each book card uses `MaterialCardView` and `ConstraintLayout` with safe margins, cover frame, title, author, category badge, reading status, and rating.
3. **Pre-Populated Multi-Domain Dataset (Core)**
   - Seeded with 17 local cover assets in `res/drawable` across Technology, Medicine, Psychology, Philosophy, Faith, and Literature.
4. **Activities, Explicit & Implicit Intents (Core)**
   - `MainActivity` -> `BookDetailsActivity` (via explicit `EXTRA_BOOK_ID` intent) -> `AddEditBookActivity` (create/edit) -> `TrashActivity` (restore/permanent delete).
   - Implicit intents for opening the book's reference URL (`ACTION_VIEW`) and sharing book details/notes (`ACTION_SEND`).
5. **Room Database & Modern MVVM Architecture (Mandatory)**
   - `BookEntity`, `BookDao`, `LexiconDatabase`, `BookRepository`, `BookViewModel`, and `LiveData` observation so UI updates automatically without direct DB access in Activities.
6. **Delete Confirmation & Soft-Delete Recovery**
   - `AlertDialog` confirmation before moving books to Trash (`isDeleted = 1`), with restore and permanent-delete actions in `TrashActivity`.
7. **Adaptive Day/Night Theming**
   - Semantic color tokens across `res/values/colors.xml` and `res/values-night/colors.xml` (Navy `#1B2342` / `#1D274D`, Purple `#5B3FA6` / `#9D85F2`, and neutral surfaces).

## Setup & Build Instructions
1. Clone the repository and open it in **Android Studio**.
2. Run **Gradle Sync** (`File > Sync Project with Gradle Files`).
3. Build and run on a device/emulator (`minSdk 24+`), or generate the APK via **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

## Official Submission Deliverables
- **APK Release:** [Download LexiconShelf APK]([../../releases](https://github.com/Deema-AL-Maqadma/MOB1-Final_Project-Deema_AL-Maqadma/releases/download/v1.0.0/app-debug.apk))
- **Demonstration Video (8–10 min):** `ADD_VIDEO_LINK_HERE`

## Environment & Tools
- **Language:** Java
- **UI Architecture:** Declarative XML (`RecyclerView`, `MaterialCardView`, `ConstraintLayout`, `MaterialComponents`)
- **Persistence:** Room Database + `LiveData` + `ViewModel` + `SharedPreferences`
- **Target Device:** Xiaomi Redmi Note 12 (Android 14/15)
- **Build System:** Gradle (Module-level dependency configuration)
