package com.android.systemui.tuner;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.util.settings.GlobalSettings;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TunerActivity_Factory implements Provider {
    public static TunerActivity newInstance(DemoModeController demoModeController, GlobalSettings globalSettings) {
        return new TunerActivity(demoModeController, globalSettings);
    }
}
