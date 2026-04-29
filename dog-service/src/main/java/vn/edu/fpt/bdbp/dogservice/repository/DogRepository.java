package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

import java.util.List;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {

    /** Danh sách chó kèm couple + breed (tên kế hoạch ăn resolve từ FeedingPlan). */
    @Override
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed")
    List<Dog> findAll();

    /** Tìm chó theo dog_code, kèm dog status + couple + breed. */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed WHERE d.dogCode = :dogCode")
    Dog findByDogCode(@Param("dogCode") String dogCode);

    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE (:statusId IS NULL OR d.dogStatus.id = :statusId) "
            + "AND (:gender IS NULL OR d.gender = :gender) "
            + "AND (:death IS NULL OR d.isDeath = :death) "
            + "AND (:unitId IS NULL OR d.unitId = :unitId) "
            + "AND (:keyword IS NULL OR "
            + "LOWER(COALESCE(d.name, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.dogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.color, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.unitCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.unitName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.birthPlace, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.majorCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.majorName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.caretaker, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.dadDogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.momDogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.dogStatus.statusName, '')) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Dog> searchDogs(
            @Param("keyword") String keyword,
            @Param("statusId") Long statusId,
            @Param("gender") Gender gender,
            @Param("unitId") Integer unitId,
            @Param("death") Boolean death
    );

    /** Chó thuộc một cặp, kèm dog status + couple + breed. */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed WHERE d.couple.id = :coupleId")
    List<Dog> findByCouple_Id(@Param("coupleId") Long coupleId);

    /**
     * Lấy chó con theo coupleId hoặc theo cặp mã bố/mẹ (dad_dog_code + mom_dog_code) để không bỏ sót dữ liệu cũ.
     */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE d.couple.id = :coupleId "
            + "OR (d.parentSource = :coupleEventSource AND d.dadDogCode = :dadDogCode AND d.momDogCode = :momDogCode)")
    List<Dog> findChildrenByCoupleReference(
            @Param("coupleId") Long coupleId,
            @Param("coupleEventSource") ParentSource coupleEventSource,
            @Param("dadDogCode") String dadDogCode,
            @Param("momDogCode") String momDogCode
    );

    /**
     * Chó cái chó giống cùng mã trạng thái (dog_status_id), sẵn sàng phối, còn sống (trừ mã chó đực đang chọn).
     */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE d.gender = :gender AND d.isDeath = false AND d.breedingReadiness = :readiness "
            + "AND d.dogStatus.id = :dogStatusId AND d.dogCode <> :excludeDogCode")
    List<Dog> findFemaleBreedingReadyByStatus(
            @Param("gender") Gender gender,
            @Param("readiness") BreedingReadinessStatus readiness,
            @Param("dogStatusId") Long dogStatusId,
            @Param("excludeDogCode") String excludeDogCode
    );

    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE d.gender = :gender AND d.isDeath = false "
            + "AND (:breedId IS NULL OR d.breed.id = :breedId) "
            + "AND (:keyword IS NULL OR "
            + "LOWER(COALESCE(d.dogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.name, '')) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Dog> findAliveByGenderAndOptionalBreedAndKeyword(
            @Param("gender") Gender gender,
            @Param("breedId") Long breedId,
            @Param("keyword") String keyword
    );

    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE d.gender = :gender AND d.isDeath = false AND d.breedingReadiness = :readiness "
            + "AND (:breedId IS NULL OR d.breed.id = :breedId) "
            + "AND (:keyword IS NULL OR "
            + "LOWER(COALESCE(d.dogCode, '')) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
            + "LOWER(COALESCE(d.name, '')) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Dog> findAliveFemaleReadyByOptionalBreedAndKeyword(
            @Param("gender") Gender gender,
            @Param("readiness") BreedingReadinessStatus readiness,
            @Param("breedId") Long breedId,
            @Param("keyword") String keyword
    );

    /**
     * Đếm số tổ tiên chung trong phạm vi số đời cấu hình giữa 2 chó (truy theo dad_dog_code/mom_dog_code).
     * Yêu cầu DB hỗ trợ WITH RECURSIVE (MySQL 8+, PostgreSQL, ...).
     */
    @Query(value = """
            WITH RECURSIVE male_ancestors AS (
                SELECT d.dog_code, d.dad_dog_code, d.mom_dog_code, 0 AS level
                FROM 24dp_dms_dog d
                WHERE d.dog_code = :maleDogCode

                UNION ALL

                SELECT p.dog_code, p.dad_dog_code, p.mom_dog_code, ma.level + 1
                FROM 24dp_dms_dog p
                JOIN male_ancestors ma
                    ON p.dog_code = ma.dad_dog_code OR p.dog_code = ma.mom_dog_code
                WHERE ma.level < :maxDepth
            ),
            female_ancestors AS (
                SELECT d.dog_code, d.dad_dog_code, d.mom_dog_code, 0 AS level
                FROM 24dp_dms_dog d
                WHERE d.dog_code = :femaleDogCode

                UNION ALL

                SELECT p.dog_code, p.dad_dog_code, p.mom_dog_code, fa.level + 1
                FROM 24dp_dms_dog p
                JOIN female_ancestors fa
                    ON p.dog_code = fa.dad_dog_code OR p.dog_code = fa.mom_dog_code
                WHERE fa.level < :maxDepth
            )
            SELECT COUNT(1)
            FROM (
                SELECT DISTINCT ma.dog_code
                FROM male_ancestors ma
                JOIN female_ancestors fa ON ma.dog_code = fa.dog_code
                WHERE ma.level > 0 AND fa.level > 0 AND ma.dog_code IS NOT NULL
            ) shared
            """, nativeQuery = true)
    long countSharedAncestorsWithinGenerations(
            @Param("maleDogCode") String maleDogCode,
            @Param("femaleDogCode") String femaleDogCode,
            @Param("maxDepth") int maxDepth
    );
}
