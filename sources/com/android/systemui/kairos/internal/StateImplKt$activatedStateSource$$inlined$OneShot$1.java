package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.Schedulable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateImplKt$activatedStateSource$$inlined$OneShot$1 implements Function2 {
    public final /* synthetic */ DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 $calm$inlined;
    public final /* synthetic */ StateSource $store$inlined;

    public StateImplKt$activatedStateSource$$inlined$OneShot$1(DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1, StateSource stateSource) {
        this.$calm$inlined = demuxImpl$eventsForKey$$inlined$EventsImplCheap$1;
        this.$store$inlined = stateSource;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = (EvalScope) obj;
        StateSource stateSource = this.$store$inlined;
        ActivationResult activationResultActivate = this.$calm$inlined.activate(evalScope, new Schedulable.S(stateSource));
        if (activationResultActivate != null) {
            NodeConnection nodeConnection = activationResultActivate.connection;
            boolean z = activationResultActivate.needsEval;
            stateSource.upstreamConnection = nodeConnection;
            if (z) {
                nodeConnection.directUpstream.getPushEvent(evalScope);
            }
        }
        return Unit.INSTANCE;
    }
}
