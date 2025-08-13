package com.example.demo.service;

import com.example.demo.entity.BanBe;
import com.example.demo.entity.MoiQuanHe;
import com.example.demo.repository.BanBeRepository;
import com.example.demo.repository.MoiQuanHeReposioty;
import com.example.demo.request.BanBeRequest;
import com.example.demo.response.BanBeResponse;
import com.example.demo.response.PageableObject;
import com.example.demo.util.MapperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BanBeService {
    @Autowired
    private BanBeRepository banBeRepository;

    @Autowired
    private MoiQuanHeReposioty moiQuanHeReposioty;
    public List<BanBeResponse> getAll(){
        return banBeRepository.findAll().stream().map(BanBeResponse::new).toList();
    }

    public void delete (Long id){
        banBeRepository.deleteById(id);
    }

    public BanBeResponse detailByMa (String maBB){
        return new BanBeResponse(banBeRepository.findByMaBB(maBB));
    }

    public BanBeResponse detail (Long id){
        return new BanBeResponse(banBeRepository.findById(id).orElseThrow());
    }

    public PageableObject phanTrang (Integer pageNo, Integer pageSize){
        Pageable pageable = PageRequest.of(pageNo-1, pageSize);
        Page<BanBe> banBePage = banBeRepository.findAll(pageable);
        Page<BanBeResponse> banBeResponsePage = banBePage.map(BanBeResponse::new);
        return new PageableObject(banBeResponsePage);
    }

    public void update (BanBeRequest banBeRequest, Long id){
        BanBe banBe = banBeRepository.findById(id).orElse(null);
        MapperUtils.mapToExisting(banBeRequest, banBe);
        MoiQuanHe moiQuanHe = moiQuanHeReposioty.findById(banBeRequest.getIdMoiQuanHe()).orElse(null);
        banBe.setMqh(moiQuanHe);
        banBe.setId(id);
        banBeRepository.save(banBe);
    }
}