package vn.edu.fpt.bdbp.trainningservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusComponentRequest;
import vn.edu.fpt.bdbp.trainningservice.dto.SyllabusRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.entity.Syllabus;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.SyllabusRepository;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SyllabusServiceImplTest {

    @Mock
    private SyllabusRepository syllabusRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private SyllabusServiceImpl syllabusService;

    @Test
    void create_SyllabusWithRecursiveComponents_ShouldSaveCorrectly() {
        // 1. Chuẩn bị dữ liệu yêu cầu (Request)
        SyllabusComponentRequest childReq = new SyllabusComponentRequest();
        childReq.setName("Quiz 1");
        childReq.setWeight(5.0);

        SyllabusComponentRequest parentReq = new SyllabusComponentRequest();
        parentReq.setName("Progress Test");
        parentReq.setWeight(1.0);
        parentReq.setChildren(List.of(childReq));

        SyllabusRequest request = new SyllabusRequest();
        request.setTitle("Java Web Syllabus"); // Đổi title thành name tùy theo entity của bạn
        request.setSubjectId(1L); // Cần có ID môn học
        request.setComponents(List.of(parentReq));
        request.setWeeks(new ArrayList<>()); // Tránh NullPointer nếu Service duyệt weeks

        // 2. Mocking - Giải lập hành vi các Repository
        // Giả lập tìm thấy môn học (Tránh BadRequestException dòng 43)
        Subject mockSubject = new Subject();
        mockSubject.setId(1L);
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(mockSubject));

        // Giả lập lưu Syllabus
        when(syllabusRepository.save(any(Syllabus.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // 3. Thực thi hàm cần test
        // Lưu ý: Tên hàm trong file bạn gửi là create, trong bài đăng là createSyllabus
        // Tôi dùng syllabusService.create(request) dựa theo file SubjectServiceImpl bạn gửi trước đó
        Syllabus saved = syllabusService.createSyllabus(request, "admin");

        // 4. Kiểm chứng kết quả (Assertions)
        assertNotNull(saved, "Syllabus lưu lại không được null");
        assertEquals("Java Web Syllabus", saved.getTitle());

        // Kiểm tra logic đệ quy của Components
        assertFalse(saved.getSyllabusComponents().isEmpty());
        assertEquals(1, saved.getSyllabusComponents().size());

        var savedParent = saved.getSyllabusComponents().get(0);
        assertEquals("Progress Test", savedParent.getName());
        assertEquals(1, savedParent.getChildren().size());
        assertEquals("Quiz 1", savedParent.getChildren().get(0).getName());

        // Xác nhận các hàm mock đã được gọi
        verify(subjectRepository).findById(1L);
        verify(syllabusRepository).save(any(Syllabus.class));
    }

    @Test
    void create_Syllabus_WithNonExistentSubject_ShouldThrowException() {
        // Arrange: Giả lập không tìm thấy môn học
        SyllabusRequest request = new SyllabusRequest();
        request.setSubjectId(99L);

        when(subjectRepository.findById(99L)).thenReturn(Optional.empty());
        when(messageUtil.getMessage(any(), any())).thenReturn("Subject not found");

        // Act & Assert: Kiểm tra xem có ném ra Exception khi môn học không tồn tại không
        assertThrows(RuntimeException.class, () -> syllabusService.createSyllabus(request, "admin"));
    }
}