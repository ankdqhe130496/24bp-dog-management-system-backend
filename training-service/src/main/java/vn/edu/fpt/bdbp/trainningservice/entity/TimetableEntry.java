package vn.edu.fpt.bdbp.trainningservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class TimetableEntry {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Semester semester;

    private LocalDate date;        // ngày cụ thể
    private String timeSlot;       // "07:00", "08:30"...
    private int slotSpan;          // chiếm mấy tiết (1,2,3...)
    private String season;         // "summer" / "winter"

    private String subjectName;
    private String teacher;
    private String location;
    private String note;

    @ManyToOne(optional = true)
    private Slot syllabusSlot;     // liên kết ngược về slot giáo trình (nếu cần)
}