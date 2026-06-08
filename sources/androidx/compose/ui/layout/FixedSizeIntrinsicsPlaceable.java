package androidx.compose.ui.layout;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FixedSizeIntrinsicsPlaceable extends Placeable {
    public FixedSizeIntrinsicsPlaceable(int i, int i2) {
        m565setMeasuredSizeozmzZPI((((long) i2) & 4294967295L) | (((long) i) << 32));
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final int get(AlignmentLine alignmentLine) {
        return ConstraintSet.Layout.UNSET_GONE_MARGIN;
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno, reason: not valid java name */
    public final void mo550placeAtf8xVGno(long j, float f, Function1 function1) {
    }
}
