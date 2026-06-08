package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTriggers;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ DozeMachine.State f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        DozeMachine.State state = this.f$1;
        int i = this.f$2;
        Boolean bool = (Boolean) obj;
        dozeTriggers.getClass();
        if ((bool == null || !bool.booleanValue()) && state == DozeMachine.State.DOZE) {
            dozeTriggers.mMachine.requestState(DozeMachine.State.DOZE_AOD);
            Optional optionalOfNullable = Optional.ofNullable(DozeTriggers.DozingUpdateUiEvent.fromReason(i));
            DozeTriggers$$ExternalSyntheticLambda3 dozeTriggers$$ExternalSyntheticLambda3 = new DozeTriggers$$ExternalSyntheticLambda3(2);
            dozeTriggers$$ExternalSyntheticLambda3.f$0 = dozeTriggers;
            VarHandle.storeStoreFence();
            optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda3);
        }
    }
}
