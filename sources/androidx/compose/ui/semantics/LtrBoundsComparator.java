package androidx.compose.ui.semantics;

import androidx.compose.ui.geometry.Rect;
import java.util.Comparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LtrBoundsComparator implements Comparator {
    public static final LtrBoundsComparator INSTANCE = new LtrBoundsComparator();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Rect boundsInWindow = ((SemanticsNode) obj).getBoundsInWindow();
        Rect boundsInWindow2 = ((SemanticsNode) obj2).getBoundsInWindow();
        int iCompare = Float.compare(boundsInWindow.left, boundsInWindow2.left);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(boundsInWindow.top, boundsInWindow2.top);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(boundsInWindow.bottom, boundsInWindow2.bottom);
        return iCompare3 != 0 ? iCompare3 : Float.compare(boundsInWindow.right, boundsInWindow2.right);
    }
}
