package com.MAMA.UtilService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Models.SubscriptionPlan;
import com.MAMA.Repo.SubscriptionPlanRepo;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepo subscriptionPlanRepository;

    public List<SubscriptionPlan> getAllPlans() {
        return subscriptionPlanRepository.findAll();
    }

    public Optional<SubscriptionPlan> getPlanById(Long id) {
        return subscriptionPlanRepository.findById(id);
    }

    public SubscriptionPlan createPlan(SubscriptionPlan plan) {
        return subscriptionPlanRepository.save(plan);
    }

    public SubscriptionPlan updatePlan(Long id, SubscriptionPlan planDetails) {
        return subscriptionPlanRepository.findById(id).map(plan -> {
            plan.setName(planDetails.getName());
            plan.setPlanType(planDetails.getPlanType());
            plan.setPrice(planDetails.getPrice());
            plan.setDays(planDetails.getDays());
            return subscriptionPlanRepository.save(plan);
        }).orElseThrow(() -> new RuntimeException("Subscription Plan not found with id " + id));
    }

    public void deletePlan(Long id) {
        subscriptionPlanRepository.deleteById(id);
    }
}
