package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.kairos.util.Maybe;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BuildScopeImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) obj;
                return new LocalNetwork(buildScopeImpl.nameData, buildScopeImpl.getNetwork(), buildScopeImpl.coroutineScope, buildScopeImpl.stateScope.deathSignalLazy);
            case 1:
                ((AtomicReference) obj).set(Maybe.Absent.INSTANCE);
                return Unit.INSTANCE;
            case 2:
                return ((BuildScopeKt$$ExternalSyntheticLambda0) obj).f$0;
            default:
                Unit unit = Unit.INSTANCE;
                ((CoalescingMutableEvents) obj).emit(unit);
                return unit;
        }
    }
}
