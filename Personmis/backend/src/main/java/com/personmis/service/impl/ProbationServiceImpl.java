package com.personmis.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.personmis.dto.request.ProbationRequest;
import com.personmis.entity.Probation;
import com.personmis.mapper.ProbationMapper;
import com.personmis.service.ProbationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Probation Service Implementation
 */
@Service
@RequiredArgsConstructor
public class ProbationServiceImpl implements ProbationService {
    
    private final ProbationMapper probationMapper;
    
    @Override
    public PageInfo<Probation> getProbations(Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Probation> list = probationMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    public Probation getProbationById(Long id) {
        return probationMapper.selectById(id);
    }
    
    @Override
    @Transactional
    public void addProbation(ProbationRequest request) {
        Probation probation = new Probation();
        BeanUtils.copyProperties(request, probation);
        probationMapper.insert(probation);
    }
    
    @Override
    @Transactional
    public void updateProbation(ProbationRequest request) {
        Probation probation = new Probation();
        BeanUtils.copyProperties(request, probation);
        probationMapper.update(probation);
    }
    
    @Override
    @Transactional
    public void deleteProbation(Long id) {
        probationMapper.deleteById(id);
    }
    
    @Override
    public List<Probation> getProbationsByEmployeeId(Long employeeId) {
        return probationMapper.selectByEmployeeId(employeeId);
    }
    
    @Override
    public Probation getLatestProbationByEmployeeId(Long employeeId) {
        return probationMapper.selectLatestByEmployeeId(employeeId);
    }
}

