package androidx.core.view;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewGroupKt$children$1 implements Sequence {
    public /* synthetic */ ViewGroup $this_children;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        ViewGroup viewGroup = this.$this_children;
        ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = new ViewGroupKt$iterator$1();
        viewGroupKt$iterator$1.$this_iterator = viewGroup;
        VarHandle.storeStoreFence();
        return viewGroupKt$iterator$1;
    }
}
