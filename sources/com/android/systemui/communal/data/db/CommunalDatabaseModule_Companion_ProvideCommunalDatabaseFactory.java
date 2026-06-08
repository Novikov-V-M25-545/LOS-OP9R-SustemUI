package com.android.systemui.communal.data.db;

import android.content.Context;
import com.android.systemui.communal.data.db.CommunalDatabase;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalDatabaseModule_Companion_ProvideCommunalDatabaseFactory implements Provider {
    public static CommunalDatabase provideCommunalDatabase(Context context, DefaultWidgetPopulation defaultWidgetPopulation) {
        return CommunalDatabase.Companion.getInstance(context, defaultWidgetPopulation);
    }
}
