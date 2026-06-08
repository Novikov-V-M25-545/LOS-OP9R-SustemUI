package com.android.systemui.lowlight.data.repository;

import android.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LowLightSettingsRepositoryImpl f$0;

    public /* synthetic */ LowLightSettingsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(lowLightSettingsRepositoryImpl.resources.getBoolean(R.bool.config_navBarDefaultTransparent));
            case 1:
                return Integer.valueOf(lowLightSettingsRepositoryImpl.resources.getInteger(R.integer.config_minMillisBetweenInputUserActivityEvents));
            default:
                return Boolean.valueOf(lowLightSettingsRepositoryImpl.resources.getBoolean(com.android.wm.shell.R.bool.config_allowLowLightBehaviorWhenLocked));
        }
    }
}
