package com.android.systemui.util.settings;

import android.content.ContentResolver;
import com.android.systemui.dagger.SystemUIModule$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SecureSettingsImpl_Factory implements Provider {
    public static SecureSettingsImpl newInstance(ContentResolver contentResolver, SystemUIModule$$ExternalSyntheticLambda0 systemUIModule$$ExternalSyntheticLambda0, CoroutineScope coroutineScope) {
        SecureSettingsImpl secureSettingsImpl = new SecureSettingsImpl();
        secureSettingsImpl.mContentResolver = contentResolver;
        secureSettingsImpl.mCurrentUserProvider = systemUIModule$$ExternalSyntheticLambda0;
        secureSettingsImpl.mSettingsScope = coroutineScope;
        VarHandle.storeStoreFence();
        return secureSettingsImpl;
    }
}
