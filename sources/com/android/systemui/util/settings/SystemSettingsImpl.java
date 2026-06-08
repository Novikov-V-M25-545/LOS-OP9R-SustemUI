package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.Settings;
import com.android.systemui.dagger.SystemUIModule$$ExternalSyntheticLambda0;
import com.android.systemui.util.settings.SettingsProxy;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemSettingsImpl implements UserSettingsProxy {
    public ContentResolver mContentResolver;
    public SystemUIModule$$ExternalSyntheticLambda0 mCurrentUserProvider;
    public CoroutineScope mSettingsScope;

    @Override // com.android.systemui.util.settings.SettingsProxy
    public final ContentResolver getContentResolver() {
        return this.mContentResolver;
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    public final SettingsProxy.CurrentUserIdProvider getCurrentUserProvider() {
        return this.mCurrentUserProvider;
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    public final CoroutineScope getSettingsScope() {
        return this.mSettingsScope;
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    public final String getStringForUser(int i, String str) {
        return Settings.System.getStringForUser(this.mContentResolver, str, getRealUserHandle(i));
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    public final Uri getUriFor(String str) {
        return Settings.System.getUriFor(str);
    }

    @Override // com.android.systemui.util.settings.UserSettingsProxy
    public final boolean putStringForUser(int i, String str, String str2) {
        return Settings.System.putStringForUser(this.mContentResolver, str, str2, getRealUserHandle(i));
    }
}
