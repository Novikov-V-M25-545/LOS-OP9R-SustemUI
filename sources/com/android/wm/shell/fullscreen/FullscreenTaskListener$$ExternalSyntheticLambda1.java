package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.util.SparseArray;
import android.window.WindowContainerToken;
import androidx.core.util.SparseArrayKt$keyIterator$1;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FullscreenTaskListener$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ FullscreenTaskListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object next;
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        switch (i) {
            case 0:
                ((WindowDecorViewModel) obj).onTaskVanished(runningTaskInfo);
                break;
            default:
                DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider = (DesktopWallpaperActivityTokenProvider) obj;
                ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                if (DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo)) {
                    WindowContainerToken token = runningTaskInfo.getToken();
                    SparseArray sparseArray = desktopWallpaperActivityTokenProvider.wallpaperActivityTokenByDisplayId;
                    SparseArrayKt$keyIterator$1 sparseArrayKt$keyIterator$1 = new SparseArrayKt$keyIterator$1();
                    sparseArrayKt$keyIterator$1.$this_keyIterator = sparseArray;
                    VarHandle.storeStoreFence();
                    Iterator it = SequencesKt.asSequence(sparseArrayKt$keyIterator$1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(desktopWallpaperActivityTokenProvider.wallpaperActivityTokenByDisplayId.get(((Number) next).intValue()), token)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    Integer num = (Integer) next;
                    if (num != null) {
                        DesktopWallpaperActivityTokenProvider.logV("Remove desktop wallpaper activity token for display %s", num);
                        desktopWallpaperActivityTokenProvider.wallpaperActivityTokenByDisplayId.delete(num.intValue());
                    }
                }
                break;
        }
    }
}
