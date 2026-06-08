package com.android.systemui.cursorposition.data.repository;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiDisplayCursorPositionRepositoryImpl {
    public final ReadonlyStateFlow cursorPositions;
    public final PerDisplayRepository cursorRepositories;
    public final DisplayRepositoryImpl displayRepository;

    public MultiDisplayCursorPositionRepositoryImpl(DisplayRepositoryImpl displayRepositoryImpl, CoroutineScope coroutineScope, PerDisplayRepository perDisplayRepository) {
        Flow channelFlowMerge;
        this.displayRepository = displayRepositoryImpl;
        this.cursorRepositories = perDisplayRepository;
        Flow displayAdditionEvent = displayRepositoryImpl.displayRepositoryFromLib.getDisplayAdditionEvent();
        MultiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1 multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1 = new MultiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1();
        multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = displayAdditionEvent;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(multiDisplayCursorPositionRepositoryImpl$special$$inlined$mapNotNull$1, new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(this, null));
        MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 = new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(this, null);
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        FlowKt__MergeKt$flatMapMerge$$inlined$map$1 flowKt__MergeKt$flatMapMerge$$inlined$map$1 = new FlowKt__MergeKt$flatMapMerge$$inlined$map$1(0);
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        flowKt__MergeKt$flatMapMerge$$inlined$map$1.$transform$inlined$1 = multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3;
        VarHandle.storeStoreFence();
        if (i <= 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Expected positive concurrency level, but had ").toString());
        }
        if (i == 1) {
            FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 = new FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1();
            flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1.$this_flattenConcat$inlined = flowKt__MergeKt$flatMapMerge$$inlined$map$1;
            VarHandle.storeStoreFence();
            channelFlowMerge = flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
        } else {
            channelFlowMerge = new ChannelFlowMerge(flowKt__MergeKt$flatMapMerge$$inlined$map$1, i, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
        }
        this.cursorPositions = FlowKt.stateIn(channelFlowMerge, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }
}
