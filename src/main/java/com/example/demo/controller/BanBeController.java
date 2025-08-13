package com.example.demo.controller;

import com.example.demo.request.BanBeRequest;
import com.example.demo.response.ResponseObject;
import com.example.demo.service.BanBeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ban-be")
public class BanBeController {
    @Autowired
    private BanBeService banBeService;

    @GetMapping("/playlist")
    public ResponseObject<?> hienThi(){
        return new ResponseObject<>(banBeService.getAll());
    }

    @GetMapping("/delete/{id}")
    public ResponseObject<?> delete (@PathVariable("id") Long id){
        banBeService.delete(id);
        return new ResponseObject<>(null, "Xóa thành công");
    }

    @GetMapping("/detailMa/{ma}")
    public ResponseObject<?> detailByMa (@PathVariable("ma") String ma){
        return new ResponseObject<>(banBeService.detailByMa(ma));
    }

    @GetMapping("/detail/{id}")
    public ResponseObject<?> detail (@PathVariable("id") Long id){
        return new ResponseObject<>(banBeService.detail(id));
    }

    @GetMapping("/pagging/{pageNo}/{pageSize}")
    public ResponseObject<?> phanTrang (@PathVariable("pageNo") Integer pageNo, @PathVariable("pageSize") Integer pageSize){
        return new ResponseObject<>(banBeService.phanTrang(pageNo, pageSize));
    }

    @PutMapping("/update/{id}")
    public ResponseObject<?> update (@RequestBody BanBeRequest banBeRequest, @PathVariable("id") Long id){
        banBeService.update(banBeRequest, id);
        return new ResponseObject<>(null, "Update thành công");
    }
}
