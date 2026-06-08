package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputColorSchemeSystem extends MediaOutputColorScheme {
    public Context mContext;

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnPrimary() {
        return this.mContext.getColor(R.color.media_dialog_on_primary);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnSurface() {
        return this.mContext.getColor(R.color.media_dialog_on_surface);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOnSurfaceVariant() {
        return this.mContext.getColor(R.color.media_dialog_on_surface_variant);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOutline() {
        return this.mContext.getColor(R.color.media_dialog_outline);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getOutlineVariant() {
        return this.mContext.getColor(R.color.media_dialog_outline_variant);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getPrimary() {
        return this.mContext.getColor(R.color.media_dialog_primary);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSecondaryContainer() {
        return this.mContext.getColor(R.color.media_dialog_secondary_container);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSurfaceContainer() {
        return this.mContext.getColor(R.color.media_dialog_surface_container);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public final int getSurfaceContainerHigh() {
        return this.mContext.getColor(R.color.media_dialog_surface_container_high);
    }
}
