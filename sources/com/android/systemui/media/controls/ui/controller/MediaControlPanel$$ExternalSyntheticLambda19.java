package com.android.systemui.media.controls.ui.controller;

import android.app.WallpaperColors;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda19 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ MediaData f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;

    @Override // java.lang.Runnable
    public final void run() {
        Drawable colorDrawable;
        boolean z;
        ColorScheme colorScheme;
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaData mediaData = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        String str = this.f$5;
        int i4 = this.f$6;
        boolean z2 = this.f$7;
        Icon icon = mediaData.artwork;
        String str2 = mediaData.packageName;
        WallpaperColors wallpaperColor = mediaControlPanel.getWallpaperColor(icon);
        if (wallpaperColor != null) {
            colorScheme = new ColorScheme(wallpaperColor, 6);
            colorDrawable = mediaControlPanel.addGradientToPlayerAlbum(icon, colorScheme, i, i2);
            z = true;
        } else {
            z = false;
            colorDrawable = new ColorDrawable(0);
            try {
                colorScheme = new ColorScheme(WallpaperColors.fromDrawable(mediaControlPanel.mContext.getPackageManager().getApplicationIcon(str2)), 6);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaControlPanel", "Cannot find icon for package " + str2, e);
                colorScheme = null;
            }
        }
        DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
        MediaControlPanel$$ExternalSyntheticLambda23 mediaControlPanel$$ExternalSyntheticLambda23 = new MediaControlPanel$$ExternalSyntheticLambda23();
        mediaControlPanel$$ExternalSyntheticLambda23.f$0 = mediaControlPanel;
        mediaControlPanel$$ExternalSyntheticLambda23.f$1 = i3;
        mediaControlPanel$$ExternalSyntheticLambda23.f$2 = str;
        mediaControlPanel$$ExternalSyntheticLambda23.f$3 = i4;
        mediaControlPanel$$ExternalSyntheticLambda23.f$4 = colorScheme;
        mediaControlPanel$$ExternalSyntheticLambda23.f$5 = z2;
        mediaControlPanel$$ExternalSyntheticLambda23.f$6 = z;
        mediaControlPanel$$ExternalSyntheticLambda23.f$7 = colorDrawable;
        mediaControlPanel$$ExternalSyntheticLambda23.f$8 = i;
        mediaControlPanel$$ExternalSyntheticLambda23.f$9 = i2;
        mediaControlPanel$$ExternalSyntheticLambda23.f$10 = mediaData;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda23);
    }
}
