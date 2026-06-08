package com.android.compose.animation.scene;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Element {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long SizeUnspecified;
    public ElementKey key;
    public TransitionState.Transition lastTransition;
    public SnapshotStateMap stateByContent;
    public boolean wasDrawnInAnyContent;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public float alphaBeforeInterruption;
        public float alphaInterruptionDelta;
        public ListBuilder contents;
        public float lastAlpha;
        public long lastOffset;
        public Scale lastScale;
        public long lastSize;
        public Set nodes;
        public long offsetBeforeInterruption;
        public long offsetInterruptionDelta;
        public Scale scaleBeforeInterruption;
        public Scale scaleInterruptionDelta;
        public long sizeBeforeInterruption;
        public long sizeInterruptionDelta;
        public ParcelableSnapshotMutableState targetOffset$delegate;
        public ParcelableSnapshotMutableState targetSize$delegate;

        /* JADX INFO: renamed from: getTargetSize-YbymL2g, reason: not valid java name */
        public final long m831getTargetSizeYbymL2g() {
            return ((IntSize) this.targetSize$delegate.getValue()).packedValue;
        }
    }

    static {
        long j = Integer.MAX_VALUE;
        SizeUnspecified = (j & 4294967295L) | (j << 32);
    }

    public final String toString() {
        return "Element(key=" + this.key + ")";
    }
}
