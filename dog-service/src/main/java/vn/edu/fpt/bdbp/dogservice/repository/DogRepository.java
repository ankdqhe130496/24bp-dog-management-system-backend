package vn.edu.fpt.bdbp.dogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;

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
}
