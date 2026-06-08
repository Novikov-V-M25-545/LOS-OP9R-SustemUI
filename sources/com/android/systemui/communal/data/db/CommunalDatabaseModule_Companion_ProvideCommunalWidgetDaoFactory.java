package com.android.systemui.communal.data.db;

import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalDatabaseModule_Companion_ProvideCommunalWidgetDaoFactory implements Provider {
    public static CommunalWidgetDao_Impl provideCommunalWidgetDao(CommunalDatabase communalDatabase) {
        CommunalWidgetDao_Impl communalWidgetDao_ImplCommunalWidgetDao = communalDatabase.communalWidgetDao();
        communalWidgetDao_ImplCommunalWidgetDao.getClass();
        return communalWidgetDao_ImplCommunalWidgetDao;
    }
}
