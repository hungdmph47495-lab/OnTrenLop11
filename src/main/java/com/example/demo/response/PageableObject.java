package com.example.demo.response;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
@Setter
public class PageableObject<T> {

    private List<T> data;

    private Integer totalPage;

    private Integer currenPage;

    public PageableObject(Page<T> page) {
        this.data = page.getContent();
        this.totalPage = page.getTotalPages();
        this.currenPage = page.getNumber();
    }
}
