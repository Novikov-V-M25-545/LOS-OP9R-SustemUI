package com.android.wm.shell.common;

import android.graphics.Rect;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1 implements Comparator {
    public /* synthetic */ boolean $findAbove$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z = this.$findAbove$inlined;
        int i = ((Rect) obj).top;
        if (z) {
            i = -i;
        }
        Rect rect = (Rect) obj2;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(i), Integer.valueOf(this.$findAbove$inlined ? -rect.top : rect.top));
    }
}
