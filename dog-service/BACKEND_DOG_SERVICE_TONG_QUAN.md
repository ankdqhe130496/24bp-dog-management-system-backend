# Tổng quan backend dog-service – Đã có & Còn thiếu

Báo cáo dựa trên đọc code hiện tại, **không sửa code**.

---

## 1. Cấu trúc đã có

### 1.1. Entity (JPA)

| Entity | Bảng DB | Ghi chú |
|--------|---------|--------|
| Dog | 24dp_dms_dog | Đầy đủ field, ManyToOne DogStatus/Couple, OneToMany Photo |
| DogStatus | 24dp_dms_dog_status | id, status_name |
| Couple | 24dp_dms_couple | id, dad_dog_code, mom_dog_code, mating_date, status |
| Photo | 24dp_dms_photo | id, dog_code, data (Lob) |
| DogHistory | 24dp_dms_dog_history | id, dog (ManyToOne), dogStatus, note, created_by, approve_by, created_date, approve_date |
| DogWeight | 24dp_dms_dog_weight | id, dog (ManyToOne qua dog_code), weight_date, weight |
| Criteria | 24dp_dms_criteria | id, criteria_name, description, score_scale |
| DogCriteria | 24dp_dms_criteria_dog | id, criteria (ManyToOne), dog (ManyToOne qua dog_code) – bảng nối |

### 1.2. Repository

| Repository | Entity | Method custom (nếu có) |
|------------|--------|-------------------------|
| DogRepository | Dog | findByDogCode, findByCouple_Id |
| DogStatusRepository | DogStatus | (chỉ JPA) |
| CoupleRepository | Couple | (chỉ JPA) |
| PhotoRepository | Photo | findByDogCode |
| DogHistoryRepository | DogHistory | findByDog_IdOrderByCreatedDateDesc |
| DogWeightRepository | DogWeight | findByDog_DogCodeOrderByWeightDateDesc |

**Chưa có:** CriteriaRepository, DogCriteriaRepository.

### 1.3. Service (interface + impl)

| Service | Chức năng đã có |
|---------|------------------|
| DogService | getAllDog, getByDogId, getByDogCode, createDog, updateDog, updateDogStatus, updateDogCouple, **getDogHistory** |
| CoupleService | createCouple, getByCoupleId, getDogsByCoupleId |
| PhotoService | uploadDogPhoto, getPhotosByDogCode |
| DogWeightService | addWeight, getWeightsByDogCode |

**Chưa có:** CriteriaService, DogCriteriaService (hoặc tên tương đương).

### 1.4. Controller & API (REST)

| Controller | Base path | Số API | Endpoint |
|------------|-----------|--------|----------|
| DogController | /dogs | 6 | GET /, GET /{id}, POST /, PUT /{id}, PATCH /{id}/status, PATCH /{id}/couple |
| CoupleController | /dogs/couples | 3 | POST /, GET /{id}, GET /{id}/dogs |
| PhotoController | /dogs/{dogCode}/photos | 2 | POST /, GET / |
| DogWeightController | /dogs/{dogCode}/weights | 2 | POST /, GET / |
| DogHistoryController | (rỗng) | 0 | Chưa có endpoint |
| DogCriteriaController | (rỗng) | 0 | Chưa có endpoint |

**Tổng API đang expose: 13.**  
**Chưa expose:** API lấy lịch sử chó (service đã có `getDogHistory`).

### 1.5. Mapping, DTO, Security, Exception

- **Mapping:** DogMapper, CoupleMapper (entity ↔ DTO).
- **DTO:** DogCreateDto, DogUpdateDto, DogResponseDto, DogHistoryResponseDto, CoupleCreateDto, CoupleResponseDto, CoupleDogsResponseDto, DogWeightCreateDto, DogWeightResponseDto.
- **Security:** SecurityConfig (permitAll), DogFilter (đọc X-Username, X-Authorities), DogAccessDeniedHandler.
- **Exception:** GlobalExceptionHandler (RuntimeException → 400).

---

## 2. Phần còn thiếu (backend dog-service)

### 2.1. Lịch sử chó (DogHistory)

- **Đã có:** Entity, Repository, DogService.getDogHistory(), saveDogHistory() khi tạo chó & đổi trạng thái.
- **Thiếu:** Không có API để client gọi.
  - **Gợi ý:** Thêm `GET /dogs/{id}/history` trong DogController (hoặc DogHistoryController) gọi `dogService.getDogHistory(id)`.

### 2.2. Tiêu chí đánh giá (Criteria & DogCriteria)

- **Đã có:** Entity Criteria, DogCriteria (bảng nối).
- **Thiếu:**
  - Repository: CriteriaRepository, DogCriteriaRepository (hoặc tên tương ứng).
  - Service: CRUD Criteria, gán/bỏ gán tiêu chí cho chó (tạo/xóa DogCriteria).
  - Controller: DogCriteriaController hiện trống → cần API (vd: CRUD tiêu chí, GET/POST/DELETE theo dogCode hoặc dogId).
  - DTO: CriteriaCreateDto, CriteriaUpdateDto, CriteriaResponseDto, (DogCriteria gán cho chó có cần DTO riêng tùy nghiệp vụ).

### 2.3. Cặp đôi (Couple)

- **Đã đủ:** Tạo cặp, xem cặp, xem list chó con.
- **Có thể bổ sung (tùy nghiệp vụ):** Cập nhật trạng thái cặp (vd PATCH /dogs/couples/{id}/status), list tất cả cặp (GET /dogs/couples).

### 2.4. Ảnh (Photo)

- **Đã đủ:** Upload, list ảnh theo dogCode.
- **Có thể bổ sung:** Xóa ảnh (DELETE /dogs/{dogCode}/photos/{photoId}), đặt ảnh đại diện (nếu thêm field hoặc quy ước).

### 2.5. Cân nặng (DogWeight)

- **Đã đủ:** Thêm lần cân, list lịch sử theo dogCode.
- **Có thể bổ sung:** Lấy lần cân mới nhất, xóa/sửa lần cân (nếu nghiệp vụ cần).

### 2.6. Bảo mật

- **Hiện tại:** permitAll, chỉ có DogFilter set Authentication từ header.
- **Thiếu:** Phân quyền theo role (vd @PreAuthorize, hoặc requestMatchers theo URL) cho từng nhóm API.

---

## 3. Tóm tắt nhanh

| Hạng mục | Trạng thái |
|----------|------------|
| Entity | Đủ: Dog, DogStatus, Couple, Photo, DogHistory, DogWeight, Criteria, DogCriteria. |
| Repository | Thiếu: Criteria, DogCriteria. Còn lại đủ. |
| Service | Thiếu: service cho Criteria/DogCriteria. DogService.getDogHistory có nhưng chưa được gọi từ API. |
| API (REST) | 13 API đang có. Thiếu: GET lịch sử chó; toàn bộ API Criteria/DogCriteria. |
| Controller trống | DogHistoryController, DogCriteriaController – chưa có endpoint. |

Nếu cần làm tiếp: ưu tiên **1) GET /dogs/{id}/history** (ít thay đổi, dùng sẵn service), sau đó **2) Criteria + DogCriteria** (repository → service → controller + DTO).
