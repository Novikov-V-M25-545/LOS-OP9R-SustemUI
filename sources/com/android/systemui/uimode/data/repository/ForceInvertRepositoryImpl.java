package com.android.systemui.uimode.data.repository;

import android.app.UiModeManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ForceInvertRepositoryImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final Flow isForceInvertDark;
    public final UiModeManager uiModeManager;

    public ForceInvertRepositoryImpl(UiModeManager uiModeManager, CoroutineDispatcher coroutineDispatcher) {
        this.uiModeManager = uiModeManager;
        this.bgDispatcher = coroutineDispatcher;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ForceInvertRepositoryImpl$isForceInvertDark$1(this, null)), new ForceInvertRepositoryImpl$special$$inlined$emitOnStart$1(2, null));
        ForceInvertRepositoryImpl$special$$inlined$map$1 forceInvertRepositoryImpl$special$$inlined$map$1 = new ForceInvertRepositoryImpl$special$$inlined$map$1();
        forceInvertRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        forceInvertRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isForceInvertDark = FlowKt.flowOn(FlowKt.distinctUntilChanged(forceInvertRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }
}
