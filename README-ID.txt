STAYAWAKE — PROTOTIPE ANDROID (SOURCE CODE)

PENTING:
Ini adalah proyek sumber Android, BUKAN APK siap instal. Lingkungan pembuatan file ini tidak memiliki Android SDK/Gradle, jadi APK belum dapat dikompilasi atau diuji di perangkat.

Cara membuka:
1. Instal Android Studio di komputer.
2. Pilih Open, lalu pilih folder StayAwake-Android.
3. Tunggu Gradle Sync.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Instal APK hasil build di perangkat Android.

Cara uji:
1. Buka StayAwake.
2. Atur waktu idle dan grace period; default 5 menit dan 2 menit.
3. Atur kode 4–8 digit.
4. Tekan Aktifkan pemantauan dan aktifkan layanan StayAwake di menu Accessibility.
5. Uji dahulu saat membuka aplikasi biasa.

BATASAN VERSI 0.1:
- Android tidak menjamin semua sentuhan/gesture dilaporkan sebagai accessibility event.
- Pemantauan ini mendeteksi event klik/fokus/teks/scroll/perubahan konten, bukan setiap sentuhan fisik.
- Peluncuran layar konfirmasi dari layanan latar belakang dapat dibatasi versi Android/perangkat tertentu.
- Penghemat baterai/OEM dapat menghentikan layanan.
- Alarm memerlukan izin notifikasi dan dapat dipengaruhi pengaturan volume/DND.
- Accessibility service memiliki akses sensitif. Aktifkan hanya jika memahami izinnya; versi ini tidak mengirim data ke server.
- Jangan mengandalkan prototipe ini sebagai alarm keselamatan atau pengganti tidur yang cukup.

Proyek ini adalah prototipe awal dan perlu diuji serta diperbaiki sebelum pemakaian rutin.

BUILD APK TANPA ANDROID STUDIO (GITHUB ACTIONS):
1. Ekstrak ZIP di komputer.
2. Buat repository GitHub baru dan upload seluruh isi folder proyek ke branch main.
3. Buka tab Actions pada repository. Jika diminta, aktifkan Actions.
4. Pilih workflow "Build StayAwake APK", lalu tekan Run workflow.
5. Setelah selesai, buka hasil run dan unduh artifact "StayAwake-debug-apk".
6. Ekstrak artifact; file app-debug.apk adalah APK debug untuk uji coba.

Catatan: langkah GitHub membutuhkan akun GitHub dan upload repository secara manual. Aku tidak bisa mengakses akun GitHub atau mengunggah proyek ke akunmu dari sini.
