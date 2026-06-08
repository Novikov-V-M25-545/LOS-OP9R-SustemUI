package com.android.systemui.communal.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3 implements FlowCollector {
    public static final WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3 INSTANCE = new WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3();

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        return Unit.INSTANCE;
    }
}
