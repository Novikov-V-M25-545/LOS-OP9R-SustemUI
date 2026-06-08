package com.android.systemui.complication;

import android.provider.Settings;
import android.util.ArraySet;
import com.android.settingslib.dream.DreamBackend;
import com.android.systemui.complication.ComplicationTypesUpdater;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.DreamOverlayStateController$availableComplicationTypes$1;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationTypesUpdater$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ComplicationTypesUpdater.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ComplicationTypesUpdater complicationTypesUpdater = ComplicationTypesUpdater.this;
        DreamOverlayStateController dreamOverlayStateController = complicationTypesUpdater.mDreamOverlayStateController;
        DreamBackend dreamBackend = complicationTypesUpdater.mDreamBackend;
        ArraySet arraySet = Settings.Secure.getInt(dreamBackend.mContext.getContentResolver(), "screensaver_complications_enabled", 1) == 1 ? new ArraySet(dreamBackend.mSupportedComplications) : new ArraySet();
        if (Settings.Secure.getInt(dreamBackend.mContext.getContentResolver(), "lockscreen_show_controls", 0) != 1 || Settings.Secure.getInt(dreamBackend.mContext.getContentResolver(), "screensaver_home_controls_enabled", 1) != 1) {
            arraySet.remove(6);
        } else if (dreamBackend.mSupportedComplications.contains(6)) {
            arraySet.add(6);
        }
        int iReduce = arraySet.stream().mapToInt(new ComplicationUtils$$ExternalSyntheticLambda0()).reduce(0, new ComplicationUtils$$ExternalSyntheticLambda1());
        Executor executor = dreamOverlayStateController.executor;
        DreamOverlayStateController$availableComplicationTypes$1 dreamOverlayStateController$availableComplicationTypes$1 = new DreamOverlayStateController$availableComplicationTypes$1();
        dreamOverlayStateController$availableComplicationTypes$1.this$0 = dreamOverlayStateController;
        dreamOverlayStateController$availableComplicationTypes$1.$types = iReduce;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStateController$availableComplicationTypes$1);
    }
}
