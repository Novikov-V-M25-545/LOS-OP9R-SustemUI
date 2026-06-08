package com.android.systemui.media.dialog;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputColorSchemeDynamic extends MediaOutputColorScheme {
    public DynamicScheme mMaterialScheme;

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnPrimary() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.onPrimary().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnSurface() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.onSurface().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnSurfaceVariant() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.onSurfaceVariant().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOutline() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.outline().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOutlineVariant() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.outlineVariant().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getPrimary() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.primary().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSecondaryContainer() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.secondaryContainer().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSurfaceContainer() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.surfaceContainer().getArgb(dynamicScheme);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSurfaceContainerHigh() {
        DynamicScheme dynamicScheme = this.mMaterialScheme;
        dynamicScheme.getClass();
        return MaterialDynamicColors.colorSpec.surfaceContainerHigh().getArgb(dynamicScheme);
    }
}
