package com.example.itwork.service;

import com.example.itwork.model.JobPosition;
import com.example.itwork.repository.JobPositionRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class JobPositionService {
    private final JobPositionRepository repository;

    public JobPositionService(JobPositionRepository repository) {
        this.repository = repository;
    }

    public List<JobPosition> list(String company, String job, String location, String keyword) {
        Specification<JobPosition> spec = buildSpec(company, job, location, keyword);
        return repository.findAll(spec);
    }

    public JobPosition save(JobPosition jobPosition) {
        return repository.save(jobPosition);
    }

    public Optional<JobPosition> findById(Integer id) {
        return repository.findById(id);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    private Specification<JobPosition> buildSpec(String company, String job, String location, String keyword) {
        return (root, query, cb) -> {
            var predicates = new java.util.ArrayList<jakarta.persistence.criteria.Predicate>();
            if (StringUtils.hasText(company)) {
                predicates.add(cb.like(cb.lower(root.get("companyName")), "%" + company.toLowerCase() + "%"));
            }
            if (StringUtils.hasText(job)) {
                predicates.add(cb.like(cb.lower(root.get("jobName")), "%" + job.toLowerCase() + "%"));
            }
            if (StringUtils.hasText(location)) {
                predicates.add(cb.like(cb.lower(root.get("workLocation")), "%" + location.toLowerCase() + "%"));
            }
            if (StringUtils.hasText(keyword)) {
                var kw = "%" + keyword.toLowerCase() + "%";
                var reqMatch = cb.like(cb.lower(root.get("requirements")), kw);
                var descMatch = cb.like(cb.lower(root.get("jobDesc")), kw);
                predicates.add(cb.or(reqMatch, descMatch));
            }
            return cb.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }
}