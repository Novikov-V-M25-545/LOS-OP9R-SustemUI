package com.android.systemui.communal.data.repository;

import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalSettingsRepositoryModule_Companion_ProvidesDefaultBackgroundTypeFactory implements Provider {
    public static void providesDefaultBackgroundType() {
        CommunalBackgroundType communalBackgroundType = CommunalBackgroundType.ANIMATED;
    }
}
