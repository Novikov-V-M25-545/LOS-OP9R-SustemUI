package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.util.settings.SettingsProxy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SettingObserver extends ContentObserver {
    public final int mDefaultValue;
    public boolean mListening;
    public int mObservedValue;
    public final String mSettingName;
    public final GlobalSettings mSettingsProxy;

    public SettingObserver(GlobalSettings globalSettings, Handler handler, String str, int i) {
        super(handler);
        this.mSettingsProxy = globalSettings;
        this.mSettingName = str;
        this.mDefaultValue = i;
        this.mObservedValue = i;
    }

    public abstract void handleValueChanged(int i, boolean z);

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        int i = this.mSettingsProxy.getInt(this.mDefaultValue, this.mSettingName);
        boolean z2 = i != this.mObservedValue;
        this.mObservedValue = i;
        handleValueChanged(i, z2);
    }

    public final void setListening(boolean z) {
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        if (!z) {
            this.mSettingsProxy.unregisterContentObserverAsync(this);
            this.mObservedValue = this.mDefaultValue;
            return;
        }
        this.mObservedValue = this.mSettingsProxy.getInt(this.mDefaultValue, this.mSettingName);
        GlobalSettings globalSettings = this.mSettingsProxy;
        String str = this.mSettingName;
        ((GlobalSettingsImpl) globalSettings).getClass();
        Uri uriFor = Settings.Global.getUriFor(str);
        SettingObserver$$ExternalSyntheticLambda0 settingObserver$$ExternalSyntheticLambda0 = new SettingObserver$$ExternalSyntheticLambda0();
        settingObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(((GlobalSettingsImpl) globalSettings).mSettingsScope, "registerContentObserverAsync-H", null, null, new SettingsProxy.AnonymousClass8(uriFor, false, this, settingObserver$$ExternalSyntheticLambda0, null), 6);
    }
}
