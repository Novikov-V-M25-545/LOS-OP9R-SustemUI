package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalLoop;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateLoop;
import com.android.systemui.kairos.internal.CompletableLazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KairosBuilderImpl$buildState$1$1 implements KairosActivatable {
    public /* synthetic */ Function1 $block;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_apply;

    public /* synthetic */ KairosBuilderImpl$buildState$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        switch (this.$r8$classId) {
            case 0:
                StateLoop stateLoop = (StateLoop) this.$this_apply;
                State state = (State) this.$block.invoke(buildScope);
                CompletableLazy completableLazy = stateLoop.deferred;
                if (state != null) {
                    if (completableLazy.isInitialized()) {
                        throw new IllegalStateException("StateLoop.loopback has already been set.");
                    }
                    completableLazy.setValue(state);
                    return;
                }
                return;
            case 1:
                ((EventsLoop) this.$this_apply).setLoopback((Events) this.$block.invoke(buildScope));
                return;
            default:
                IncrementalLoop incrementalLoop = (IncrementalLoop) this.$this_apply;
                Incremental incremental = (Incremental) this.$block.invoke(buildScope);
                CompletableLazy completableLazy2 = incrementalLoop.deferred;
                if (incremental != null) {
                    if (!completableLazy2.isInitialized()) {
                        completableLazy2.setValue(incremental);
                        return;
                    }
                    throw new IllegalStateException(("IncrementalLoop(" + incrementalLoop.nameData + ").loopback has already been set.").toString());
                }
                return;
        }
    }
}
