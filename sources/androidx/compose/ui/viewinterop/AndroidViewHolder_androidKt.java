package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.node.LayoutNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidViewHolder_androidKt {
    public static final AndroidViewHolder_androidKt$NoOpScrollConnection$1 NoOpScrollConnection = new AndroidViewHolder_androidKt$NoOpScrollConnection$1();

    public static final void access$layoutAccordingTo(View view, LayoutNode layoutNode) {
        long jMo554localToRootMKHz9U = layoutNode.nodes.innerCoordinator.mo554localToRootMKHz9U(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jMo554localToRootMKHz9U >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jMo554localToRootMKHz9U & 4294967295L)));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }
}
