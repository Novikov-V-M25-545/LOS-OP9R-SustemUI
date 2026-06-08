package androidx.compose.foundation.text.selection;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HandlePositionProvider implements PopupPositionProvider {
    public Alignment handleReferencePoint;
    public OffsetProvider positionProvider;
    public long prevPosition;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public final long mo49calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        long jMo189provideF1C5BW0 = this.positionProvider.mo189provideF1C5BW0();
        if ((9223372034707292159L & jMo189provideF1C5BW0) == 9205357640488583168L) {
            jMo189provideF1C5BW0 = this.prevPosition;
        }
        this.prevPosition = jMo189provideF1C5BW0;
        return IntOffset.m752plusqkQi6aY(IntOffset.m752plusqkQi6aY(intRect.m758getTopLeftnOccac(), IntOffsetKt.m755roundk4lQ0M(jMo189provideF1C5BW0)), this.handleReferencePoint.mo342alignKFBX0sM(j2, 0L, layoutDirection));
    }
}
