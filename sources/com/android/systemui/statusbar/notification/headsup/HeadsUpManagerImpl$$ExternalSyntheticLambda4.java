package com.android.systemui.statusbar.notification.headsup;

import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() != headsUpManagerImpl.mIsShadeOrQsExpanded) {
            headsUpManagerImpl.mIsShadeOrQsExpanded = bool.booleanValue();
            if (bool.booleanValue()) {
                StateFlowImpl stateFlowImpl = headsUpManagerImpl.mHeadsUpAnimatingAway;
                Boolean bool2 = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool2);
            }
        }
    }
}
