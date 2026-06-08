package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ BuildScopeImpl f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData nameData = this.f$0;
        BuildScopeImpl buildScopeImpl = this.f$1;
        Function2 function2 = this.f$2;
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = this.f$3;
        BuildScopeImpl$$ExternalSyntheticLambda2 buildScopeImpl$$ExternalSyntheticLambda2 = new BuildScopeImpl$$ExternalSyntheticLambda2(1);
        buildScopeImpl$$ExternalSyntheticLambda2.f$0 = function2;
        VarHandle.storeStoreFence();
        Network network = buildScopeImpl.getNetwork();
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(2);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = buildScopeKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        CoalescingMutableEvents coalescingMutableEvents = new CoalescingMutableEvents(nameData, buildScopeImpl$$ExternalSyntheticLambda2, network, buildScopeImpl$$ExternalSyntheticLambda1, (InputNode) obj);
        BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1 = new BuildScopeImpl$coalescingEvents$1$1();
        buildScopeImpl$coalescingEvents$1$1.$events = coalescingMutableEvents;
        VarHandle.storeStoreFence();
        return new Pair(coalescingMutableEvents, buildScopeImpl$coalescingEvents$1$1);
    }
}
