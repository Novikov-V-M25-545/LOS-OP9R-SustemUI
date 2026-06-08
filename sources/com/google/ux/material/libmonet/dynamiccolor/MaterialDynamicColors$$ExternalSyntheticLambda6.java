package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda6 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return MaterialDynamicColors.colorSpec.surfaceContainerHighest();
            case 1:
                return MaterialDynamicColors.colorSpec.onBackground();
            case 2:
                return MaterialDynamicColors.colorSpec.surface();
            case 3:
                return MaterialDynamicColors.colorSpec.surfaceDim();
            case 4:
                return MaterialDynamicColors.colorSpec.onSurface();
            case 5:
                return MaterialDynamicColors.colorSpec.surfaceVariant();
            default:
                return MaterialDynamicColors.colorSpec.onSurfaceVariant();
        }
    }
}
