# PhoneBook Backend API

Spring Boot tabanlı RESTful API - Telefon Rehberi Uygulaması

## 🛠️ Teknolojiler

- **Java 17**
- **Spring Boot 4.0.2**
- **Spring Data JPA (Hibernate)**
- **PostgreSQL 16**
- **Swagger/OpenAPI (springdoc-openapi)**
- **Lombok**
- **Docker**

## 📁 Proje Yapısı

```
backend/
├── src/main/java/com/example/phonebook/
│   ├── PhonebookApplication.java       # Ana uygulama sınıfı
│   ├── config/
│   │   ├── CorsConfig.java             # CORS yapılandırması
│   │   ├── DataInitializer.java        # Başlangıç verileri
│   │   └── OpenApiConfig.java          # Swagger yapılandırması
│   ├── controller/
│   │   └── PhoneBookController.java    # REST API endpoints
│   ├── dto/
│   │   ├── ApiResponse.java            # Genel API yanıt modeli
│   │   └── PhoneBookEntryDto.java      # Veri transfer objesi
│   ├── exception/
│   │   ├── DuplicateEntryException.java
│   │   ├── GlobalExceptionHandler.java # Merkezi hata yönetimi
│   │   └── ResourceNotFoundException.java
│   ├── model/
│   │   └── PhoneBookEntry.java         # JPA Entity
│   ├── repository/
│   │   └── PhoneBookRepository.java    # JPA Repository
│   └── service/
│       ├── PhoneBookService.java       # Servis interface
│       └── PhoneBookServiceImpl.java   # Servis implementasyonu
├── src/main/resources/
│   └── application.properties          # Uygulama yapılandırması
├── Dockerfile                          # Docker build dosyası
├── pom.xml                             # Maven bağımlılıkları
└── README.md
```

## 🚀 Hızlı Başlangıç

### Docker ile Çalıştırma (Önerilen)

Ana dizinde:
```bash
# PostgreSQL ve Backend'i birlikte başlat
docker-compose up -d --build

# Logları görüntüle
docker logs phonebook-backend -f

# Servisleri durdur
docker-compose down
```

### Lokal Geliştirme

#### 1. PostgreSQL Başlat
```bash
# Sadece PostgreSQL'i başlat
docker-compose up -d postgres
```

#### 2. Backend'i Çalıştır
```bash
cd backend
./mvnw spring-boot:run
```

Windows için:
```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

## 📡 API Endpoints

| Method | Endpoint | Açıklama |
|--------|----------|----------|
| `POST` | `/api/entity/add` | Yeni kayıt ekle |
| `GET` | `/api/entity/list` | Tüm kayıtları listele |
| `GET` | `/api/entity/{id}` | ID ile kayıt getir |
| `GET` | `/api/entity/search/{name}` | İsme göre ara |
| `GET` | `/api/entity/search?query=` | İsim/soyisim/telefona göre ara |
| `PUT` | `/api/entity/{id}` | Kayıt güncelle |
| `DELETE` | `/api/entity/{id}` | ID ile sil |
| `DELETE` | `/api/entity/delete/{name}` | İsme göre sil |
| `DELETE` | `/api/entity/delete/phone/{phoneNumber}` | Telefona göre sil |

## 📖 API Dokümantasyonu

Uygulama çalışırken:

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/api-docs
- **Health Check:** http://localhost:8080/actuator/health

## 📝 API Kullanım Örnekleri

### Yeni Kayıt Ekleme
```bash
curl -X POST http://localhost:8080/api/entity/add \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ahmet",
    "surname": "Yılmaz",
    "age": 30,
    "email": "ahmet@email.com",
    "phoneNumber": "+905551234567"
  }'
```

### Tüm Kayıtları Listeleme
```bash
curl http://localhost:8080/api/entity/list
```

### İsme Göre Arama
```bash
curl http://localhost:8080/api/entity/search/Ahmet
```

### Genel Arama (İsim, Soyisim veya Telefon)
```bash
curl "http://localhost:8080/api/entity/search?query=Yılmaz"
```

### Kayıt Güncelleme
```bash
curl -X PUT http://localhost:8080/api/entity/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ahmet",
    "surname": "Yılmaz",
    "age": 31,
    "email": "ahmet.yilmaz@email.com",
    "phoneNumber": "+905551234567"
  }'
```

### Kayıt Silme
```bash
# ID ile
curl -X DELETE http://localhost:8080/api/entity/1

# İsme göre
curl -X DELETE http://localhost:8080/api/entity/delete/Ahmet

# Telefon numarasına göre
curl -X DELETE http://localhost:8080/api/entity/delete/phone/+905551234567
```

## 📦 API Yanıt Formatı

Tüm API yanıtları aşağıdaki formatta döner:

```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "timestamp": "2026-01-30T00:00:00"
}
```

### Hata Yanıtı
```json
{
  "success": false,
  "message": "Entry not found with id: 999",
  "data": null,
  "timestamp": "2026-01-30T00:00:00"
}
```

## 🗃️ Veritabanı Şeması

### phone_book_entries Tablosu

| Kolon | Tip | Açıklama |
|-------|-----|----------|
| id | BIGINT | Primary Key (Auto-increment) |
| name | VARCHAR(255) | İsim (Zorunlu) |
| surname | VARCHAR(255) | Soyisim (Zorunlu) |
| age | INTEGER | Yaş (1-150 arası) |
| email | VARCHAR(255) | E-posta (Benzersiz) |
| phone_number | VARCHAR(255) | Telefon (Zorunlu, Benzersiz) |
| created_at | TIMESTAMP | Oluşturulma tarihi |
| updated_at | TIMESTAMP | Güncellenme tarihi |

## ⚙️ Yapılandırma

### Environment Variables

| Değişken | Varsayılan | Açıklama |
|----------|------------|----------|
| `DATABASE_URL` | jdbc:postgresql://localhost:5432/phonebook | PostgreSQL bağlantı URL'i |
| `DATABASE_USERNAME` | phonebook | Veritabanı kullanıcı adı |
| `DATABASE_PASSWORD` | phonebook123 | Veritabanı şifresi |

### application.properties

```properties
# Server
server.port=8080

# Database
spring.datasource.url=${DATABASE_URL:jdbc:postgresql://localhost:5432/phonebook}
spring.datasource.username=${DATABASE_USERNAME:phonebook}
spring.datasource.password=${DATABASE_PASSWORD:phonebook123}

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## 🧪 Test

### Manuel Test
Swagger UI üzerinden tüm endpoint'leri test edebilirsiniz:
http://localhost:8080/swagger-ui.html

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

## 🐳 Docker

### Sadece Backend Image Build
```bash
cd backend
docker build -t phonebook-backend .
```

### Docker Container Çalıştır
```bash
docker run -p 8080:8080 \
  -e DATABASE_URL=jdbc:postgresql://host.docker.internal:5432/phonebook \
  -e DATABASE_USERNAME=phonebook \
  -e DATABASE_PASSWORD=phonebook123 \
  phonebook-backend
```

## 📄 Lisans

Bu proje eğitim amaçlı oluşturulmuştur.
