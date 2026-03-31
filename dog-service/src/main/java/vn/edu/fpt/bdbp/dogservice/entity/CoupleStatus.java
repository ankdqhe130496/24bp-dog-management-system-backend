package vn.edu.fpt.bdbp.dogservice.entity;

public enum CoupleStatus {
    NOT_FOR_BREEDING, // Khong dua vao chuong trinh phoi giong
    ELIGIBLE,         // Du dieu kien de phoi giong
    PREGNANT,         // Dang mang thai
    NURSING,          // Dang cho con bu
    STERILIZED,       // Da triet san
    RECOVERING        // Dang hoi phuc (sau sinh/benh/phau thuat)
}
