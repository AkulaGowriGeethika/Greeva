package com.plantcare.ai.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.plantcare.ai.data.entity.Entities.*;
import java.util.List;

@Dao
public interface PlantCareDao {
    @Insert long insertPlant(PlantEntity plant);
    @Update void updatePlant(PlantEntity plant);
    @Delete void deletePlant(PlantEntity plant);

    @Query("SELECT * FROM plants WHERE userId = :userId ORDER BY createdAt DESC")
    LiveData<List<PlantEntity>> getPlantsForUser(long userId);

    @Insert long insertScan(ScanEntity scan);
    @Query("SELECT * FROM scans ORDER BY scanDate DESC")
    LiveData<List<ScanEntity>> getAllScans();

    @Query("SELECT * FROM scans WHERE plantId = :plantId ORDER BY scanDate DESC")
    LiveData<List<ScanEntity>> getScansForPlant(long plantId);

    @Insert long insertRecommendation(RecommendationEntity rec);
    @Query("SELECT * FROM recommendations WHERE scanId = :scanId LIMIT 1")
    RecommendationEntity getRecommendationForScan(long scanId);

    @Insert long insertReminder(CareReminderEntity reminder);
    @Update void updateReminder(CareReminderEntity reminder);
    @Delete void deleteReminder(CareReminderEntity reminder);

    @Query("SELECT * FROM care_reminders ORDER BY reminderDate ASC")
    LiveData<List<CareReminderEntity>> getAllReminders();
}
