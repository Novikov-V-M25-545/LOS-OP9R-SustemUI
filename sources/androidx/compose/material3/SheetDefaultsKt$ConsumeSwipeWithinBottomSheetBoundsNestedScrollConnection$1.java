package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 implements NestedScrollConnection {
    public /* synthetic */ Function1 $onFling;
    public /* synthetic */ SheetState $sheetState;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public final Object mo80onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        Function1 function1 = this.$onFling;
        Orientation orientation = Orientation.Vertical;
        function1.invoke(new Float(Velocity.m778getYimpl(j2)));
        return Velocity.m775boximpl(j2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public final long mo81onPostScrollDzOQY0M(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        AnchoredDraggableState anchoredDraggableState = this.$sheetState.anchoredDraggableState;
        Orientation orientation = Orientation.Vertical;
        return toOffset(anchoredDraggableState.dispatchRawDelta(Float.intBitsToFloat((int) (4294967295L & j2))));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
    public final Object mo289onPreFlingQWom1Mo(long j, Continuation continuation) {
        Orientation orientation = Orientation.Vertical;
        float fM778getYimpl = Velocity.m778getYimpl(j);
        SheetState sheetState = this.$sheetState;
        float fRequireOffset = sheetState.anchoredDraggableState.requireOffset();
        float fMinAnchor = sheetState.anchoredDraggableState.getAnchors().minAnchor();
        if (fM778getYimpl >= 0.0f || fRequireOffset <= fMinAnchor) {
            j = 0;
        } else {
            this.$onFling.invoke(new Float(fM778getYimpl));
        }
        return Velocity.m775boximpl(j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public final long mo171onPreScrollOzD1aCk(int i, long j) {
        Orientation orientation = Orientation.Vertical;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        return toOffset(this.$sheetState.anchoredDraggableState.dispatchRawDelta(fIntBitsToFloat));
    }

    public final long toOffset(float f) {
        Orientation orientation = Orientation.Vertical;
        Orientation orientation2 = Orientation.Vertical;
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
