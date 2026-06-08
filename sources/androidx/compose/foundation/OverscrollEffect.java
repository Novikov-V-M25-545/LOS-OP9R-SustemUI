package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface OverscrollEffect {
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    Object mo24applyToFlingBMRW4eQ(long j, Function2 function2, ContinuationImpl continuationImpl);

    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    long mo25applyToScrollRhakbz0(long j, int i, Function1 function1);

    default Modifier getEffectModifier() {
        return Modifier.Companion;
    }

    default DelegatableNode getNode() {
        return new OverscrollEffect$node$1();
    }

    boolean isInProgress();
}
