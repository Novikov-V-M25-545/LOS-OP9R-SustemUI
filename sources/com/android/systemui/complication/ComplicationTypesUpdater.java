package com.android.systemui.complication;

import android.database.ContentObserver;
import android.os.UserHandle;
import com.android.settingslib.dream.DreamBackend;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationTypesUpdater extends ConditionalCoreStartable {
    public DreamBackend mDreamBackend;
    public DreamOverlayStateController mDreamOverlayStateController;
    public Executor mExecutor;
    public SecureSettings mSecureSettings;

    /* JADX INFO: renamed from: com.android.systemui.complication.ComplicationTypesUpdater$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ContentObserver {
        public AnonymousClass1() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Executor executor = ComplicationTypesUpdater.this.mExecutor;
            ComplicationTypesUpdater$1$$ExternalSyntheticLambda0 complicationTypesUpdater$1$$ExternalSyntheticLambda0 = new ComplicationTypesUpdater$1$$ExternalSyntheticLambda0();
            complicationTypesUpdater$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(complicationTypesUpdater$1$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        SecureSettings secureSettings = this.mSecureSettings;
        secureSettings.registerContentObserverForUserSync("screensaver_complications_enabled", anonymousClass1, UserHandle.myUserId());
        secureSettings.registerContentObserverForUserSync("screensaver_home_controls_enabled", anonymousClass1, UserHandle.myUserId());
        secureSettings.registerContentObserverForUserSync("lockscreen_show_controls", anonymousClass1, UserHandle.myUserId());
        anonymousClass1.onChange(false);
    }
}
