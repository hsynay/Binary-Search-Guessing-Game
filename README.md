# Binary Search Guessing Game 🔢

Bu program, kullanıcının 1 ile 1000 arasında tuttuğu bir sayıyı **Binary Search** algoritması kullanarak en verimli şekilde tahmin eder.

## 🚀 Algoritma Mantığı
Program, rastgele tahminler yapmak yerine her seferinde mevcut aralığın tam orta noktasını ($mid = \frac{low + high}{2}$) seçer. Bu sayede her hatalı tahminde arama alanını %50 oranında daraltır.

- **Zaman Karmaşıklığı:** $O(\log n)$
- **Maksimum Hamle Sayısı:** 1000 için $\approx 10$ hamle.

## 🛠️ Kullanılan Teknolojiler
- **Dil:** Java
- **Girdi Yönetimi:** `Scanner` sınıfı
- **Mantık:** İteratif Binary Search
