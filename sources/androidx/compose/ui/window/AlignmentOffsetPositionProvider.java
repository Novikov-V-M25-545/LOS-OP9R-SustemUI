package androidx.compose.ui.window;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlignmentOffsetPositionProvider implements PopupPositionProvider {
    public Alignment alignment;
    public long offset;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public final long mo49calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        long jMo342alignKFBX0sM = this.alignment.mo342alignKFBX0sM(0L, (((long) intRect.getHeight()) & 4294967295L) | (((long) intRect.getWidth()) << 32), layoutDirection);
        long jMo342alignKFBX0sM2 = this.alignment.mo342alignKFBX0sM(0L, j2, layoutDirection);
        long j3 = (((long) (-((int) (jMo342alignKFBX0sM2 & 4294967295L)))) & 4294967295L) | (((long) (-((int) (jMo342alignKFBX0sM2 >> 32)))) << 32);
        long j4 = this.offset;
        return IntOffset.m752plusqkQi6aY(IntOffset.m752plusqkQi6aY(IntOffset.m752plusqkQi6aY(intRect.m758getTopLeftnOccac(), jMo342alignKFBX0sM), j3), (((long) (((int) (j4 >> 32)) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1))) << 32) | (((long) ((int) (j4 & 4294967295L))) & 4294967295L));
    }
}
