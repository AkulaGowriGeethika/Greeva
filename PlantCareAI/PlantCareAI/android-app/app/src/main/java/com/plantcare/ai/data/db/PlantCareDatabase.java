package com.plantcare.ai.data.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.plantcare.ai.data.dao.PlantCareDao;
import com.plantcare.ai.data.entity.Entities.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
    entities = {
        UserEntity.class,
        PlantEntity.class,
        ScanEntity.class,
        RecommendationEntity.class,
        CareReminderEntity.class
    },
    version = 1,
    exportSchema = false
)
public abstract class PlantCareDatabase extends RoomDatabase {
    public abstract PlantCareDao dao();

    private static volatile PlantCareDatabase INSTANCE;
    public static final ExecutorService dbExecutor = Executors.newFixedThreadPool(4);

    public static PlantCareDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (PlantCareDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            PlantCareDatabase.class,
                            "plantcare_ai.db"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
