package com.android.systemui.statusbar.layout;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxBackgroundProvider$wallpaperColorsListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ LetterboxBackgroundProvider this$0;

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
        LetterboxBackgroundProvider letterboxBackgroundProvider = this.this$0;
        Executor executor = letterboxBackgroundProvider.backgroundExecutor;
        LetterboxBackgroundProvider$fetchBackgroundColorInfo$1 letterboxBackgroundProvider$fetchBackgroundColorInfo$1 = new LetterboxBackgroundProvider$fetchBackgroundColorInfo$1();
        letterboxBackgroundProvider$fetchBackgroundColorInfo$1.this$0 = letterboxBackgroundProvider;
        VarHandle.storeStoreFence();
        executor.execute(letterboxBackgroundProvider$fetchBackgroundColorInfo$1);
    }
}
