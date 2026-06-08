package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MutableSelectionState {
    public ParcelableSnapshotMutableState placementEnabled$delegate;
    public ParcelableSnapshotMutableState placementEvent$delegate;
    public ParcelableSnapshotMutableState selection$delegate;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MutableSelectionState.this.tileStateFor(null, null, false, this);
        }
    }

    public final boolean getPlacementEnabled() {
        return ((Boolean) this.placementEnabled$delegate.getValue()).booleanValue();
    }

    public final TileSpec getSelection() {
        return (TileSpec) this.selection$delegate.getValue();
    }

    public final void onTap(TileSpec tileSpec) {
        if (getPlacementEnabled() && Intrinsics.areEqual(getSelection(), tileSpec)) {
            setPlacementEnabled(false);
            return;
        }
        if (getPlacementEnabled()) {
            placeTileAt(tileSpec);
        } else if (Intrinsics.areEqual(getSelection(), tileSpec)) {
            unSelect();
        } else {
            setSelection(tileSpec);
        }
    }

    public final void placeTileAt(TileSpec tileSpec) {
        if (getPlacementEnabled()) {
            TileSpec selection = getSelection();
            if (selection != null) {
                PlacementEvent.PlaceToTileSpec placeToTileSpec = new PlacementEvent.PlaceToTileSpec();
                placeToTileSpec.movingSpec = selection;
                placeToTileSpec.targetSpec = tileSpec;
                VarHandle.storeStoreFence();
                this.placementEvent$delegate.setValue(placeToTileSpec);
            }
            setPlacementEnabled(false);
        }
    }

    public final void setPlacementEnabled(boolean z) {
        this.placementEnabled$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setSelection(TileSpec tileSpec) {
        this.selection$delegate.setValue(tileSpec);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object tileStateFor(com.android.systemui.qs.pipeline.shared.TileSpec r5, com.android.systemui.qs.panels.ui.compose.selection.TileState r6, boolean r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1 r0 = (com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1 r0 = new com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState$tileStateFor$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$1
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = (com.android.systemui.qs.panels.ui.compose.selection.TileState) r4
            java.lang.Object r4 = r0.L$0
            com.android.systemui.qs.pipeline.shared.TileSpec r4 = (com.android.systemui.qs.pipeline.shared.TileSpec) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r4.getPlacementEnabled()
            if (r8 == 0) goto L4d
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = r4.getSelection()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r8 == 0) goto L4d
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Placeable
            return r4
        L4d:
            boolean r8 = r4.getPlacementEnabled()
            if (r8 == 0) goto L56
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.GreyedOut
            return r4
        L56:
            com.android.systemui.qs.pipeline.shared.TileSpec r4 = r4.getSelection()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L7b
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.None
            if (r6 != r4) goto L78
            if (r7 == 0) goto L78
            r4 = 0
            r0.L$0 = r4
            r0.L$1 = r4
            r0.Z$0 = r7
            r0.label = r3
            r4 = 250(0xfa, double:1.235E-321)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r4 != r1) goto L78
            return r1
        L78:
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Selected
            return r4
        L7b:
            if (r7 == 0) goto L80
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.Removable
            return r4
        L80:
            com.android.systemui.qs.panels.ui.compose.selection.TileState r4 = com.android.systemui.qs.panels.ui.compose.selection.TileState.None
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState.tileStateFor(com.android.systemui.qs.pipeline.shared.TileSpec, com.android.systemui.qs.panels.ui.compose.selection.TileState, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void unSelect() {
        setSelection(null);
        setPlacementEnabled(false);
    }
}
