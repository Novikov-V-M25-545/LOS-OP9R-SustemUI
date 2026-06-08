package com.android.systemui.communal.data.db;

import android.content.Context;
import android.os.Process;
import androidx.room.RoomDatabase;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalDatabase extends RoomDatabase {
    public static final CommunalDatabase$Companion$MIGRATION_1_2$1 MIGRATION_1_2 = new CommunalDatabase$Companion$MIGRATION_1_2$1(1, 2, 0);
    public static final CommunalDatabase$Companion$MIGRATION_1_2$1 MIGRATION_2_3 = new CommunalDatabase$Companion$MIGRATION_1_2$1(2, 3, 1);
    public static final CommunalDatabase$Companion$MIGRATION_1_2$1 MIGRATION_3_4 = new CommunalDatabase$Companion$MIGRATION_1_2$1(3, 4, 2);
    public static final CommunalDatabase$Companion$MIGRATION_1_2$1 MIGRATION_4_5 = new CommunalDatabase$Companion$MIGRATION_1_2$1(4, 5, 3);
    public static final CommunalDatabase$Companion$MIGRATION_1_2$1 MIGRATION_5_6 = new CommunalDatabase$Companion$MIGRATION_1_2$1(5, 6, 4);
    public static CommunalDatabase instance;

    public abstract CommunalWidgetDao_Impl communalWidgetDao();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static CommunalDatabase getInstance(Context context, DefaultWidgetPopulation defaultWidgetPopulation) {
            Process.myUserHandle();
            if (CommunalDatabase.instance == null) {
                String string = context.getResources().getString(R.string.config_communalDatabase);
                if (string == null || StringsKt.isBlank(string)) {
                    throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                }
                if (string.equals(":memory:")) {
                    throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                }
                RoomDatabase.Builder builder = new RoomDatabase.Builder();
                builder.callbacks = new ArrayList();
                builder.typeConverters = new ArrayList();
                builder.journalMode = RoomDatabase.JournalMode.AUTOMATIC;
                builder.autoCloseTimeout = -1L;
                RoomDatabase.MigrationContainer migrationContainer = new RoomDatabase.MigrationContainer();
                migrationContainer.migrations = new LinkedHashMap();
                VarHandle.storeStoreFence();
                builder.migrationContainer = migrationContainer;
                builder.migrationsNotRequiredFrom = new LinkedHashSet();
                builder.migrationStartAndEndVersions = new LinkedHashSet();
                builder.autoMigrationSpecs = new ArrayList();
                builder.requireMigration = true;
                builder.inMemoryTrackingTableMode = true;
                builder.klass = Reflection.getOrCreateKotlinClass(CommunalDatabase.class);
                builder.context = context;
                builder.name = string;
                VarHandle.storeStoreFence();
                CommunalDatabase$Companion$MIGRATION_1_2$1[] communalDatabase$Companion$MIGRATION_1_2$1Arr = {CommunalDatabase.MIGRATION_1_2, CommunalDatabase.MIGRATION_2_3, CommunalDatabase.MIGRATION_3_4, CommunalDatabase.MIGRATION_4_5, CommunalDatabase.MIGRATION_5_6};
                for (int i = 0; i < 5; i++) {
                    CommunalDatabase$Companion$MIGRATION_1_2$1 communalDatabase$Companion$MIGRATION_1_2$1 = communalDatabase$Companion$MIGRATION_1_2$1Arr[i];
                    builder.migrationStartAndEndVersions.add(Integer.valueOf(communalDatabase$Companion$MIGRATION_1_2$1.startVersion));
                    builder.migrationStartAndEndVersions.add(Integer.valueOf(communalDatabase$Companion$MIGRATION_1_2$1.endVersion));
                }
                RoomDatabase.MigrationContainer migrationContainer2 = builder.migrationContainer;
                CommunalDatabase$Companion$MIGRATION_1_2$1[] communalDatabase$Companion$MIGRATION_1_2$1Arr2 = (CommunalDatabase$Companion$MIGRATION_1_2$1[]) Arrays.copyOf(communalDatabase$Companion$MIGRATION_1_2$1Arr, 5);
                migrationContainer2.getClass();
                for (CommunalDatabase$Companion$MIGRATION_1_2$1 communalDatabase$Companion$MIGRATION_1_2$12 : communalDatabase$Companion$MIGRATION_1_2$1Arr2) {
                    migrationContainer2.addMigration(communalDatabase$Companion$MIGRATION_1_2$12);
                }
                builder.requireMigration = false;
                builder.allowDestructiveMigrationOnDowngrade = true;
                builder.allowDestructiveMigrationForAllTables = true;
                if (defaultWidgetPopulation != null) {
                    builder.callbacks.add(defaultWidgetPopulation);
                }
                CommunalDatabase.instance = (CommunalDatabase) builder.build();
            }
            CommunalDatabase communalDatabase = CommunalDatabase.instance;
            communalDatabase.getClass();
            return communalDatabase;
        }

        public static /* synthetic */ void getMIGRATION_1_2$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_2_3$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_3_4$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_4_5$annotations() {
        }

        public static /* synthetic */ void getMIGRATION_5_6$annotations() {
        }
    }
}
