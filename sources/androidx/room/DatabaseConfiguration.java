package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DatabaseConfiguration {
    public boolean allowDestructiveMigrationForAllTables;
    public boolean allowDestructiveMigrationOnDowngrade;
    public boolean allowMainThreadQueries;
    public List autoMigrationSpecs;
    public List callbacks;
    public Context context;
    public RoomDatabase.JournalMode journalMode;
    public RoomDatabase.MigrationContainer migrationContainer;
    public Set migrationNotRequiredFrom;
    public Intent multiInstanceInvalidationServiceIntent;
    public Executor queryExecutor;
    public boolean requireMigration;
    public SQLiteDriver sqliteDriver;
    public FrameworkSQLiteOpenHelperFactory sqliteOpenHelperFactory;
    public Executor transactionExecutor;
    public List typeConverters;
    public boolean useTempTrackingTable;
}
