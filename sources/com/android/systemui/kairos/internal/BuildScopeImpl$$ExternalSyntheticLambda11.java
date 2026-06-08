package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.Maybe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Unit unit = Unit.INSTANCE;
                ((CoalescingMutableEvents) obj2).emit(unit);
                return unit;
            default:
                ((EvalScope) obj).scheduleDeactivation((Output) ((Maybe.Present) ((Maybe) obj2)).value);
                return Unit.INSTANCE;
        }
    }
}
