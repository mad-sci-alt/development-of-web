package com.personmis.service;

import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ProbationRequest;
import com.personmis.entity.Probation;
import java.util.List;

/**
 * Probation Service Interface
 */
public interface ProbationService {
    
    PageInfo<Probation> getProbations(Integer pageNum, Integer pageSize);
    
    Probation getProbationById(Long id);
    
    void addProbation(ProbationRequest request);
    
    void updateProbation(ProbationRequest request);
    
    void deleteProbation(Long id);
    
    List<Probation> getProbationsByEmployeeId(Long employeeId);
    
    Probation getLatestProbationByEmployeeId(Long employeeId);
}

