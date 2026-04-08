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

    /** Danh sách chó kèm feeding level + couple (map tên trên response). */
    @Override
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.feedingLevel LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed")
    List<Dog> findAll();

    /** Tìm chó theo dog_code, kèm dog status + feeding level + couple + breed. */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.feedingLevel LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed WHERE d.dogCode = :dogCode")
    Dog findByDogCode(@Param("dogCode") String dogCode);

    /** Chó thuộc một cặp, kèm dog status + feeding level + couple + breed. */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.feedingLevel LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed WHERE d.couple.id = :coupleId")
    List<Dog> findByCouple_Id(@Param("coupleId") Long coupleId);

    /**
     * Lấy chó con theo coupleId hoặc theo cặp mã bố/mẹ (dad_dog_code + mom_dog_code) để không bỏ sót dữ liệu cũ.
     */
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.feedingLevel LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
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
    @Query("SELECT DISTINCT d FROM Dog d LEFT JOIN FETCH d.dogStatus LEFT JOIN FETCH d.feedingLevel LEFT JOIN FETCH d.couple LEFT JOIN FETCH d.breed "
            + "WHERE d.gender = :gender AND d.isDeath = false AND d.breedingReadiness = :readiness "
            + "AND d.dogStatus.id = :dogStatusId AND d.dogCode <> :excludeDogCode")
    List<Dog> findFemaleBreedingReadyByStatus(
            @Param("gender") Gender gender,
            @Param("readiness") BreedingReadinessStatus readiness,
            @Param("dogStatusId") Long dogStatusId,
            @Param("excludeDogCode") String excludeDogCode
    );
}
