package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 implements EventsImpl {
    public final /* synthetic */ EventsImpl $calm$inlined;
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(NameData nameData, EventsImpl eventsImpl, int i) {
        this.$r8$classId = i;
        this.$nameData$inlined = nameData;
        this.$calm$inlined = eventsImpl;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        switch (this.$r8$classId) {
            case 0:
                ActivationResult activationResultActivate = ((DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1) this.$calm$inlined).activate(evalScope, schedulable);
                if (activationResultActivate == null) {
                    return null;
                }
                NodeConnection nodeConnection = activationResultActivate.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, IncrementalImplKt$calmUpdates$changes$2.INSTANCE), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
            case 1:
                ActivationResult activationResultActivate2 = ((DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1) this.$calm$inlined).activate(evalScope, schedulable);
                if (activationResultActivate2 == null) {
                    return null;
                }
                NodeConnection nodeConnection2 = activationResultActivate2.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection2.directUpstream, IncrementalImplKt$calmUpdates$changes$2.INSTANCE$1), nodeConnection2.schedulerUpstream), activationResultActivate2.needsEval);
            default:
                ActivationResult activationResultActivate3 = ((PullNodesKt$cached$$inlined$EventsImplCheap$1) this.$calm$inlined).activate(evalScope, schedulable);
                if (activationResultActivate3 == null) {
                    return null;
                }
                NodeConnection nodeConnection3 = activationResultActivate3.connection;
                return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection3.directUpstream, FilterNodeKt$filterPresentImpl$1.INSTANCE), nodeConnection3.schedulerUpstream), activationResultActivate3.needsEval);
        }
    }
}
