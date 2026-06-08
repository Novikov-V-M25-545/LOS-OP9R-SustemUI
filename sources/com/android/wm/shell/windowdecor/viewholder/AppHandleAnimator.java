package com.android.wm.shell.windowdecor.viewholder;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.SystemProperties;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleAnimator {
    public ObjectAnimator animator;
    public ImageButton captionHandle;
    public ColorAnimator colorAnimator;
    public VisibilityAnimator visibilityAnimator;
    public static final boolean DEBUG_ANIMATOR_STEPS = SystemProperties.getBoolean("persist.wm.debug.window_decoration_app_handle_visibility_anim_debug_steps", false);
    public static final long APP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_fade_in_duration_ms", 275);
    public static final long APP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_fade_out_duration_ms", 340);
    public static final long APP_HANDLE_COLOR_ANIMATION_DURATION_MS = SystemProperties.getLong("persist.wm.debug.window_decoration_app_handle_color_duration_ms", 275);
    public static final PathInterpolator APP_HANDLE_FADE_ANIMATION_INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
    public static final Interpolator HANDLE_ANIMATION_INTERPOLATOR = Interpolators.FAST_OUT_SLOW_IN;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ColorAnimator {
        public ValueAnimator currentAnimator;
        public Integer currentTarget;
        public ImageButton targetView;

        public static void logD(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            String strConcat = "%s: ".concat(str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "AppHandleColorAnimator", objArr);
            ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public static String toArgbString(int i) {
            return String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(Color.alpha(i)), Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i))}, 4));
        }
    }

    public final void animateCaptionHandleAlpha(float f, float f2) {
        if (DesktopExperienceFlags.ENABLE_DRAWING_APP_HANDLE.isTrue()) {
            return;
        }
        cancelCaptionHandleAlphaAnimation();
        VisibilityAnimator visibilityAnimator = this.visibilityAnimator;
        ObjectAnimator objectAnimator = visibilityAnimator.currentAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = visibilityAnimator.currentAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        visibilityAnimator.currentAnimator = null;
        visibilityAnimator.currentTarget = null;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.captionHandle, (Property<ImageButton, Float>) View.ALPHA, f, f2);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setInterpolator(HANDLE_ANIMATION_INTERPOLATOR);
        objectAnimatorOfFloat.start();
        this.animator = objectAnimatorOfFloat;
    }

    public final void cancelCaptionHandleAlphaAnimation() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.animator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.animator = null;
    }

    public final ValueAnimator getAnimator() {
        return this.visibilityAnimator.currentAnimator;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VisibilityAnimator {
        public ObjectAnimator currentAnimator;
        public Target currentTarget;
        public DoOnEnd doOnEnd;
        public View targetView;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DoOnEnd implements Function1 {
            public Target target;
            public View targetView;
            public /* synthetic */ VisibilityAnimator this$0;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                VisibilityAnimator visibilityAnimator = this.this$0;
                if (AppHandleAnimator.DEBUG_ANIMATOR_STEPS) {
                    VisibilityAnimator.logD("end: target=%s", this.target);
                }
                Target target = this.target;
                if (target != null) {
                    this.targetView.setVisibility(target.getViewVisibility());
                }
                this.target = null;
                visibilityAnimator.currentAnimator = null;
                visibilityAnimator.currentTarget = null;
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class Target {
            public static final /* synthetic */ Target[] $VALUES;
            public static final Target INVISIBLE;
            public static final Target VISIBLE;
            private final long duration;
            private final float end;
            private final float start;
            private final int viewVisibility;

            static {
                boolean z = AppHandleAnimator.DEBUG_ANIMATOR_STEPS;
                Target target = new Target("VISIBLE", 0, 0.0f, 1.0f, 0, AppHandleAnimator.APP_HANDLE_ALPHA_FADE_IN_ANIMATION_DURATION_MS);
                VISIBLE = target;
                Target target2 = new Target("INVISIBLE", 1, 1.0f, 0.0f, 8, AppHandleAnimator.APP_HANDLE_ALPHA_FADE_OUT_ANIMATION_DURATION_MS);
                INVISIBLE = target2;
                Target[] targetArr = {target, target2};
                $VALUES = targetArr;
                EnumEntriesKt.enumEntries(targetArr);
            }

            public Target(String str, int i, float f, float f2, int i2, long j) {
                this.start = f;
                this.end = f2;
                this.viewVisibility = i2;
                this.duration = j;
            }

            public static Target valueOf(String str) {
                return (Target) Enum.valueOf(Target.class, str);
            }

            public static Target[] values() {
                return (Target[]) $VALUES.clone();
            }

            public final long getDuration() {
                return this.duration;
            }

            public final float getEnd() {
                return this.end;
            }

            public final float getStart() {
                return this.start;
            }

            public final int getViewVisibility() {
                return this.viewVisibility;
            }
        }

        public static void logD(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
            String strConcat = "%s: ".concat(str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "AppHandleVisibilityAnimator", objArr);
            ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public static /* synthetic */ void getAnimator$annotations() {
        }
    }
}
