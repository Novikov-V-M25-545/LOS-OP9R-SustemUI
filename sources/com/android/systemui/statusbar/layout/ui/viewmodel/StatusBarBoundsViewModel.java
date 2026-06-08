package com.android.systemui.statusbar.layout.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarBoundsViewModel extends ExclusiveActivatable {
    public final ReadonlyStateFlow _clockBounds;
    public final StateFlowImpl _dateBounds;
    public final ReadonlyStateFlow _startSideContainerBounds;
    public final ParcelableSnapshotMutableState clockBounds$delegate;
    public final Clock clockView;
    public final ParcelableSnapshotMutableState dateBounds$delegate;
    public final Hydrator hydrator;
    public final ParcelableSnapshotMutableState startSideContainerBounds$delegate;
    public final View startSideContainerView;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            StatusBarBoundsViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public StatusBarBoundsViewModel(View view, Clock clock, CoroutineScope coroutineScope) {
        this.startSideContainerView = view;
        this.clockView = clock;
        Hydrator hydrator = new Hydrator("StatusBarBoundsViewModel.hydrator", null);
        this.hydrator = hydrator;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarBoundsViewModel$_startSideContainerBounds$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new Rect());
        this._startSideContainerBounds = readonlyStateFlowStateIn;
        this.startSideContainerBounds$delegate = hydrator.hydratedStateOf("StatusBar.startSideContainerBounds", new Rect(), readonlyStateFlowStateIn);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new Rect());
        this._dateBounds = stateFlowImplMutableStateFlow;
        this.dateBounds$delegate = hydrator.hydratedStateOf("StatusBar.dateBounds", new Rect(), stateFlowImplMutableStateFlow);
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new StatusBarBoundsViewModel$_clockBounds$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new Rect());
        this._clockBounds = readonlyStateFlowStateIn2;
        this.clockBounds$delegate = hydrator.hydratedStateOf("StatusBar.clockBounds", new Rect(), readonlyStateFlowStateIn2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
