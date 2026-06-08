package com.android.systemui.mediarouter.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouterRepositoryImpl {
    public final CastControllerImpl castController;
    public final ReadonlyStateFlow castDevices;
    public final LogBuffer logger;

    public MediaRouterRepositoryImpl(CoroutineScope coroutineScope, CastControllerImpl castControllerImpl, LogBuffer logBuffer) {
        this.castController = castControllerImpl;
        this.logger = logBuffer;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new MediaRouterRepositoryImpl$castDevices$1(this, null))), new MediaRouterRepositoryImpl$castDevices$2(this, null));
        MediaRouterRepositoryImpl$special$$inlined$map$1 mediaRouterRepositoryImpl$special$$inlined$map$1 = new MediaRouterRepositoryImpl$special$$inlined$map$1();
        mediaRouterRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        this.castDevices = FlowKt.stateIn(mediaRouterRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
    }
}
