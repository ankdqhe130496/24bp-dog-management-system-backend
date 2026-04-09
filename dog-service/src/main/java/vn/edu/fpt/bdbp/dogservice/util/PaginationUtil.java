package vn.edu.fpt.bdbp.dogservice.util;

import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.PagedResponseDto;

import java.util.Collections;
import java.util.List;

public final class PaginationUtil {
    public static final int DEFAULT_PAGE_SIZE = 10;

    private PaginationUtil() {
    }

    public static <T> PagedResponseDto<T> paginate(List<T> source, int page, int size) {
        if (page < 0) {
            throw new BadRequestException("Số trang phải >= 0");
        }
        if (size <= 0) {
            throw new BadRequestException("Kích thước trang phải > 0");
        }
        List<T> safe = source == null ? Collections.emptyList() : source;
        int totalItems = safe.size();
        int totalPages = totalItems == 0 ? 0 : (int) Math.ceil((double) totalItems / size);
        int from = page * size;
        if (from >= totalItems) {
            return new PagedResponseDto<>(
                    Collections.emptyList(),
                    page,
                    size,
                    totalItems,
                    totalPages,
                    false,
                    page > 0
            );
        }
        int to = Math.min(from + size, totalItems);
        List<T> items = safe.subList(from, to);
        return new PagedResponseDto<>(
                items,
                page,
                size,
                totalItems,
                totalPages,
                to < totalItems,
                page > 0
        );
    }
}
