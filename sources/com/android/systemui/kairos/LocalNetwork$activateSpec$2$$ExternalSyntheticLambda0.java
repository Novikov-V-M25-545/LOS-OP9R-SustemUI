package com.android.systemui.kairos;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ CoalescingMutableEvents f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        CoalescingMutableEvents coalescingMutableEvents = this.f$1;
        Object obj2 = ref$ObjectRef.element;
        (obj2 == null ? null : (DisposableHandle) obj2).dispose();
        Unit unit = Unit.INSTANCE;
        coalescingMutableEvents.emit(unit);
        return unit;
    }
}
