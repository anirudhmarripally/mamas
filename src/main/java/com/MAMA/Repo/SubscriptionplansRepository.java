package com.MAMA.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Helper.EnumCollections.PlanType;
import com.MAMA.Models.SubscriptionPlans;

public interface SubscriptionplansRepository extends JpaRepository<SubscriptionPlans, Long> {

	Optional<SubscriptionPlans> findByPlanType(PlanType planType);

}
