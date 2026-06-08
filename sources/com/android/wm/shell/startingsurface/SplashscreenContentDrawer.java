package com.android.wm.shell.startingsurface;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.Slog;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.R;
import com.android.internal.graphics.palette.Palette;
import com.android.internal.graphics.palette.Quantizer;
import com.android.internal.graphics.palette.VariationalKMeansQuantizer;
import com.android.internal.policy.PhoneWindow;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.ContrastColorUtil;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.SplashscreenIconDrawableFactory$AnimatableIconAnimateListener;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.UnaryOperator;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplashscreenContentDrawer {
    public int mBrandingImageHeight;
    public int mBrandingImageWidth;
    public boolean mCanUseAppIconForSplashScreen;
    ColorCache mColorCache;
    public Context mContext;
    public int mDefaultIconSize;
    public float mEnlargeForegroundIconThreshold;
    public int mForceInvertState;
    public SplashscreenContentDrawer$$ExternalSyntheticLambda0 mForceInvertStateChangeListener;
    public HighResIconProvider mHighResIconProvider;
    public int mIconSize;
    public int mLastPackageContextConfigHash;
    public int mMainWindowShiftLength;
    public float mNoBackgroundScale;
    public Handler mSplashscreenWorkerHandler;
    public SplashScreenWindowAttrs mTmpAttrs;
    public TransactionPool mTransactionPool;
    public UiModeManager mUiModeManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class ColorCache extends BroadcastReceiver {
        public ArrayMap mColorMap;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Cache {
            public final int mHash;
            public int mReuseCount;

            public Cache(int i) {
                this.mHash = i;
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Colors {
            public final WindowColor[] mWindowColors = new WindowColor[2];
            public final IconColor[] mIconColors = new IconColor[2];
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class IconColor extends Cache {
            public int mBgColor;
            public int mFgColor;
            public float mFgNonTranslucentRatio;
            public boolean mIsBgComplex;
            public boolean mIsBgGrayscale;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class WindowColor extends Cache {
            public int mBgColor;
        }

        public static Cache getCache(Cache[] cacheArr, int i, int[] iArr) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < 2; i3++) {
                Cache cache = cacheArr[i3];
                if (cache == null) {
                    iArr[0] = i3;
                    i2 = -1;
                } else {
                    if (cache.mHash == i) {
                        cache.mReuseCount++;
                        return cache;
                    }
                    int i4 = cache.mReuseCount;
                    if (i4 < i2) {
                        iArr[0] = i3;
                        i2 = i4;
                    }
                }
            }
            return null;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Uri data = intent.getData();
            if (data != null) {
                this.mColorMap.remove(data.getEncodedSchemeSpecificPart());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HighResIconProvider {
        public boolean mLoadInDetail;
        public Context mSharedContext;
        public IconProvider mSharedIconProvider;
        public Context mStandaloneContext;
        public IconProvider mStandaloneIconProvider;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplashScreenWindowAttrs {
        public int mWindowBgResId = 0;
        public int mWindowBgColor = 0;
        public Drawable mSplashScreenIcon = null;
        public Drawable mBrandingImage = null;
        public int mIconBgColor = 0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplashViewBuilder {
        public final ActivityInfo mActivityInfo;
        public boolean mAllowHandleSolidColor;
        public final Context mContext;
        public Drawable[] mFinalIconDrawables;
        public int mFinalIconSize;
        public Drawable mOverlayDrawable;
        public int mSuggestType;
        public int mThemeColor;
        public SplashscreenWindowCreator$$ExternalSyntheticLambda4 mUiThreadInitTask;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ShapeIconFactory extends BaseIconFactory {
        }

        public SplashViewBuilder(Context context, ActivityInfo activityInfo) {
            this.mFinalIconSize = SplashscreenContentDrawer.this.mIconSize;
            this.mContext = context;
            this.mActivityInfo = activityInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:47:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01c8  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01e7  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x022d  */
        /* JADX WARN: Type inference failed for: r20v0, types: [com.android.wm.shell.startingsurface.SplashscreenContentDrawer$SplashViewBuilder] */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.window.SplashScreenView build() {
            /*
                Method dump skipped, instruction units count: 680
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.SplashscreenContentDrawer.SplashViewBuilder.build():android.window.SplashScreenView");
        }

        public final void createIconDrawable(Drawable drawable, boolean z, boolean z2) {
            Drawable splashscreenIconDrawableFactory$ImmobileIconDrawable;
            SplashscreenContentDrawer splashscreenContentDrawer = SplashscreenContentDrawer.this;
            if (z) {
                this.mFinalIconDrawables = new Drawable[]{new SplashscreenIconDrawableFactory$ImmobileIconDrawable(drawable, splashscreenContentDrawer.mDefaultIconSize, this.mFinalIconSize, z2, splashscreenContentDrawer.mSplashscreenWorkerHandler)};
                return;
            }
            int i = splashscreenContentDrawer.mTmpAttrs.mIconBgColor;
            int i2 = this.mThemeColor;
            int i3 = splashscreenContentDrawer.mDefaultIconSize;
            int i4 = this.mFinalIconSize;
            Handler handler = splashscreenContentDrawer.mSplashscreenWorkerHandler;
            boolean z3 = (i == 0 || i == i2) ? false : true;
            if (drawable instanceof Animatable) {
                SplashscreenIconDrawableFactory$AnimatableIconAnimateListener splashscreenIconDrawableFactory$AnimatableIconAnimateListener = new SplashscreenIconDrawableFactory$AnimatableIconAnimateListener(drawable);
                SplashscreenIconDrawableFactory$AnimatableIconAnimateListener.AnonymousClass1 anonymousClass1 = new SplashscreenIconDrawableFactory$AnimatableIconAnimateListener.AnonymousClass1();
                anonymousClass1.this$0 = splashscreenIconDrawableFactory$AnimatableIconAnimateListener;
                VarHandle.storeStoreFence();
                splashscreenIconDrawableFactory$AnimatableIconAnimateListener.mForegroundDrawable.setCallback(anonymousClass1);
                splashscreenIconDrawableFactory$AnimatableIconAnimateListener.mAnimatableIcon = (Animatable) splashscreenIconDrawableFactory$AnimatableIconAnimateListener.mForegroundDrawable;
                VarHandle.storeStoreFence();
                splashscreenIconDrawableFactory$ImmobileIconDrawable = splashscreenIconDrawableFactory$AnimatableIconAnimateListener;
            } else if (drawable instanceof AdaptiveIconDrawable) {
                z3 = false;
                splashscreenIconDrawableFactory$ImmobileIconDrawable = new SplashscreenIconDrawableFactory$ImmobileIconDrawable(drawable, i3, i4, z2, handler);
            } else {
                splashscreenIconDrawableFactory$ImmobileIconDrawable = new SplashscreenIconDrawableFactory$ImmobileIconDrawable(new SplashscreenIconDrawableFactory$AdaptiveForegroundDrawable(drawable), i3, i4, z2, handler);
            }
            this.mFinalIconDrawables = new Drawable[]{splashscreenIconDrawableFactory$ImmobileIconDrawable, z3 ? new SplashscreenIconDrawableFactory$MaskBackgroundDrawable(i) : null};
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smisRgbSimilarInHsv, reason: not valid java name */
    public static boolean m2644$$Nest$smisRgbSimilarInHsv(int i, int i2) {
        boolean z;
        boolean z2;
        if (i != i2) {
            float fLuminance = Color.luminance(i);
            float fLuminance2 = Color.luminance(i2);
            float f = fLuminance > fLuminance2 ? (fLuminance + 0.05f) / (fLuminance2 + 0.05f) : (fLuminance2 + 0.05f) / (fLuminance + 0.05f);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -985106566387254744L, 32, String.valueOf(Integer.toHexString(i)), String.valueOf(Integer.toHexString(i2)), Double.valueOf(f));
            }
            if (f >= 2.0f) {
                float[] fArr = new float[3];
                float[] fArr2 = new float[3];
                Color.colorToHSV(i, fArr);
                Color.colorToHSV(i2, fArr2);
                int iAbs = ((((int) Math.abs(fArr[0] - fArr2[0])) + 180) % 360) - 180;
                double dPow = Math.pow(iAbs / 180.0f, 2.0d);
                double dPow2 = Math.pow(fArr[1] - fArr2[1], 2.0d);
                double dPow3 = Math.pow(fArr[2] - fArr2[2], 2.0d);
                double dSqrt = Math.sqrt(((dPow + dPow2) + dPow3) / 3.0d);
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    z = true;
                    z2 = false;
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 449850539114510075L, 2796201, Long.valueOf(iAbs), Double.valueOf(fArr[0]), Double.valueOf(fArr2[0]), Double.valueOf(fArr[1]), Double.valueOf(fArr2[1]), Double.valueOf(fArr[2]), Double.valueOf(fArr2[2]), Double.valueOf(dPow), Double.valueOf(dPow2), Double.valueOf(dPow3), Double.valueOf(dSqrt));
                } else {
                    z = true;
                    z2 = false;
                }
                return dSqrt < 0.1d ? z : z2;
            }
        }
        return true;
    }

    public static Context createContext(Context context, StartingWindowInfo startingWindowInfo, int i, int i2, DisplayManager displayManager) {
        String str;
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        if (activityInfo != null && (str = activityInfo.packageName) != null) {
            int i3 = runningTaskInfo.displayId;
            int i4 = runningTaskInfo.taskId;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -3363243702063253373L, 80, str, String.valueOf(Integer.toHexString(i)), Long.valueOf(i4), Long.valueOf(i2));
            }
            Display display = displayManager.getDisplay(i3);
            if (display != null) {
                if (i3 != 0) {
                    context = context.createDisplayContext(display);
                }
                if (context != null) {
                    if (i != context.getThemeResId()) {
                        try {
                            context = context.createPackageContextAsUser(activityInfo.packageName, 4, UserHandle.of(runningTaskInfo.userId));
                            context.setTheme(i);
                        } catch (PackageManager.NameNotFoundException e) {
                            Slog.w("ShellStartingWindow", "Failed creating package context with package name " + activityInfo.packageName + " for user " + runningTaskInfo.userId, e);
                            return null;
                        }
                    }
                    Configuration configuration = runningTaskInfo.getConfiguration();
                    if ((configuration.uiMode & 48) == (context.getResources().getConfiguration().uiMode & 48)) {
                        return context;
                    }
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 6600937306632370785L, 0, String.valueOf(configuration));
                    }
                    Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
                    contextCreateConfigurationContext.setTheme(i);
                    return contextCreateConfigurationContext;
                }
            }
        }
        return null;
    }

    public static WindowManager.LayoutParams createLayoutParameters(Context context, StartingWindowInfo startingWindowInfo, int i, CharSequence charSequence, int i2, IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(3);
        layoutParams.setFitInsetsSides(0);
        layoutParams.setFitInsetsTypes(0);
        layoutParams.format = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.styleable.Window);
        int i3 = typedArrayObtainStyledAttributes.getBoolean(14, false) ? android.R.bool.config_cecRoutingControl_userConfigurable : android.R.attr.transcriptMode;
        if (i != 4 || typedArrayObtainStyledAttributes.getBoolean(33, false)) {
            i3 |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        boolean zIsEdgeToEdgeEnforced = PhoneWindow.isEdgeToEdgeEnforced(activityInfo.applicationInfo, false, typedArrayObtainStyledAttributes);
        if (zIsEdgeToEdgeEnforced) {
            layoutParams.privateFlags |= LineageHardwareManager.FEATURE_TOUCH_HOVERING;
        }
        layoutParams.layoutInDisplayCutoutMode = typedArrayObtainStyledAttributes.getInt(50, zIsEdgeToEdgeEnforced ? 3 : layoutParams.layoutInDisplayCutoutMode);
        layoutParams.windowAnimations = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (runningTaskInfo.displayId == 0 && startingWindowInfo.isKeyguardOccluded) {
            i3 |= LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        layoutParams.flags = 131096 | i3;
        layoutParams.token = iBinder;
        layoutParams.packageName = activityInfo.packageName;
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("Splash Screen " + ((Object) charSequence));
        return layoutParams;
    }

    public static long getShowingDuration(long j, long j2) {
        return (j > j2 && j2 < 500) ? (j > 500 || j2 < 400) ? 400L : 500L : j2;
    }

    public static int getSystemBGColor() {
        Application applicationCurrentApplication = ActivityThread.currentApplication();
        if (applicationCurrentApplication != null) {
            return applicationCurrentApplication.getResources().getColor(com.android.wm.shell.R.color.splash_window_background_default);
        }
        Slog.e("ShellStartingWindow", "System context does not exist!");
        return DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
    }

    public static void getWindowAttrs(Context context, SplashScreenWindowAttrs splashScreenWindowAttrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.styleable.Window);
        splashScreenWindowAttrs.mWindowBgResId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda1 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(0);
        splashscreenContentDrawer$$ExternalSyntheticLambda1.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mWindowBgColor = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda1, 0)).intValue();
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda12 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(1);
        splashscreenContentDrawer$$ExternalSyntheticLambda12.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mSplashScreenIcon = (Drawable) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda12, null);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda13 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(2);
        splashscreenContentDrawer$$ExternalSyntheticLambda13.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mBrandingImage = (Drawable) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda13, null);
        SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda14 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(3);
        splashscreenContentDrawer$$ExternalSyntheticLambda14.f$0 = typedArrayObtainStyledAttributes;
        VarHandle.storeStoreFence();
        splashScreenWindowAttrs.mIconBgColor = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda14, 0)).intValue();
        typedArrayObtainStyledAttributes.recycle();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -2397845537672908446L, 12, String.valueOf(Integer.toHexString(splashScreenWindowAttrs.mWindowBgColor)), Boolean.valueOf(splashScreenWindowAttrs.mSplashScreenIcon != null));
        }
    }

    public static Object safeReturnAttrDefault(UnaryOperator unaryOperator, Object obj) {
        try {
            return unaryOperator.apply(obj);
        } catch (RuntimeException e) {
            Slog.w("ShellStartingWindow", "Get attribute fail, return default: " + e.getMessage());
            return obj;
        }
    }

    public final void applyExitAnimation(SplashScreenView splashScreenView, SurfaceControl surfaceControl, Rect rect, Runnable runnable, long j, float f) {
        SplashscreenContentDrawer$$ExternalSyntheticLambda5 splashscreenContentDrawer$$ExternalSyntheticLambda5 = new SplashscreenContentDrawer$$ExternalSyntheticLambda5();
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$0 = this;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$1 = splashScreenView;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$2 = surfaceControl;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$3 = rect;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$4 = runnable;
        splashscreenContentDrawer$$ExternalSyntheticLambda5.f$5 = f;
        VarHandle.storeStoreFence();
        if (splashScreenView.getIconView() == null) {
            splashscreenContentDrawer$$ExternalSyntheticLambda5.run();
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        long showingDuration = getShowingDuration(splashScreenView.getIconAnimationDuration() != null ? splashScreenView.getIconAnimationDuration().toMillis() : 0L, jUptimeMillis) - jUptimeMillis;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -5778344489450129331L, 0, String.valueOf(showingDuration));
        }
        if (showingDuration > 0) {
            splashScreenView.postDelayed(splashscreenContentDrawer$$ExternalSyntheticLambda5, showingDuration);
        } else {
            splashscreenContentDrawer$$ExternalSyntheticLambda5.run();
        }
    }

    public final int estimateWindowBGColor(Drawable drawable) {
        int dominantColor;
        DrawableColorTester.ColorTester colorTester = (DrawableColorTester.ColorTester) new DrawableColorTester(2, drawable).mColorChecker;
        if (colorTester.passFilterRatio() < 0.5f) {
            Slog.w("ShellStartingWindow", "Window background is translucent, fill background with black color");
            dominantColor = getSystemBGColor();
        } else {
            dominantColor = colorTester.getDominantColor();
        }
        UiModeManager uiModeManager = this.mUiModeManager;
        return (uiModeManager == null || uiModeManager.getForceInvertState() != 1 || ContrastColorUtil.isColorDarkLab(dominantColor)) ? dominantColor : ContrastColorUtil.invertColorLightness(dominantColor);
    }

    public final int getBGColorFromCache(ActivityInfo activityInfo, IntSupplier intSupplier) {
        ColorCache.WindowColor windowColor;
        ColorCache colorCache = this.mColorCache;
        String str = activityInfo.packageName;
        int i = this.mLastPackageContextConfigHash;
        SplashScreenWindowAttrs splashScreenWindowAttrs = this.mTmpAttrs;
        int i2 = splashScreenWindowAttrs.mWindowBgColor;
        int i3 = splashScreenWindowAttrs.mWindowBgResId;
        int i4 = this.mForceInvertState;
        ColorCache.Colors colors = (ColorCache.Colors) colorCache.mColorMap.get(str);
        int i5 = (((((i * 31) + i2) * 31) + i3) * 31) + i4;
        int[] iArr = {0};
        if (colors != null) {
            windowColor = (ColorCache.WindowColor) ColorCache.getCache(colors.mWindowColors, i5, iArr);
            if (windowColor == null) {
            }
            return windowColor.mBgColor;
        }
        colors = new ColorCache.Colors();
        colorCache.mColorMap.put(str, colors);
        int asInt = intSupplier.getAsInt();
        windowColor = new ColorCache.WindowColor(i5);
        windowColor.mBgColor = asInt;
        VarHandle.storeStoreFence();
        colors.mWindowColors[iArr[0]] = windowColor;
        return windowColor.mBgColor;
    }

    public final SplashScreenView makeSplashScreenContentView(Context context, StartingWindowInfo startingWindowInfo, int i, SplashscreenWindowCreator$$ExternalSyntheticLambda4 splashscreenWindowCreator$$ExternalSyntheticLambda4) {
        int bGColorFromCache;
        updateDensity();
        SplashScreenWindowAttrs splashScreenWindowAttrs = this.mTmpAttrs;
        getWindowAttrs(context, splashScreenWindowAttrs);
        this.mLastPackageContextConfigHash = context.getResources().getConfiguration().hashCode();
        if (i == 1 && !this.mCanUseAppIconForSplashScreen && splashScreenWindowAttrs.mSplashScreenIcon == null && (startingWindowInfo.startingWindowTypeParameter & 512) == 0) {
            i = 3;
        }
        Drawable drawable = null;
        if (i == 4) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.styleable.Window);
            SplashscreenContentDrawer$$ExternalSyntheticLambda1 splashscreenContentDrawer$$ExternalSyntheticLambda1 = new SplashscreenContentDrawer$$ExternalSyntheticLambda1(4);
            splashscreenContentDrawer$$ExternalSyntheticLambda1.f$0 = typedArrayObtainStyledAttributes;
            VarHandle.storeStoreFence();
            int iIntValue = ((Integer) safeReturnAttrDefault(splashscreenContentDrawer$$ExternalSyntheticLambda1, 0)).intValue();
            typedArrayObtainStyledAttributes.recycle();
            if (iIntValue != 0) {
                drawable = context.getDrawable(iIntValue);
            } else {
                int i2 = splashScreenWindowAttrs.mWindowBgResId;
                if (i2 != 0) {
                    drawable = context.getDrawable(i2);
                }
            }
        }
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = startingWindowInfo.taskInfo.topActivityInfo;
        }
        if (drawable != null) {
            SplashscreenContentDrawer$$ExternalSyntheticLambda7 splashscreenContentDrawer$$ExternalSyntheticLambda7 = new SplashscreenContentDrawer$$ExternalSyntheticLambda7(0);
            splashscreenContentDrawer$$ExternalSyntheticLambda7.f$0 = this;
            splashscreenContentDrawer$$ExternalSyntheticLambda7.f$1 = drawable;
            VarHandle.storeStoreFence();
            bGColorFromCache = getBGColorFromCache(activityInfo, splashscreenContentDrawer$$ExternalSyntheticLambda7);
        } else {
            SplashscreenContentDrawer$$ExternalSyntheticLambda7 splashscreenContentDrawer$$ExternalSyntheticLambda72 = new SplashscreenContentDrawer$$ExternalSyntheticLambda7(1);
            splashscreenContentDrawer$$ExternalSyntheticLambda72.f$0 = this;
            splashscreenContentDrawer$$ExternalSyntheticLambda72.f$1 = context;
            VarHandle.storeStoreFence();
            bGColorFromCache = getBGColorFromCache(activityInfo, splashscreenContentDrawer$$ExternalSyntheticLambda72);
        }
        SplashViewBuilder splashViewBuilder = new SplashViewBuilder(context, activityInfo);
        splashViewBuilder.mThemeColor = bGColorFromCache;
        splashViewBuilder.mOverlayDrawable = drawable;
        splashViewBuilder.mSuggestType = i;
        splashViewBuilder.mUiThreadInitTask = splashscreenWindowCreator$$ExternalSyntheticLambda4;
        splashViewBuilder.mAllowHandleSolidColor = startingWindowInfo.allowHandleSolidColorSplashScreen();
        return splashViewBuilder.build();
    }

    public final int peekWindowBGColor(Context context, SplashScreenWindowAttrs splashScreenWindowAttrs) {
        Drawable drawable;
        Trace.traceBegin(32L, "peekWindowBGColor");
        if (splashScreenWindowAttrs.mWindowBgColor != 0) {
            drawable = new ColorDrawable(splashScreenWindowAttrs.mWindowBgColor);
        } else {
            int i = splashScreenWindowAttrs.mWindowBgResId;
            if (i != 0) {
                try {
                    drawable = context.getDrawable(i);
                } catch (Resources.NotFoundException e) {
                    Slog.w("ShellStartingWindow", "Unable get drawable from resource", e);
                    drawable = null;
                }
            } else {
                drawable = null;
            }
        }
        if (drawable == null) {
            drawable = new ColorDrawable(getSystemBGColor());
            Slog.w("ShellStartingWindow", "Window background does not exist, using " + drawable);
        }
        int iEstimateWindowBGColor = estimateWindowBGColor(drawable);
        Trace.traceEnd(32L);
        return iEstimateWindowBGColor;
    }

    public final void updateDensity() {
        this.mIconSize = this.mContext.getResources().getDimensionPixelSize(android.R.dimen.text_size_display_2_material);
        this.mDefaultIconSize = this.mContext.getResources().getDimensionPixelSize(android.R.dimen.text_size_display_1_material);
        this.mBrandingImageWidth = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.starting_surface_brand_image_width);
        this.mBrandingImageHeight = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.starting_surface_brand_image_height);
        this.mMainWindowShiftLength = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.starting_surface_exit_animation_window_shift_length);
        this.mEnlargeForegroundIconThreshold = this.mContext.getResources().getFloat(com.android.wm.shell.R.dimen.splash_icon_enlarge_foreground_threshold);
        this.mNoBackgroundScale = this.mContext.getResources().getFloat(com.android.wm.shell.R.dimen.splash_icon_no_background_scale_factor);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DrawableColorTester implements ColorTester {
        public final Object mColorChecker;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public interface ColorTester {
            int getDominantColor();

            boolean isComplexColor();

            boolean isGrayscale();

            float passFilterRatio();
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ComplexDrawableTester implements ColorTester {
            public static final AlphaFilterQuantizer ALPHA_FILTER_QUANTIZER;
            public boolean mFilterTransparent;
            public Palette mPalette;

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AlphaFilterQuantizer implements Quantizer {
                public IntPredicate mFilter;
                public Quantizer mInnerQuantizer;
                public float mPassFilterRatio;
                public SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0 mTranslucentFilter;
                public SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0 mTransparentFilter;

                public final List getQuantizedColors() {
                    return this.mInnerQuantizer.getQuantizedColors();
                }

                public final void quantize(int[] iArr, int i) {
                    this.mPassFilterRatio = 0.0f;
                    int i2 = 0;
                    int i3 = 0;
                    for (int length = iArr.length - 1; length > 0; length--) {
                        if (this.mFilter.test(iArr[length])) {
                            i3++;
                        }
                    }
                    if (i3 == 0) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 2086008807179892616L, 0, null);
                        }
                        this.mInnerQuantizer.quantize(iArr, i);
                        return;
                    }
                    this.mPassFilterRatio = i3 / iArr.length;
                    int[] iArr2 = new int[i3];
                    for (int length2 = iArr.length - 1; length2 > 0; length2--) {
                        if (this.mFilter.test(iArr[length2])) {
                            iArr2[i2] = iArr[length2];
                            i2++;
                        }
                    }
                    this.mInnerQuantizer.quantize(iArr2, i);
                }
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0, java.util.function.IntPredicate] */
            /* JADX WARN: Type inference failed for: r2v1, types: [com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0] */
            static {
                AlphaFilterQuantizer alphaFilterQuantizer = new AlphaFilterQuantizer();
                alphaFilterQuantizer.mInnerQuantizer = new VariationalKMeansQuantizer();
                final int i = 0;
                ?? r1 = new IntPredicate() { // from class: com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0
                    @Override // java.util.function.IntPredicate
                    public final boolean test(int i2) {
                        switch (i) {
                            case 0:
                                if (((-16777216) & i2) != 0) {
                                }
                                break;
                            default:
                                if ((i2 & DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) == -16777216) {
                                }
                                break;
                        }
                        return false;
                    }
                };
                alphaFilterQuantizer.mTransparentFilter = r1;
                final int i2 = 1;
                alphaFilterQuantizer.mTranslucentFilter = new IntPredicate() { // from class: com.android.wm.shell.startingsurface.SplashscreenContentDrawer$DrawableColorTester$ComplexDrawableTester$AlphaFilterQuantizer$$ExternalSyntheticLambda0
                    @Override // java.util.function.IntPredicate
                    public final boolean test(int i22) {
                        switch (i2) {
                            case 0:
                                if (((-16777216) & i22) != 0) {
                                }
                                break;
                            default:
                                if ((i22 & DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) == -16777216) {
                                }
                                break;
                        }
                        return false;
                    }
                };
                alphaFilterQuantizer.mFilter = r1;
                VarHandle.storeStoreFence();
                ALPHA_FILTER_QUANTIZER = alphaFilterQuantizer;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public final int getDominantColor() {
                Palette.Swatch dominantSwatch = this.mPalette.getDominantSwatch();
                return dominantSwatch != null ? dominantSwatch.getInt() : DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public final boolean isComplexColor() {
                return this.mPalette.getSwatches().size() > 1;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public final boolean isGrayscale() {
                List swatches = this.mPalette.getSwatches();
                if (swatches != null) {
                    for (int size = swatches.size() - 1; size >= 0; size--) {
                        int i = ((Palette.Swatch) swatches.get(size)).getInt();
                        int iRed = Color.red(i);
                        int iGreen = Color.green(i);
                        int iBlue = Color.blue(i);
                        if (iRed != iGreen || iGreen != iBlue) {
                            return false;
                        }
                    }
                }
                return true;
            }

            @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
            public final float passFilterRatio() {
                if (this.mFilterTransparent) {
                    return ALPHA_FILTER_QUANTIZER.mPassFilterRatio;
                }
                return 1.0f;
            }
        }

        public DrawableColorTester(int i, Drawable drawable) {
            int iMin;
            Palette.Builder builderMaximumColorCount;
            Object drawableColorTester;
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                if (layerDrawable.getNumberOfLayers() > 0) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -2298264882754273930L, 0, null);
                    }
                    drawable = layerDrawable.getDrawable(0);
                }
            }
            if (drawable == null) {
                this.mColorChecker = new DrawableColorTester(new ColorDrawable(SplashscreenContentDrawer.getSystemBGColor()));
                return;
            }
            if (drawable instanceof ColorDrawable) {
                drawableColorTester = new DrawableColorTester((ColorDrawable) drawable);
            } else {
                ComplexDrawableTester complexDrawableTester = new ComplexDrawableTester();
                Trace.traceBegin(32L, "ComplexDrawableTester");
                Rect rectCopyBounds = drawable.copyBounds();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int iMin2 = 40;
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    iMin = 40;
                } else {
                    iMin2 = Math.min(intrinsicWidth, 40);
                    iMin = Math.min(intrinsicHeight, 40);
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin2, iMin, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                drawable.draw(canvas);
                drawable.setBounds(rectCopyBounds);
                boolean z = i != 0;
                complexDrawableTester.mFilterTransparent = z;
                if (z) {
                    ComplexDrawableTester.AlphaFilterQuantizer alphaFilterQuantizer = ComplexDrawableTester.ALPHA_FILTER_QUANTIZER;
                    if (i != 2) {
                        alphaFilterQuantizer.mFilter = alphaFilterQuantizer.mTransparentFilter;
                    } else {
                        alphaFilterQuantizer.mFilter = alphaFilterQuantizer.mTranslucentFilter;
                    }
                    builderMaximumColorCount = new Palette.Builder(bitmapCreateBitmap, alphaFilterQuantizer).maximumColorCount(5);
                } else {
                    builderMaximumColorCount = new Palette.Builder(bitmapCreateBitmap, (Quantizer) null).maximumColorCount(5);
                }
                complexDrawableTester.mPalette = builderMaximumColorCount.generate();
                bitmapCreateBitmap.recycle();
                Trace.traceEnd(32L);
                VarHandle.storeStoreFence();
                drawableColorTester = complexDrawableTester;
            }
            this.mColorChecker = drawableColorTester;
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
        public int getDominantColor() {
            return ((ColorDrawable) this.mColorChecker).getColor();
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
        public boolean isComplexColor() {
            return false;
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
        public boolean isGrayscale() {
            int color = ((ColorDrawable) this.mColorChecker).getColor();
            int iRed = Color.red(color);
            int iGreen = Color.green(color);
            return iRed == iGreen && iGreen == Color.blue(color);
        }

        @Override // com.android.wm.shell.startingsurface.SplashscreenContentDrawer.DrawableColorTester.ColorTester
        public float passFilterRatio() {
            return ((ColorDrawable) this.mColorChecker).getAlpha() / 255.0f;
        }

        public DrawableColorTester(ColorDrawable colorDrawable) {
            this.mColorChecker = colorDrawable;
        }
    }
}
