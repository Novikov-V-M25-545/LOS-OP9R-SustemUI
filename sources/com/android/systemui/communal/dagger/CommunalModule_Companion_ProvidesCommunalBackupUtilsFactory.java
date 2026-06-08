package com.android.systemui.communal.dagger;

import android.content.Context;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalModule_Companion_ProvidesCommunalBackupUtilsFactory implements Provider {
    public static CommunalBackupUtils providesCommunalBackupUtils(Context context) {
        return new CommunalBackupUtils(context);
    }
}
