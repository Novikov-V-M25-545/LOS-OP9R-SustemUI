package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.settingslib.notification.modes.EnableDndDialogMetricsLogger;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DoNotDisturbQuickAffordanceConfig f$0;

    public /* synthetic */ DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DoNotDisturbQuickAffordanceConfig doNotDisturbQuickAffordanceConfig = this.f$0;
        switch (i) {
            case 0:
                return FlowKt.stateIn(doNotDisturbQuickAffordanceConfig.interactor.isZenAvailable, doNotDisturbQuickAffordanceConfig.backgroundScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
            default:
                Context context = doNotDisturbQuickAffordanceConfig.context;
                return new EnableDndDialogFactory(context, new EnableDndDialogMetricsLogger(context));
        }
    }
}
