package androidx.compose.ui.node;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnPositionedDispatcher$Companion$DepthComparator implements Comparator {
    public static final OnPositionedDispatcher$Companion$DepthComparator INSTANCE = new OnPositionedDispatcher$Companion$DepthComparator();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        LayoutNode layoutNode = (LayoutNode) obj;
        LayoutNode layoutNode2 = (LayoutNode) obj2;
        int iCompare = Intrinsics.compare(layoutNode2.depth, layoutNode.depth);
        return iCompare != 0 ? iCompare : Intrinsics.compare(layoutNode.hashCode(), layoutNode2.hashCode());
    }
}
