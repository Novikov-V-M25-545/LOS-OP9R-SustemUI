package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchableSurfaceKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ CommunalViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SharedFlowImpl sharedFlowImpl = ((BaseCommunalViewModel) this.f$0).communalInteractor._userActivity;
        Unit unit = Unit.INSTANCE;
        sharedFlowImpl.tryEmit(unit);
        return unit;
    }
}
