package com.android.systemui.util.settings;

import android.content.ContentResolver;
import com.android.systemui.dagger.SystemUIModule$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemSettingsImpl_Factory implements Provider {
    public static SystemSettingsImpl newInstance(ContentResolver contentResolver, SystemUIModule$$ExternalSyntheticLambda0 systemUIModule$$ExternalSyntheticLambda0, CoroutineScope coroutineScope) {
        SystemSettingsImpl systemSettingsImpl = new SystemSettingsImpl();
        systemSettingsImpl.mContentResolver = contentResolver;
        systemSettingsImpl.mCurrentUserProvider = systemUIModule$$ExternalSyntheticLambda0;
        systemSettingsImpl.mSettingsScope = coroutineScope;
        VarHandle.storeStoreFence();
        return systemSettingsImpl;
    }
}
