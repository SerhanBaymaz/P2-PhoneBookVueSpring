# PhoneBook Frontend

Vue.js 3 tabanlı modern telefon rehberi uygulaması.

## 🛠️ Teknolojiler

- **Vue.js 3** (Composition API)
- **TypeScript**
- **Vite** (Build tool)
- **Vue Router 4**
- **Axios** (HTTP client)
- **Docker** & **Nginx**

## 📁 Proje Yapısı

```
frontend/
├── src/
│   ├── api/
│   │   └── phoneBookApi.ts       # API servisi (Axios)
│   ├── components/
│   │   ├── SideMenu.vue          # Sol menü navigasyonu
│   │   ├── AddRecord.vue         # Yeni kayıt ekleme formu
│   │   ├── DeleteRecord.vue      # Kayıt silme (isim/telefon)
│   │   ├── ListRecords.vue       # Tüm kayıtları listeleme
│   │   └── SearchRecords.vue     # Kayıt arama
│   ├── router/
│   │   └── index.ts              # Vue Router yapılandırması
│   ├── types/
│   │   └── PhoneBookEntry.ts     # TypeScript arayüzleri
│   ├── views/
│   │   ├── EntityManagement.vue  # Tab tabanlı yönetim sayfası
│   │   └── WebServiceOperations.vue  # API işlemleri sayfası
│   ├── App.vue                   # Ana uygulama bileşeni
│   ├── main.ts                   # Uygulama giriş noktası
│   └── style.css                 # Global stiller
├── public/                       # Statik dosyalar
├── .env                          # Geliştirme ortamı değişkenleri
├── .env.production               # Üretim ortamı değişkenleri
├── Dockerfile                    # Docker build dosyası
├── nginx.conf                    # Nginx yapılandırması
├── package.json                  # Bağımlılıklar
├── vite.config.ts                # Vite yapılandırması
└── README.md
```

## 🚀 Hızlı Başlangıç

### Docker ile Çalıştırma (Önerilen)

Ana dizinde:
```bash
# Tüm servisleri başlat (PostgreSQL, Backend, Frontend)
docker-compose up -d --build

# Frontend'e eriş
open http://localhost:3000
```

### Lokal Geliştirme

#### 1. Bağımlılıkları Yükle
```bash
cd frontend
npm install
```

#### 2. Geliştirme Sunucusunu Başlat
```bash
npm run dev
```

Uygulama http://localhost:3000 adresinde çalışacaktır.

#### 3. Üretim Build'i Oluştur
```bash
npm run build
```

#### 4. Build'i Önizle
```bash
npm run preview
```

## 📱 Özellikler

### Sol Menü Navigasyonu
- **Entity Management** - Tab tabanlı kayıt yönetimi
- **Web Service Operations** - API endpoint'leri ve işlemler

### Kayıt İşlemleri

| İşlem | Açıklama |
|-------|----------|
| ➕ **Add Record** | Yeni kayıt ekleme (Ad, Soyad, Yaş, Email, Telefon) |
| 🗑️ **Delete Record** | İsim veya telefon numarasına göre silme |
| 📋 **List Records** | Tüm kayıtları tablo formatında görüntüleme |
| 🔍 **Search Records** | İsim, soyisim veya telefona göre arama |

## 🔧 Yapılandırma

### Environment Variables

| Değişken | Varsayılan | Açıklama |
|----------|------------|----------|
| `VITE_API_URL` | `http://localhost:8080/api` | Backend API URL'i |

### Geliştirme (.env)
```env
VITE_API_URL=http://localhost:8080/api
```

### Üretim (.env.production)
```env
VITE_API_URL=/api
```

## 📡 API Entegrasyonu

Frontend, aşağıdaki backend endpoint'lerini kullanır:

| Method | Endpoint | Açıklama |
|--------|----------|----------|
| `POST` | `/api/entity/add` | Yeni kayıt ekle |
| `GET` | `/api/entity/list` | Tüm kayıtları listele |
| `GET` | `/api/entity/search/{name}` | İsme göre ara |
| `GET` | `/api/entity/search?query=` | Genel arama |
| `PUT` | `/api/entity/{id}` | Kayıt güncelle |
| `DELETE` | `/api/entity/{id}` | ID ile sil |
| `DELETE` | `/api/entity/delete/{name}` | İsme göre sil |
| `DELETE` | `/api/entity/delete/phone/{phone}` | Telefona göre sil |

## 🐳 Docker

### Sadece Frontend Image Build
```bash
cd frontend
docker build -t phonebook-frontend .
```

### Docker Container Çalıştır
```bash
docker run -p 3000:80 phonebook-frontend
```

### Nginx Yapılandırması

Frontend, nginx üzerinden çalışır ve:
- `/api/*` isteklerini backend'e proxy'ler
- Vue Router için SPA fallback sağlar
- Statik dosyaları cache'ler
- Gzip sıkıştırma uygular

## 🎨 Bileşen Yapısı

```
App.vue
├── SideMenu.vue (Sol navigasyon)
└── <router-view>
    ├── EntityManagement.vue
    │   ├── AddRecord.vue
    │   ├── DeleteRecord.vue
    │   ├── ListRecords.vue
    │   └── SearchRecords.vue
    │
    └── WebServiceOperations.vue
        ├── AddRecord.vue
        ├── DeleteRecord.vue
        ├── ListRecords.vue
        └── SearchRecords.vue
```

## 📦 Scripts

| Script | Açıklama |
|--------|----------|
| `npm run dev` | Geliştirme sunucusunu başlat |
| `npm run build` | Üretim build'i oluştur |
| `npm run preview` | Üretim build'ini önizle |

## 🌐 Tarayıcı Desteği

- Chrome (son 2 sürüm)
- Firefox (son 2 sürüm)
- Safari (son 2 sürüm)
- Edge (son 2 sürüm)

## 📄 Lisans

Bu proje eğitim amaçlı oluşturulmuştur.
