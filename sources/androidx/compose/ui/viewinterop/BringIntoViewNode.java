package androidx.compose.ui.viewinterop;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BringIntoViewNode extends Modifier.Node {
    public Function1 onRequesterReady;
    public Function1 requester;

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.onRequesterReady.invoke(this.requester);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.onRequesterReady.invoke(null);
    }
}
