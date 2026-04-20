package com.example.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    private List<T> list;
    private long total;
    private int page;
    private int size;
    private int pages;

    public static <T> PageResult<T> of(List<T> list, long total, int page, int size) {
        int pages = (size == 0) ? 0 : (int) Math.ceil((double) total / size);
        return new PageResult<>(list, total, page, size, pages);
    }
}
