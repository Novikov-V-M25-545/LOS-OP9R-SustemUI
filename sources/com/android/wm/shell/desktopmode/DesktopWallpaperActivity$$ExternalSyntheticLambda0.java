package com.android.wm.shell.desktopmode;

import android.content.ComponentName;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopWallpaperActivity$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DesktopWallpaperActivity f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopWallpaperActivity desktopWallpaperActivity = this.f$0;
        ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
        desktopWallpaperActivity.moveTaskToBack(true);
        return Unit.INSTANCE;
    }
}
