package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1 implements EventsImpl {
    public final /* synthetic */ NameData $nameData$inlined;
    public final /* synthetic */ MuxLifecycle $switchPromptImpl$inlined;

    public MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(NameData nameData, MuxLifecycle muxLifecycle) {
        this.$nameData$inlined = nameData;
        this.$switchPromptImpl$inlined = muxLifecycle;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        ActivationResult activationResultActivate = this.$switchPromptImpl$inlined.activate(evalScope, schedulable);
        if (activationResultActivate == null) {
            return null;
        }
        NodeConnection nodeConnection = activationResultActivate.connection;
        return new ActivationResult(new NodeConnection(new MapNode(this.$nameData$inlined, nodeConnection.directUpstream, MuxPromptKt$switchPromptImplSingle$2.INSTANCE), nodeConnection.schedulerUpstream), activationResultActivate.needsEval);
    }
}
