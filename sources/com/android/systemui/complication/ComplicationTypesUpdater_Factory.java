package com.android.systemui.complication;

import com.android.settingslib.dream.DreamBackend;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.settings.SecureSettings;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComplicationTypesUpdater_Factory implements Provider {
    public static ComplicationTypesUpdater newInstance(DreamBackend dreamBackend, Executor executor, SecureSettings secureSettings, DreamOverlayStateController dreamOverlayStateController, Monitor monitor) {
        ComplicationTypesUpdater complicationTypesUpdater = new ComplicationTypesUpdater(monitor);
        complicationTypesUpdater.mDreamBackend = dreamBackend;
        complicationTypesUpdater.mExecutor = executor;
        complicationTypesUpdater.mSecureSettings = secureSettings;
        complicationTypesUpdater.mDreamOverlayStateController = dreamOverlayStateController;
        VarHandle.storeStoreFence();
        return complicationTypesUpdater;
    }
}
