package androidx.core.view;

import android.view.ViewGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewGroupKt {
    public static final ViewGroupKt$children$1 getChildren(ViewGroup viewGroup) {
        ViewGroupKt$children$1 viewGroupKt$children$1 = new ViewGroupKt$children$1();
        viewGroupKt$children$1.$this_children = viewGroup;
        VarHandle.storeStoreFence();
        return viewGroupKt$children$1;
    }
}
