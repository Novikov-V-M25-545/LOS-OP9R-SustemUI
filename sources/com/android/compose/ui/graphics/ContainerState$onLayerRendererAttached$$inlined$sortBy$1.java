package com.android.compose.ui.graphics;

import com.android.compose.ui.graphics.DrawInContainerNode;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContainerState$onLayerRendererAttached$$inlined$sortBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Float.valueOf(((DrawInContainerNode.LayerWithRenderer) obj).this$0.zIndex$delegate.getFloatValue()), Float.valueOf(((DrawInContainerNode.LayerWithRenderer) obj2).this$0.zIndex$delegate.getFloatValue()));
    }
}
