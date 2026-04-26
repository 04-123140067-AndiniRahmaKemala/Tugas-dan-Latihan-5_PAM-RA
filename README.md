# My Notes & Profile App - Andinirhm ✨

Aplikasi manajemen catatan (Notes App) dan profil pribadi yang modern, interaktif, dan fungsional. Dikembangkan menggunakan **Compose Multiplatform** untuk memenuhi tugas praktikum navigasi dan manajemen state.

---

## 📝 Deskripsi Tugas (Minggu 5)
Proyek ini mengimplementasikan fitur navigasi kompleks dan manajemen data catatan dengan rincian:

### 1. LATIHAN 1: NAVIGASI DASAR
- [x] Setup `NavController` & `NavHost`.
- [x] Implementasi navigasi Home → Detail.
- [x] Fitur Back navigation menggunakan `popBackStack()`.

### 2. LATIHAN 2: NAVIGASI DENGAN ARGUMENT
- [x] Penggunaan `Sealed Class` untuk rute yang aman.
- [x] Passing `noteId` dari List ke Detail screen.
- [x] Setup `navArgument` dengan tipe data `Int`.

### 3. LATIHAN 3: BOTTOM NAVIGATION
- [x] Implementasi 3 Tab utama: **Notes**, **Favorites**, dan **Profile**.
- [x] Sinkronisasi `currentBackStackEntry` dengan status aktif item menu.
- [x] Penggunaan `Scaffold` untuk menampung `NavigationBar`.

### 4. TUGAS PRAKTIKUM MINGGU 5 (Notes App)
- [x] **Notes List & Detail**: Navigasi lancar dengan argumen.
- [x] **Floating Action Button**: Navigasi ke Add Note screen.
- [x] **Add & Edit Note**: Form lengkap untuk membuat dan mengubah catatan.
- [x] **Favorites System**: Menandai catatan penting dan menampilkannya di tab khusus.
- [x] **Delete Note**: Menghapus catatan langsung dari layar detail.

---

## ✨ Fitur Unggulan & Modern UI
1. **Modern Search Bar**: Cari catatan Anda secara instan berdasarkan judul atau isi.
2. **Category Filtering**: Kelola catatan dengan kategori (Work, Education, Personal, General) menggunakan *Filter Chips* yang interaktif.
3. **Estetika Pastel (Cute UI)**: Mempertahankan warna asli yang lembut dengan desain kartu yang lebih membulat (*extra rounded 24dp*).
4. **Dynamic Profile Header**: Header profil dengan latar belakang *gradient* dan integrasi ke dalam sistem navigasi tab.
5. **Real-time Data Updates**: Sinkronisasi data antara layar tambah/edit dan daftar utama menggunakan `StateFlow` dan pola **MVVM**.
6. **Automatic Timestamps**: Mencatat waktu pembuatan catatan secara otomatis untuk pelacakan yang lebih baik.

---

## 📸 Screenshots
| Notes & Search | Favorites Tab | Tambah Notes |
| <img width="332" height="720" alt="Screenshot 2026-04-26 173742" src="https://github.com/user-attachments/assets/ffdac0f1-ffac-4e1d-b94a-18e15b86a4ed" /> <img width="334" height="718" alt="Screenshot 2026-04-26 174235" src="https://github.com/user-attachments/assets/02989e92-a849-4d5d-9583-45cf494145ca" />
>
 | <img width="328" height="717" alt="Screenshot 2026-04-26 173836" src="https://github.com/user-attachments/assets/46a5ff8e-db4c-4223-8675-2d321d3313b6" />
 | <img width="329" height="717" alt="Screenshot 2026-04-26 173607" src="https://github.com/user-attachments/assets/d354d7c0-4971-4ff7-9349-3968694d57a9" />
 |
| *(Preview List)* | *(Preview Favorit)* | *(Preview Edit)* |

---

## 🛠️ Teknologi & Arsitektur
- **Jetpack Compose / Compose Multiplatform**
- **Navigation Component**: Pengelolaan alur antar layar.
- **MVVM Pattern**: Pemisahan logika via `NotesViewModel` dan `ProfileViewModel`.
- **Material Design 3 (M3)**: Penggunaan `LargeTopAppBar`, `NavigationBar`, dan `ExtendedFAB`.

## 📂 Struktur Proyek
- `org.tugas3.project.data`: Model data `Note` dan `ProfileUiState`.
- `org.tugas3.project.viewmodel`: Logika manajemen catatan dan profil.
- `org.tugas3.project.ui`: 
    - `Navigation.kt`: Definisi rute dan rute navigasi bawah.
    - `Screens.kt`: Implementasi UI semua layar (Notes, Detail, Add/Edit, Favorites, Profile).
- `App.kt`: Konfigurasi `NavHost`, Tema, dan `MainScreen`.

---
**Dibuat oleh:** Andinirhm 🌸
**Matakuliah:** Pengembangan Aplikasi Mobile (PAM)
