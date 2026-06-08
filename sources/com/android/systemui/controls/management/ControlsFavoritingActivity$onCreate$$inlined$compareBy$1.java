package com.android.systemui.controls.management;

import java.util.Comparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ Comparator $comparator;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.$comparator.compare(((StructureContainer) obj).structureName, ((StructureContainer) obj2).structureName);
    }
}
