package com.android.systemui.display.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.shared.ShellTransitions;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusedDisplayRepositoryImpl implements FocusedDisplayRepository {
    public final Executor backgroundExecutor;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 focusTransitionData;
    public final ReadonlyStateFlow focusedDisplayId;
    public final ReadonlyStateFlow globallyFocusedTask;

    public FocusedDisplayRepositoryImpl(CoroutineScope coroutineScope, Executor executor, ShellTransitions shellTransitions, LogBuffer logBuffer) {
        this.backgroundExecutor = executor;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new FocusedDisplayRepositoryImpl$focusTransitionData$1(shellTransitions, this, null)), new FocusedDisplayRepositoryImpl$focusTransitionData$2(logBuffer, null));
        this.focusTransitionData = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        FocusedDisplayRepositoryImpl$special$$inlined$map$1 focusedDisplayRepositoryImpl$special$$inlined$map$1 = new FocusedDisplayRepositoryImpl$special$$inlined$map$1(0);
        focusedDisplayRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.focusedDisplayId = FlowKt.stateIn(focusedDisplayRepositoryImpl$special$$inlined$map$1, coroutineScope, startedEagerly, 0);
        FocusedDisplayRepositoryImpl$special$$inlined$map$1 focusedDisplayRepositoryImpl$special$$inlined$map$12 = new FocusedDisplayRepositoryImpl$special$$inlined$map$1(1);
        focusedDisplayRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        this.globallyFocusedTask = FlowKt.stateIn(focusedDisplayRepositoryImpl$special$$inlined$map$12, coroutineScope, startedEagerly, null);
    }
}
