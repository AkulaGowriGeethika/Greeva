package com.plantcare.ai.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

public class Entities {

    @Entity(tableName = "users")
    public static class UserEntity {
        @PrimaryKey(autoGenerate = true)
        public long userId;
        public String name;
        public String email;
        public String authReferenceHash; // Never store plaintext passwords
        public long createdAt;
    }

    @Entity(tableName = "plants")
    public static class PlantEntity {
        @PrimaryKey(autoGenerate = true)
        public long plantId;
        public long userId;
        public String plantName;
        public String species;
        public String soilType;
        public String wateringFrequency;
        public String sunlight;
        public String growthStage;
        public long createdAt;
    }

    @Entity(tableName = "scans")
    public static class ScanEntity {
        @PrimaryKey(autoGenerate = true)
        public long scanId;
        public long plantId;
        public String imagePath;
        public String realArtificialResult; // REAL_PLANT | ARTIFICIAL_PLANT | LOW_CONFIDENCE
        public float realArtificialConfidence;
        public String plantSpecies;
        public float speciesConfidence;
        public String diseaseResult;
        public float diseaseConfidence;
        public long scanDate;
    }

    @Entity(tableName = "recommendations")
    public static class RecommendationEntity {
        @PrimaryKey(autoGenerate = true)
        public long recommendationId;
        public long scanId;
        public String healthAssessment;
        public String compostAdvice;
        public String fertiliserAdvice;
        public String wateringAdvice;
        public String sunlightAdvice;
        public String diseaseManagement;
        public String weeklySchedule;
        public long createdAt;
    }

    @Entity(tableName = "care_reminders")
    public static class CareReminderEntity {
        @PrimaryKey(autoGenerate = true)
        public long reminderId;
        public long plantId;
        public String reminderTitle;
        public String reminderDescription;
        public long reminderDate;
        public boolean completed;
    }
}
