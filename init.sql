CREATE DATABASE IF NOT EXISTS 24bp_dms_auth_service;
CREATE DATABASE IF NOT EXISTS 24bp_dms_unit_service;
CREATE DATABASE IF NOT EXISTS 24bp_dms_dog_service CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS 24bp_dms_vet_service;
CREATE DATABASE IF NOT EXISTS 24bp_dms_training_service;
CREATE DATABASE IF NOT EXISTS 24bp_dms_notification_service CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE 24bp_dms_dog_service;
ALTER DATABASE 24bp_dms_dog_service CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS 24dp_dms_dog_status (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    status_name VARCHAR(255) NOT NULL
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Chó con' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Chó con'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Chó choai' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Chó choai'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Sẵn sàng đào tạo' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Sẵn sàng đào tạo'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Đang đào tạo' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Đang đào tạo'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Đào tạo xong' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Đào tạo xong'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Chó giống' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Chó giống'
);

INSERT INTO 24dp_dms_dog_status (status_name)
SELECT 'Chó thải loại' WHERE NOT EXISTS (
    SELECT 1 FROM 24dp_dms_dog_status WHERE status_name = 'Chó thải loại'
);
