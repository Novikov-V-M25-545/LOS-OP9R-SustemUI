package com.android.systemui.communal.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetTrampolineInteractor$waitForNewForegroundTask$2$1 implements Function1 {
    public /* synthetic */ WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 $listener;
    public /* synthetic */ WidgetTrampolineInteractor this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.this$0.taskStackChangeListeners.unregisterTaskStackListener(this.$listener);
        return Unit.INSTANCE;
    }
}
