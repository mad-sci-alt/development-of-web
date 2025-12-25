package com.personmis.service;

import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ResignationRequest;
import com.personmis.entity.Resignation;
import java.util.List;

/**
 * Resignation Service Interface
 */
public interface ResignationService {
    
    PageInfo<Resignation> getResignations(Integer pageNum, Integer pageSize);
    
    Resignation getResignationById(Long id);
    
    void processResignation(ResignationRequest request);
    
    List<Resignation> getResignationsByDateRange(String startDate, String endDate);
}

