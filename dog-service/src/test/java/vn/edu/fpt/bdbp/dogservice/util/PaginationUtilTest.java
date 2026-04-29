package vn.edu.fpt.bdbp.dogservice.util;

import org.junit.jupiter.api.Test;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;

import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class PaginationUtilTest {

    @Test
    void pageNegative_throws() {
        assertThrows(BadRequestException.class, () -> PaginationUtil.paginate(List.of("a"), -1, 10));
    }

    @Test
    void sizeZero_throws() {
        assertThrows(BadRequestException.class, () -> PaginationUtil.paginate(List.of("a"), 0, 0));
    }

    @Test
    void nullSource_treatedAsEmpty() {
        PagedResponseDto<String> p = PaginationUtil.paginate(null, 0, 10);
        assertTrue(p.getItems().isEmpty());
        assertEquals(0, p.getTotalItems());
        assertEquals(0, p.getTotalPages());
    }

    @Test
    void pageBeyondEnd_returnsEmptySlice() {
        List<String> one = List.of("only");
        PagedResponseDto<String> p = PaginationUtil.paginate(one, 5, 10);
        assertTrue(p.getItems().isEmpty());
        assertEquals(1, p.getTotalItems());
        assertTrue(p.isHasPrevious());
        assertFalse(p.isHasNext());
    }

    @Test
    void firstPage_returnsSliceAndFlags() {
        List<Integer> data = IntStream.range(0, 25).boxed().toList();
        PagedResponseDto<Integer> p = PaginationUtil.paginate(data, 0, 10);
        assertEquals(10, p.getItems().size());
        assertEquals(25, p.getTotalItems());
        assertEquals(3, p.getTotalPages());
        assertTrue(p.isHasNext());
        assertFalse(p.isHasPrevious());
    }

    @Test
    void lastPage_partial() {
        List<Integer> data = IntStream.range(0, 25).boxed().toList();
        PagedResponseDto<Integer> p = PaginationUtil.paginate(data, 2, 10);
        assertEquals(5, p.getItems().size());
        assertFalse(p.isHasNext());
        assertTrue(p.isHasPrevious());
    }

    @Test
    void emptyList() {
        PagedResponseDto<String> p = PaginationUtil.paginate(Collections.emptyList(), 0, 10);
        assertTrue(p.getItems().isEmpty());
        assertEquals(0, p.getTotalPages());
    }
}
