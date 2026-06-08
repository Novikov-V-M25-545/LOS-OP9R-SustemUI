package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SelectionManagerKt {
    public static final Rect visibleBounds(LayoutCoordinates layoutCoordinates) {
        Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
        long jMo560windowToLocalMKHz9U = layoutCoordinates.mo560windowToLocalMKHz9U(rectBoundsInWindow.m393getTopLeftF1C5BW0());
        long jMo560windowToLocalMKHz9U2 = layoutCoordinates.mo560windowToLocalMKHz9U(rectBoundsInWindow.m390getBottomRightF1C5BW0());
        return new Rect(Float.intBitsToFloat((int) (jMo560windowToLocalMKHz9U >> 32)), Float.intBitsToFloat((int) (jMo560windowToLocalMKHz9U & 4294967295L)), Float.intBitsToFloat((int) (jMo560windowToLocalMKHz9U2 >> 32)), Float.intBitsToFloat((int) (jMo560windowToLocalMKHz9U2 & 4294967295L)));
    }
}
