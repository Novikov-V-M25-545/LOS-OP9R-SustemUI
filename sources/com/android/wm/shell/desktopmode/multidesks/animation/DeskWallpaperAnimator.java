package com.android.wm.shell.desktopmode.multidesks.animation;

import android.animation.ValueAnimator;
import android.app.WallpaperManager;
import android.os.IBinder;
import android.util.Slog;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeskWallpaperAnimator {
    public final Animation animation;
    public final WallpaperManager wallpaperManager;
    public final IBinder windowToken;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Animation {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class JumpCutAnimation extends Animation {
            public int numberOfDesks;
            public int toDeskIndex;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SlideAnimation extends Animation {
            public int fromDeskIndex;
            public int numberOfDesks;
            public int toDeskIndex;
        }
    }

    public DeskWallpaperAnimator(WallpaperManager wallpaperManager, IBinder iBinder, Animation animation) {
        this.wallpaperManager = wallpaperManager;
        this.windowToken = iBinder;
        this.animation = animation;
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DeskWallpaperAnimator", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void setWallpaperOffset(float f, float f2) {
        this.wallpaperManager.setWallpaperOffsetSteps(f, 1.0f);
        try {
            this.wallpaperManager.setWallpaperOffsets(this.windowToken, f2, 0.5f);
        } catch (IllegalArgumentException e) {
            Slog.e("DeskWallpaperAnimator", "Error updating wallpaper offset", e);
        }
    }

    public final void start() {
        Animation animation = this.animation;
        if (animation instanceof Animation.JumpCutAnimation) {
            Animation.JumpCutAnimation jumpCutAnimation = (Animation.JumpCutAnimation) animation;
            float f = 1.0f / (jumpCutAnimation.numberOfDesks - 1);
            float f2 = jumpCutAnimation.toDeskIndex * f;
            if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
                logD("startAnimation: offsetStep=%d finalOffset=%d", Float.valueOf(f), Float.valueOf(f2));
            }
            setWallpaperOffset(f, f2);
            return;
        }
        if (!(animation instanceof Animation.SlideAnimation)) {
            throw new NoWhenBranchMatchedException();
        }
        Animation.SlideAnimation slideAnimation = (Animation.SlideAnimation) animation;
        float f3 = 1.0f / (slideAnimation.numberOfDesks - 1);
        float f4 = slideAnimation.fromDeskIndex * f3;
        float f5 = slideAnimation.toDeskIndex * f3;
        if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
            logD("startAnimation: offsetStep=%d initialOffset=%d finalOffset=%d", Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5));
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f4, f5).setDuration(DeskSwitchAnimationUtils.WALLPAPER_TRANSLATION_DURATION);
        duration.getClass();
        DeskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1 deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1 = new DeskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1();
        deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1.this$0 = this;
        deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1.$finalOffset$inlined = f5;
        deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1.$offsetStep$inlined = f3;
        deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1.$initialOffset$inlined = f4;
        deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1.$offsetStep$inlined$1 = f3;
        VarHandle.storeStoreFence();
        duration.addListener(deskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1);
        DeskWallpaperAnimator$startAnimation$1$3 deskWallpaperAnimator$startAnimation$1$3 = new DeskWallpaperAnimator$startAnimation$1$3();
        deskWallpaperAnimator$startAnimation$1$3.this$0 = this;
        deskWallpaperAnimator$startAnimation$1$3.$offsetStep = f3;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(deskWallpaperAnimator$startAnimation$1$3);
        duration.start();
    }
}
