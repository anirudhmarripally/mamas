package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.NotificationPreference;
//import com.MAMA.helper.EnumCollections.NotificationType;

public interface NotificationPreferenceRepo extends JpaRepository<NotificationPreference, Long>{

}
