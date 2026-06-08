package com.android.systemui.statusbar.layout;

import android.app.WallpaperManager;
import android.graphics.Color;
import android.os.Handler;
import android.view.IWindowManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxBackgroundProvider implements CoreStartable {
    public final Executor backgroundExecutor;
    public boolean isLetterboxBackgroundMultiColored;
    public int letterboxBackgroundColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
    public final Handler mainHandler;
    public final LetterboxBackgroundProvider$wallpaperColorsListener$1 wallpaperColorsListener;
    public final WallpaperManager wallpaperManager;
    public final IWindowManager windowManager;

    public LetterboxBackgroundProvider(IWindowManager iWindowManager, Executor executor, WallpaperManager wallpaperManager, Handler handler) {
        this.windowManager = iWindowManager;
        this.backgroundExecutor = executor;
        this.wallpaperManager = wallpaperManager;
        this.mainHandler = handler;
        LetterboxBackgroundProvider$wallpaperColorsListener$1 letterboxBackgroundProvider$wallpaperColorsListener$1 = new LetterboxBackgroundProvider$wallpaperColorsListener$1();
        letterboxBackgroundProvider$wallpaperColorsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperColorsListener = letterboxBackgroundProvider$wallpaperColorsListener$1;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(StringsKt__IndentKt.trimIndent("\n           letterboxBackgroundColor: " + Color.valueOf(this.letterboxBackgroundColor) + "\n           isLetterboxBackgroundMultiColored: " + this.isLetterboxBackgroundMultiColored + "\n       "));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Executor executor = this.backgroundExecutor;
        LetterboxBackgroundProvider$fetchBackgroundColorInfo$1 letterboxBackgroundProvider$fetchBackgroundColorInfo$1 = new LetterboxBackgroundProvider$fetchBackgroundColorInfo$1();
        letterboxBackgroundProvider$fetchBackgroundColorInfo$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(letterboxBackgroundProvider$fetchBackgroundColorInfo$1);
        this.wallpaperManager.addOnColorsChangedListener(this.wallpaperColorsListener, this.mainHandler);
    }
}
