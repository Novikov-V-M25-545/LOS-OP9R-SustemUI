package com.android.systemui.bouncer.data.repository;

import android.content.Context;
import com.android.systemui.authentication.shared.model.BouncerInputSide;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.util.settings.GlobalSettings;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerRepository {
    public final Context applicationContext;
    public final FeatureFlagsClassicDebug flags;
    public final GlobalSettings globalSettings;
    public final StateFlowImpl lastRecordedLockscreenTouchPosition;
    public final StateFlowImpl preferredBouncerInputSide;
    public final StateFlowImpl scale = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));

    public BouncerRepository(Context context, GlobalSettings globalSettings, FeatureFlagsClassicDebug featureFlagsClassicDebug) {
        this.applicationContext = context;
        this.globalSettings = globalSettings;
        this.flags = featureFlagsClassicDebug;
        int i = globalSettings.getInt(-1, "one_handed_keyguard_side");
        this.preferredBouncerInputSide = StateFlowKt.MutableStateFlow(i != 0 ? i != 1 ? null : BouncerInputSide.RIGHT : BouncerInputSide.LEFT);
        this.lastRecordedLockscreenTouchPosition = StateFlowKt.MutableStateFlow(null);
    }
}
