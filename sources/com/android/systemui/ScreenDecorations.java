package com.android.systemui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraManager;
import android.hardware.graphics.common.DisplayDecorationSupport;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.DisplayUtils;
import android.util.Log;
import android.util.Size;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.CameraAvailabilityListener;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.decor.CutoutDecorProviderFactory;
import com.android.systemui.decor.DebugRoundedCornerDelegate;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.DecorProviderFactory;
import com.android.systemui.decor.FaceScanningProviderFactoryImpl;
import com.android.systemui.decor.OverlayWindow;
import com.android.systemui.decor.PathDrawable;
import com.android.systemui.decor.PrivacyDotDecorProviderFactory;
import com.android.systemui.decor.RoundedCornerDecorProviderFactory;
import com.android.systemui.decor.RoundedCornerResDelegateImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.log.ScreenDecorationsLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.events.PrivacyDotCorner;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl;
import com.android.systemui.statusbar.events.ViewState;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.leak.RotationUtils;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenDecorations implements CoreStartable, ConfigurationController.ConfigurationListener {
    public CameraAvailabilityListener mCameraListener;
    public final CameraProtectionLoaderImpl mCameraProtectionLoader;
    public final AnonymousClass1 mCameraTransitionCallback;
    public AnonymousClass4 mColorInversionSetting;
    public final CommandRegistry mCommandRegistry;
    public final Context mContext;
    public CutoutDecorProviderFactory mCutoutFactory;
    public boolean mDebug = DEBUG_SCREENSHOT_ROUNDED_CORNERS;
    public int mDebugColor = -65536;
    protected DebugRoundedCornerDelegate mDebugRoundedCornerDelegate;
    public RoundedCornerDecorProviderFactory mDebugRoundedCornerFactory;
    public DisplayCutout mDisplayCutout;
    protected DisplayInfo mDisplayInfo;
    DisplayTracker.Callback mDisplayListener;
    public final Point mDisplaySize;
    public final DisplayTracker mDisplayTracker;
    String mDisplayUniqueId;
    public final PrivacyDotDecorProviderFactory mDotFactory;
    public final PrivacyDotViewController mDotViewController;
    public final DelayableExecutor mExecutor;
    public final FacePropertyRepositoryImpl mFacePropertyRepository;
    public final FaceScanningProviderFactoryImpl mFaceScanningFactory;
    public final int mFaceScanningViewId;
    public final Handler mHandler;
    protected DisplayDecorationSupport mHwcScreenDecorationSupport;
    protected boolean mIsRegistered;
    public final JavaAdapter mJavaAdapter;
    public final ScreenDecorationsLogger mLogger;
    protected OverlayWindow[] mOverlays;
    public boolean mPendingConfigChange;
    public boolean mPendingManualConfigUpdate;
    PrivacyDotViewController.ShowingListener mPrivacyDotShowingListener;
    public int mProviderRefreshToken;
    public int mRotation;
    protected DecorProviderFactory mRoundedCornerFactory;
    protected RoundedCornerResDelegateImpl mRoundedCornerResDelegate;
    public final ScreenDecorations$$ExternalSyntheticLambda4 mScreenDecorCommandCallback;
    ScreenDecorHwcLayer mScreenDecorHwcLayer;
    ViewGroup mScreenDecorHwcWindow;
    public final SecureSettings mSecureSettings;
    public int mTintColor;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WindowManager mWindowManager;
    public static final boolean DEBUG_DISABLE_SCREEN_DECORATIONS = SystemProperties.getBoolean("debug.disable_screen_decorations", false);
    public static final boolean DEBUG_SCREENSHOT_ROUNDED_CORNERS = SystemProperties.getBoolean("debug.screenshot_rounded_corners", false);
    public static final boolean sToolkitSetFrameRateReadOnly = true;
    public static final int[] DISPLAY_CUTOUT_IDS = {R.id.display_cutout, R.id.display_cutout_left, R.id.display_cutout_right, R.id.display_cutout_bottom};

    /* JADX INFO: renamed from: com.android.systemui.ScreenDecorations$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ ScreenDecorations this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.ScreenDecorations$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements PrivacyDotViewController.ShowingListener {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
        public final void onPrivacyDotHidden(View view) {
            this.this$0.updateOverlayWindowVisibilityIfViewExists(view);
        }

        @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
        public final void onPrivacyDotShown(View view) {
            this.this$0.updateOverlayWindowVisibilityIfViewExists(view);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ScreenDecorations$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements DisplayTracker.Callback {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayChanged() {
            ScreenDecorations screenDecorations = this.this$0;
            ScreenDecorationsLogger screenDecorationsLogger = screenDecorations.mLogger;
            screenDecorations.mContext.getDisplay().getDisplayInfo(screenDecorations.mDisplayInfo);
            DisplayInfo displayInfo = screenDecorations.mDisplayInfo;
            int i = displayInfo.rotation;
            if ((screenDecorations.mOverlays != null || screenDecorations.mScreenDecorHwcWindow != null) && (screenDecorations.mRotation != i || ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, displayInfo))) {
                Point point = new Point();
                point.x = screenDecorations.mDisplayInfo.getNaturalWidth();
                point.y = screenDecorations.mDisplayInfo.getNaturalHeight();
                screenDecorations.mPendingConfigChange = true;
                int i2 = screenDecorations.mRotation;
                if (i2 != i) {
                    LogBuffer logBuffer = screenDecorationsLogger.logBuffer;
                    LogMessage logMessageObtain = logBuffer.obtain("ScreenDecorationsLog", LogLevel.INFO, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(10), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.int1 = i2;
                    logMessageImpl.int2 = i;
                    logBuffer.commit(logMessageObtain);
                }
                if (!screenDecorations.mDisplaySize.equals(point)) {
                    Point point2 = screenDecorations.mDisplaySize;
                    LogBuffer logBuffer2 = screenDecorationsLogger.logBuffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("ScreenDecorationsLog", LogLevel.INFO, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(1), null);
                    LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                    logMessageImpl2.str1 = point2.flattenToString();
                    logMessageImpl2.str2 = point.flattenToString();
                    logBuffer2.commit(logMessageObtain2);
                }
                if (screenDecorations.mOverlays != null) {
                    for (int i3 = 0; i3 < 4; i3++) {
                        OverlayWindow overlayWindow = screenDecorations.mOverlays[i3];
                        if (overlayWindow != null) {
                            RegionInterceptingFrameLayout regionInterceptingFrameLayout = overlayWindow.rootView;
                            regionInterceptingFrameLayout.getViewTreeObserver().addOnPreDrawListener(screenDecorations.new RestartingPreDrawListener(regionInterceptingFrameLayout, i, point));
                        }
                    }
                }
                ViewGroup viewGroup = screenDecorations.mScreenDecorHwcWindow;
                if (viewGroup != null) {
                    viewGroup.getViewTreeObserver().addOnPreDrawListener(screenDecorations.new RestartingPreDrawListener(screenDecorations.mScreenDecorHwcWindow, i, point));
                }
                ScreenDecorHwcLayer screenDecorHwcLayer = screenDecorations.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer != null) {
                    screenDecorHwcLayer.pendingConfigChange = true;
                }
            }
            String str = screenDecorations.mDisplayInfo.uniqueId;
            if (Objects.equals(str, screenDecorations.mDisplayUniqueId)) {
                return;
            }
            screenDecorations.mDisplayUniqueId = str;
            DisplayDecorationSupport displayDecorationSupport = screenDecorations.mContext.getDisplay().getDisplayDecorationSupport();
            screenDecorations.mRoundedCornerResDelegate.updateDisplayUniqueId(null, str);
            if (screenDecorations.hasSameProviders(screenDecorations.getProviders(displayDecorationSupport != null))) {
                DisplayDecorationSupport displayDecorationSupport2 = screenDecorations.mHwcScreenDecorationSupport;
                if (displayDecorationSupport != null ? displayDecorationSupport2 != null && displayDecorationSupport.format == displayDecorationSupport2.format && displayDecorationSupport.alphaInterpretation == displayDecorationSupport2.alphaInterpretation : displayDecorationSupport2 == null) {
                    if (screenDecorations.mPendingManualConfigUpdate) {
                        screenDecorations.mPendingManualConfigUpdate = false;
                        screenDecorations.onConfigChanged(screenDecorations.mContext.getResources().getConfiguration());
                        return;
                    }
                    return;
                }
            }
            screenDecorations.mHwcScreenDecorationSupport = displayDecorationSupport;
            screenDecorations.removeAllOverlays();
            screenDecorations.setupDecorations();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ScreenDecorations$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements View.OnLayoutChangeListener {
        public /* synthetic */ ViewGroup val$overlayView;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.val$overlayView.removeOnLayoutChangeListener(this);
            this.val$overlayView.animate().alpha(1.0f).setDuration(1000L).start();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.ScreenDecorations$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements UserTracker.Callback {
        public /* synthetic */ ScreenDecorations this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ScreenDecorations screenDecorations = this.this$0;
            LogBuffer logBuffer = screenDecorations.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("ScreenDecorationsLog", LogLevel.DEBUG, new ScreenDecorationsLogger$$ExternalSyntheticLambda0(6), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            screenDecorations.mColorInversionSetting.setUserId(i);
            screenDecorations.updateColorInversion(screenDecorations.mColorInversionSetting.getValue());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class DisplayCutoutView extends DisplayCutoutBaseView {
        public final Rect mBoundingRect;
        public final List mBounds;
        public int mColor;
        public boolean mDebug;
        public final int mInitialPosition;
        public int mPosition;
        public int mRotation;
        public final Rect mTotalBounds;

        public DisplayCutoutView(int i, Context context) {
            super(context);
            this.mBounds = new ArrayList();
            this.mBoundingRect = new Rect();
            this.mTotalBounds = new Rect();
            this.mDebug = false;
            this.mColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
            this.mInitialPosition = i;
            this.paint.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            this.paint.setStyle(Paint.Style.FILL);
        }

        public static void boundsFromDirection(DisplayCutout displayCutout, int i, Rect rect) {
            if (i == 3) {
                rect.set(displayCutout.getBoundingRectLeft());
                return;
            }
            if (i == 5) {
                rect.set(displayCutout.getBoundingRectRight());
                return;
            }
            if (i == 48) {
                rect.set(displayCutout.getBoundingRectTop());
            } else if (i != 80) {
                rect.setEmpty();
            } else {
                rect.set(displayCutout.getBoundingRectBottom());
            }
        }

        public final int getGravity(DisplayCutout displayCutout) {
            int i = this.mPosition;
            return i == 0 ? !displayCutout.getBoundingRectLeft().isEmpty() ? 3 : 0 : i == 1 ? !displayCutout.getBoundingRectTop().isEmpty() ? 48 : 0 : i == 3 ? !displayCutout.getBoundingRectBottom().isEmpty() ? 80 : 0 : (i != 2 || displayCutout.getBoundingRectRight().isEmpty()) ? 0 : 5;
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            if (this.mBounds.isEmpty()) {
                super.onMeasure(i, i2);
                return;
            }
            if (!this.showProtection) {
                setMeasuredDimension(View.resolveSizeAndState(this.mBoundingRect.width(), i, 0), View.resolveSizeAndState(this.mBoundingRect.height(), i2, 0));
                return;
            }
            this.mTotalBounds.set(this.mBoundingRect);
            Rect rect = this.mTotalBounds;
            RectF rectF = this.protectionRect;
            rect.union((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            setMeasuredDimension(View.resolveSizeAndState(this.mTotalBounds.width(), i, 0), View.resolveSizeAndState(this.mTotalBounds.height(), i2, 0));
        }

        public void setColor$1(int i) {
            if (i == this.mColor) {
                return;
            }
            this.mColor = i;
            this.paint.setColor(i);
            invalidate();
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d2  */
        @Override // com.android.systemui.DisplayCutoutBaseView
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void updateCutout() {
            /*
                Method dump skipped, instruction units count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ScreenDecorations.DisplayCutoutView.updateCutout():void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestartingPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public final Point mTargetDisplaySize;
        public final int mTargetRotation;
        public final View mView;

        public RestartingPreDrawListener(View view, int i, Point point) {
            this.mView = view;
            this.mTargetRotation = i;
            this.mTargetDisplaySize = point;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() throws Throwable {
            this.mView.getViewTreeObserver().removeOnPreDrawListener(this);
            int i = this.mTargetRotation;
            ScreenDecorations screenDecorations = ScreenDecorations.this;
            if (i == screenDecorations.mRotation && screenDecorations.mDisplaySize.equals(this.mTargetDisplaySize)) {
                return true;
            }
            ScreenDecorations screenDecorations2 = ScreenDecorations.this;
            screenDecorations2.mPendingConfigChange = false;
            screenDecorations2.updateConfiguration();
            this.mView.invalidate();
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ValidatingPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public final View mView;

        public ValidatingPreDrawListener(View view) {
            this.mView = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ScreenDecorations.this.mContext.getDisplay().getDisplayInfo(ScreenDecorations.this.mDisplayInfo);
            ScreenDecorations screenDecorations = ScreenDecorations.this;
            DisplayInfo displayInfo = screenDecorations.mDisplayInfo;
            if ((displayInfo.rotation == screenDecorations.mRotation && !ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, displayInfo)) || ScreenDecorations.this.mPendingConfigChange) {
                return true;
            }
            this.mView.invalidate();
            return false;
        }
    }

    public ScreenDecorations(Context context, SecureSettings secureSettings, CommandRegistry commandRegistry, UserTracker userTracker, DisplayTracker displayTracker, PrivacyDotViewController privacyDotViewController, PrivacyDotDecorProviderFactory privacyDotDecorProviderFactory, FaceScanningProviderFactoryImpl faceScanningProviderFactoryImpl, ScreenDecorationsLogger screenDecorationsLogger, FacePropertyRepositoryImpl facePropertyRepositoryImpl, JavaAdapter javaAdapter, CameraProtectionLoaderImpl cameraProtectionLoaderImpl, WindowManager windowManager, Handler handler, DelayableExecutor delayableExecutor) {
        DebugRoundedCornerDelegate debugRoundedCornerDelegate = new DebugRoundedCornerDelegate();
        debugRoundedCornerDelegate.topRoundedSize = new Size(0, 0);
        debugRoundedCornerDelegate.bottomRoundedSize = new Size(0, 0);
        debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio = 1.0f;
        debugRoundedCornerDelegate.color = -65536;
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.FILL);
        debugRoundedCornerDelegate.paint = paint;
        this.mDebugRoundedCornerDelegate = debugRoundedCornerDelegate;
        this.mProviderRefreshToken = 0;
        this.mOverlays = null;
        this.mTintColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        this.mDisplaySize = new Point();
        this.mDisplayInfo = new DisplayInfo();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCameraTransitionCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPrivacyDotShowingListener = anonymousClass2;
        ScreenDecorations$$ExternalSyntheticLambda4 screenDecorations$$ExternalSyntheticLambda4 = new ScreenDecorations$$ExternalSyntheticLambda4();
        screenDecorations$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenDecorCommandCallback = screenDecorations$$ExternalSyntheticLambda4;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass6;
        this.mContext = context;
        this.mSecureSettings = secureSettings;
        this.mCommandRegistry = commandRegistry;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mDotViewController = privacyDotViewController;
        this.mDotFactory = privacyDotDecorProviderFactory;
        this.mFaceScanningFactory = faceScanningProviderFactoryImpl;
        this.mCameraProtectionLoader = cameraProtectionLoaderImpl;
        this.mFaceScanningViewId = R.id.face_scanning_anim;
        this.mLogger = screenDecorationsLogger;
        this.mFacePropertyRepository = facePropertyRepositoryImpl;
        this.mJavaAdapter = javaAdapter;
        this.mWindowManager = windowManager;
        this.mHandler = handler;
        this.mExecutor = delayableExecutor;
    }

    public static boolean displaySizeChanged(Point point, DisplayInfo displayInfo) {
        return (point.x == displayInfo.getNaturalWidth() && point.y == displayInfo.getNaturalHeight()) ? false : true;
    }

    public static int getBoundPositionFromRotation(int i, int i2) {
        int i3 = i - i2;
        return i3 < 0 ? i3 + 4 : i3;
    }

    public static WindowManager.LayoutParams getWindowLayoutBaseParams(boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2024, 536871224, -3);
        int i = layoutParams.privateFlags;
        layoutParams.privateFlags = 536870992 | i;
        if (!DEBUG_SCREENSHOT_ROUNDED_CORNERS && z) {
            layoutParams.privateFlags = 537919568 | i;
        }
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.privateFlags |= 16777216;
        return layoutParams;
    }

    public static String getWindowTitleByPos(int i) {
        if (i == 0) {
            return "ScreenDecorOverlayLeft";
        }
        if (i == 1) {
            return "ScreenDecorOverlay";
        }
        if (i == 2) {
            return "ScreenDecorOverlayRight";
        }
        if (i == 3) {
            return "ScreenDecorOverlayBottom";
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "unknown bound position: "));
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ScreenDecorations state:");
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.increaseIndent();
        StringBuilder sb = new StringBuilder("DEBUG_DISABLE_SCREEN_DECORATIONS:");
        boolean z = DEBUG_DISABLE_SCREEN_DECORATIONS;
        sb.append(z);
        printWriterAsIndenting.println(sb.toString());
        if (z) {
            return;
        }
        printWriterAsIndenting.println("mDebug:" + this.mDebug);
        printWriterAsIndenting.println("mIsPrivacyDotEnabled:" + this.mDotFactory.getHasProviders());
        printWriterAsIndenting.println("shouldOptimizeOverlayVisibility:" + shouldOptimizeVisibility());
        FaceScanningProviderFactoryImpl faceScanningProviderFactoryImpl = this.mFaceScanningFactory;
        boolean hasProviders = faceScanningProviderFactoryImpl.getHasProviders();
        KeyguardUpdateMonitor keyguardUpdateMonitor = faceScanningProviderFactoryImpl.keyguardUpdateMonitor;
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("supportsShowingFaceScanningAnim:", hasProviders, printWriterAsIndenting);
        if (hasProviders) {
            printWriterAsIndenting.increaseIndent();
            StringBuilder sb2 = new StringBuilder("canShowFaceScanningAnim:");
            sb2.append(faceScanningProviderFactoryImpl.getHasProviders() && keyguardUpdateMonitor.isFaceEnabledAndEnrolled());
            printWriterAsIndenting.println(sb2.toString());
            StringBuilder sb3 = new StringBuilder("shouldShowFaceScanningAnim (at time dump was taken):");
            sb3.append(faceScanningProviderFactoryImpl.getHasProviders() && keyguardUpdateMonitor.isFaceEnabledAndEnrolled() && (keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() || faceScanningProviderFactoryImpl.authController.isShowing()));
            printWriterAsIndenting.println(sb3.toString());
            printWriterAsIndenting.decreaseIndent();
        }
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            faceScanningOverlay.dump(printWriterAsIndenting);
        }
        printWriterAsIndenting.println("mPendingConfigChange:" + this.mPendingConfigChange);
        if (this.mHwcScreenDecorationSupport != null) {
            printWriterAsIndenting.increaseIndent();
            printWriterAsIndenting.println("mHwcScreenDecorationSupport:");
            printWriterAsIndenting.increaseIndent();
            printWriterAsIndenting.println("format=" + PixelFormat.formatToString(this.mHwcScreenDecorationSupport.format));
            int i = this.mHwcScreenDecorationSupport.alphaInterpretation;
            printWriterAsIndenting.println("alphaInterpretation=".concat(i != 0 ? i != 1 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown: ") : "MASK" : "COVERAGE"));
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.decreaseIndent();
        } else {
            printWriterAsIndenting.increaseIndent();
            printWriter.println("mHwcScreenDecorationSupport: null");
            printWriterAsIndenting.decreaseIndent();
        }
        if (this.mScreenDecorHwcLayer != null) {
            printWriterAsIndenting.increaseIndent();
            this.mScreenDecorHwcLayer.dump(printWriterAsIndenting);
            printWriterAsIndenting.decreaseIndent();
        } else {
            printWriterAsIndenting.println("mScreenDecorHwcLayer: null");
        }
        if (this.mOverlays != null) {
            StringBuilder sb4 = new StringBuilder("mOverlays(left,top,right,bottom)=(");
            sb4.append(this.mOverlays[0] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[1] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[2] != null);
            sb4.append(",");
            sb4.append(this.mOverlays[3] != null);
            sb4.append(")");
            printWriterAsIndenting.println(sb4.toString());
            for (int i2 = 0; i2 < 4; i2++) {
                OverlayWindow overlayWindow = this.mOverlays[i2];
                if (overlayWindow != null) {
                    RegionInterceptingFrameLayout regionInterceptingFrameLayout = overlayWindow.rootView;
                    printWriter.println("  " + getWindowTitleByPos(i2) + "=");
                    StringBuilder sb5 = new StringBuilder("    rootView=");
                    sb5.append(regionInterceptingFrameLayout);
                    printWriter.println(sb5.toString());
                    int childCount = regionInterceptingFrameLayout.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = regionInterceptingFrameLayout.getChildAt(i3);
                        Pair pair = (Pair) overlayWindow.viewProviderMap.get(Integer.valueOf(childAt.getId()));
                        printWriter.println("    child[" + i3 + "]=" + childAt + " " + (pair != null ? (DecorProvider) pair.getSecond() : null));
                    }
                }
            }
        }
        this.mRoundedCornerResDelegate.dump(printWriter, strArr);
        DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
        debugRoundedCornerDelegate.getClass();
        printWriter.println("DebugRoundedCornerDelegate state:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  hasTop=", debugRoundedCornerDelegate.hasTop);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  hasBottom=", debugRoundedCornerDelegate.hasBottom);
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m(debugRoundedCornerDelegate.topRoundedSize.getWidth(), debugRoundedCornerDelegate.topRoundedSize.getHeight(), "  topRoundedSize(w,h)=(", ",", ")"));
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m(debugRoundedCornerDelegate.bottomRoundedSize.getWidth(), debugRoundedCornerDelegate.bottomRoundedSize.getHeight(), "  bottomRoundedSize(w,h)=(", ",", ")"));
        printWriter.println("  physicalPixelDisplaySizeRatio=" + debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio);
    }

    public final WindowManager.LayoutParams getHwcWindowLayoutParams() {
        WindowManager.LayoutParams windowLayoutBaseParams = getWindowLayoutBaseParams(true);
        windowLayoutBaseParams.width = -1;
        windowLayoutBaseParams.height = -1;
        windowLayoutBaseParams.setTitle("ScreenDecorHwcOverlay");
        if (sToolkitSetFrameRateReadOnly) {
            windowLayoutBaseParams.setFrameRateBoostOnTouchEnabled(false);
            windowLayoutBaseParams.setFrameRatePowerSavingsBalanced(false);
        }
        windowLayoutBaseParams.gravity = 8388659;
        if (!this.mDebug) {
            windowLayoutBaseParams.setColorMode(4);
        }
        return windowLayoutBaseParams;
    }

    public View getOverlayView(int i) {
        View view;
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr == null) {
            return null;
        }
        for (OverlayWindow overlayWindow : overlayWindowArr) {
            if (overlayWindow != null && (view = overlayWindow.getView(i)) != null) {
                return view;
            }
        }
        return null;
    }

    public float getPhysicalPixelDisplaySizeRatio() {
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        Display.Mode maximumResolutionDisplayMode = DisplayUtils.getMaximumResolutionDisplayMode(this.mDisplayInfo.supportedModes);
        if (maximumResolutionDisplayMode == null) {
            return 1.0f;
        }
        return DisplayUtils.getPhysicalPixelDisplaySizeRatio(maximumResolutionDisplayMode.getPhysicalWidth(), maximumResolutionDisplayMode.getPhysicalHeight(), this.mDisplayInfo.getNaturalWidth(), this.mDisplayInfo.getNaturalHeight());
    }

    public List getProviders(boolean z) {
        ArrayList arrayList = new ArrayList(this.mDotFactory.getProviders());
        arrayList.addAll(this.mFaceScanningFactory.getProviders());
        if (!z) {
            if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
                arrayList.addAll(this.mDebugRoundedCornerFactory.getProviders());
            } else {
                arrayList.addAll(this.mRoundedCornerFactory.getProviders());
            }
            arrayList.addAll(this.mCutoutFactory.getProviders());
        }
        return arrayList;
    }

    public WindowManager.LayoutParams getWindowLayoutParams(int i) {
        WindowManager.LayoutParams windowLayoutBaseParams = getWindowLayoutBaseParams(true);
        int boundPositionFromRotation = getBoundPositionFromRotation(i, this.mRotation);
        int i2 = 3;
        windowLayoutBaseParams.width = (boundPositionFromRotation == 1 || boundPositionFromRotation == 3) ? -1 : -2;
        int boundPositionFromRotation2 = getBoundPositionFromRotation(i, this.mRotation);
        windowLayoutBaseParams.height = (boundPositionFromRotation2 == 1 || boundPositionFromRotation2 == 3) ? -2 : -1;
        windowLayoutBaseParams.setTitle(getWindowTitleByPos(i));
        int boundPositionFromRotation3 = getBoundPositionFromRotation(i, this.mRotation);
        if (boundPositionFromRotation3 != 0) {
            if (boundPositionFromRotation3 == 1) {
                i2 = 48;
            } else if (boundPositionFromRotation3 == 2) {
                i2 = 5;
            } else {
                if (boundPositionFromRotation3 != 3) {
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "unknown bound position: "));
                }
                i2 = 80;
            }
        }
        windowLayoutBaseParams.gravity = i2;
        return windowLayoutBaseParams;
    }

    public final int getWindowVisibility(OverlayWindow overlayWindow, boolean z) {
        if (!z) {
            return 0;
        }
        int[] iArr = {R.id.privacy_dot_top_left_container, R.id.privacy_dot_top_right_container, R.id.privacy_dot_bottom_left_container, R.id.privacy_dot_bottom_right_container, this.mFaceScanningViewId};
        for (int i = 0; i < 5; i++) {
            View view = overlayWindow.getView(iArr[i]);
            if (view != null && view.getVisibility() == 0) {
                return 0;
            }
        }
        return 4;
    }

    public boolean hasOverlays() {
        if (this.mOverlays == null) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (this.mOverlays[i] != null) {
                return true;
            }
        }
        this.mOverlays = null;
        return false;
    }

    public boolean hasSameProviders(List list) {
        ArrayList arrayList = new ArrayList();
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr != null) {
            for (OverlayWindow overlayWindow : overlayWindowArr) {
                if (overlayWindow != null) {
                    arrayList.addAll(CollectionsKt.toList(overlayWindow.viewProviderMap.keySet()));
                }
            }
        }
        if (arrayList.size() == list.size()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!arrayList.contains(Integer.valueOf(((DecorProvider) it.next()).getViewId()))) {
                }
            }
            return true;
        }
        return false;
    }

    public void hideCameraProtection() {
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            ScreenDecorations$$ExternalSyntheticLambda5 screenDecorations$$ExternalSyntheticLambda5 = new ScreenDecorations$$ExternalSyntheticLambda5(1);
            screenDecorations$$ExternalSyntheticLambda5.f$0 = this;
            screenDecorations$$ExternalSyntheticLambda5.f$1 = faceScanningOverlay;
            VarHandle.storeStoreFence();
            faceScanningOverlay.hideOverlayRunnable = screenDecorations$$ExternalSyntheticLambda5;
            faceScanningOverlay.enableShowProtection(false);
        }
        ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
        if (screenDecorHwcLayer != null) {
            screenDecorHwcLayer.enableShowProtection(false);
            return;
        }
        int i = 0;
        for (int i2 : DISPLAY_CUTOUT_IDS) {
            View overlayView = getOverlayView(i2);
            if (overlayView instanceof DisplayCutoutView) {
                i++;
                ((DisplayCutoutView) overlayView).enableShowProtection(false);
            }
        }
        if (i == 0) {
            Log.e("ScreenDecorations", "CutoutView not initialized hideCameraProtection");
        }
    }

    public final void initOverlay(OverlayWindow overlayWindow, List list, boolean z) {
        overlayWindow.getClass();
        if (list.size() != overlayWindow.viewProviderMap.size()) {
            ScreenDecorations$$ExternalSyntheticLambda6 screenDecorations$$ExternalSyntheticLambda6 = new ScreenDecorations$$ExternalSyntheticLambda6();
            screenDecorations$$ExternalSyntheticLambda6.f$0 = this;
            screenDecorations$$ExternalSyntheticLambda6.f$1 = overlayWindow;
            VarHandle.storeStoreFence();
            list.forEach(screenDecorations$$ExternalSyntheticLambda6);
            break;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (overlayWindow.getView(((DecorProvider) it.next()).getViewId()) == null) {
                    ScreenDecorations$$ExternalSyntheticLambda6 screenDecorations$$ExternalSyntheticLambda62 = new ScreenDecorations$$ExternalSyntheticLambda6();
                    screenDecorations$$ExternalSyntheticLambda62.f$0 = this;
                    screenDecorations$$ExternalSyntheticLambda62.f$1 = overlayWindow;
                    VarHandle.storeStoreFence();
                    list.forEach(screenDecorations$$ExternalSyntheticLambda62);
                    break;
                }
            }
        }
        overlayWindow.rootView.setVisibility(getWindowVisibility(overlayWindow, z));
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (DEBUG_DISABLE_SCREEN_DECORATIONS) {
            Log.i("ScreenDecorations", "ScreenDecorations is disabled");
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(0);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
    }

    public void onFaceSensorLocationChanged(Point point) {
        this.mLogger.logBuffer.log("ScreenDecorationsLog", LogLevel.DEBUG, "AuthControllerCallback in ScreenDecorations triggered", null);
        DelayableExecutor delayableExecutor = this.mExecutor;
        if (delayableExecutor != null) {
            ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(2);
            screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        }
    }

    public final void removeAllOverlays() {
        if (this.mOverlays == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            OverlayWindow[] overlayWindowArr = this.mOverlays;
            OverlayWindow overlayWindow = overlayWindowArr[i];
            if (overlayWindow != null && overlayWindowArr != null && overlayWindow != null) {
                this.mWindowManager.removeViewImmediate(overlayWindow.rootView);
                this.mOverlays[i] = null;
            }
        }
        this.mOverlays = null;
    }

    public final void removeHwcOverlay() {
        ViewGroup viewGroup = this.mScreenDecorHwcWindow;
        if (viewGroup == null) {
            return;
        }
        this.mWindowManager.removeViewImmediate(viewGroup);
        this.mScreenDecorHwcWindow = null;
        this.mScreenDecorHwcLayer = null;
    }

    public void setDebug(boolean z) {
        if (this.mDebug == z) {
            return;
        }
        this.mDebug = z;
        if (!z) {
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
            debugRoundedCornerDelegate.hasTop = false;
            debugRoundedCornerDelegate.topRoundedDrawable = null;
            debugRoundedCornerDelegate.topRoundedSize = new Size(0, 0);
            debugRoundedCornerDelegate.hasBottom = false;
            debugRoundedCornerDelegate.bottomRoundedDrawable = null;
            debugRoundedCornerDelegate.bottomRoundedSize = new Size(0, 0);
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(3);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
    }

    public void setSize(View view, Size size) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Type inference failed for: r1v31, types: [com.android.systemui.ScreenDecorations$4] */
    public final void setupDecorations() {
        Object next;
        Integer num;
        View overlayView;
        View overlayView2;
        View overlayView3;
        OverlayWindow[] overlayWindowArr;
        OverlayWindow overlayWindow;
        Trace.beginSection("ScreenDecorations#setupDecorations");
        UserTracker userTracker = this.mUserTracker;
        if (this.mRoundedCornerFactory.getHasProviders() || this.mDebugRoundedCornerFactory.getHasProviders() || this.mCutoutFactory.getHasProviders() || this.mDotFactory.getHasProviders() || this.mFaceScanningFactory.getHasProviders()) {
            List providers = getProviders(this.mHwcScreenDecorationSupport != null);
            if (this.mOverlays != null) {
                int[] array = providers.stream().mapToInt(new ScreenDecorations$$ExternalSyntheticLambda10()).toArray();
                for (OverlayWindow overlayWindow2 : this.mOverlays) {
                    if (overlayWindow2 != null) {
                        Iterator it = CollectionsKt.toList(overlayWindow2.viewProviderMap.keySet()).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (array == null || ArraysKt.indexOf(iIntValue, array) < 0) {
                                View view = overlayWindow2.getView(iIntValue);
                                if (view != null) {
                                    overlayWindow2.rootView.removeView(view);
                                    overlayWindow2.viewProviderMap.remove(Integer.valueOf(iIntValue));
                                }
                            }
                        }
                    }
                }
            }
            if (this.mHwcScreenDecorationSupport == null) {
                removeHwcOverlay();
            } else if (this.mScreenDecorHwcWindow == null) {
                this.mScreenDecorHwcWindow = (ViewGroup) LayoutInflater.from(this.mContext).inflate(R.layout.screen_decor_hwc_layer, (ViewGroup) null);
                Context context = this.mContext;
                DisplayDecorationSupport displayDecorationSupport = this.mHwcScreenDecorationSupport;
                boolean z = this.mDebug;
                ScreenDecorHwcLayer screenDecorHwcLayer = new ScreenDecorHwcLayer(context);
                screenDecorHwcLayer.debug = z;
                screenDecorHwcLayer.color = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
                screenDecorHwcLayer.transparentRect = new Rect();
                screenDecorHwcLayer.tempRect = new Rect();
                int i = displayDecorationSupport.format;
                if (i != 56) {
                    throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Attempting to use unsupported mode ", PixelFormat.formatToString(i)));
                }
                if (z) {
                    screenDecorHwcLayer.color = -16711936;
                    screenDecorHwcLayer.paint.setColor(-16711936);
                    screenDecorHwcLayer.bgColor = 0;
                    screenDecorHwcLayer.useInvertedAlphaColor = false;
                    Paint paint = new Paint();
                    paint.setColor(788594432);
                    paint.setStyle(Paint.Style.FILL);
                    screenDecorHwcLayer.debugTransparentRegionPaint = paint;
                } else {
                    boolean z2 = displayDecorationSupport.alphaInterpretation == 0;
                    screenDecorHwcLayer.useInvertedAlphaColor = z2;
                    if (z2) {
                        screenDecorHwcLayer.color = 0;
                        screenDecorHwcLayer.paint.setColor(0);
                        screenDecorHwcLayer.bgColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
                    } else {
                        screenDecorHwcLayer.color = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
                        screenDecorHwcLayer.paint.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
                        screenDecorHwcLayer.bgColor = 0;
                    }
                    screenDecorHwcLayer.debugTransparentRegionPaint = null;
                }
                screenDecorHwcLayer.cornerFilter = new PorterDuffColorFilter(screenDecorHwcLayer.color, PorterDuff.Mode.SRC_IN);
                screenDecorHwcLayer.cornerBgFilter = new PorterDuffColorFilter(screenDecorHwcLayer.bgColor, PorterDuff.Mode.SRC_OUT);
                Paint paint2 = new Paint();
                screenDecorHwcLayer.clearPaint = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                VarHandle.storeStoreFence();
                this.mScreenDecorHwcLayer = screenDecorHwcLayer;
                this.mScreenDecorHwcWindow.addView(screenDecorHwcLayer, new FrameLayout.LayoutParams(-1, -1, 8388659));
                this.mWindowManager.addView(this.mScreenDecorHwcWindow, getHwcWindowLayoutParams());
                updateHwLayerRoundedCornerExistAndSize();
                updateHwLayerRoundedCornerDrawable();
                this.mScreenDecorHwcWindow.getViewTreeObserver().addOnPreDrawListener(new ValidatingPreDrawListener(this.mScreenDecorHwcWindow));
            }
            boolean[] zArr = new boolean[4];
            boolean zShouldOptimizeVisibility = shouldOptimizeVisibility();
            while (true) {
                if (providers.isEmpty()) {
                    num = null;
                } else {
                    Iterator it2 = providers.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((DecorProvider) next).getAlignedBounds().size() == 1) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    DecorProvider decorProvider = (DecorProvider) next;
                    if (decorProvider != null) {
                        num = (Integer) decorProvider.getAlignedBounds().get(0);
                    } else {
                        int[] iArr = new int[4];
                        iArr[0] = 0;
                        iArr[1] = 0;
                        iArr[2] = 0;
                        iArr[3] = 0;
                        Iterator it3 = providers.iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = ((DecorProvider) it3.next()).getAlignedBounds().iterator();
                            while (it4.hasNext()) {
                                int iIntValue2 = ((Number) it4.next()).intValue();
                                iArr[iIntValue2] = iArr[iIntValue2] + 1;
                            }
                        }
                        Integer[] numArr = {1, 3, 0, 2};
                        int i2 = 0;
                        Integer num2 = null;
                        for (int i3 = 0; i3 < 4; i3++) {
                            Integer num3 = numArr[i3];
                            int i4 = iArr[num3.intValue()];
                            if (i4 > i2) {
                                num2 = num3;
                                i2 = i4;
                            }
                        }
                        num = num2;
                    }
                }
                if (num == null) {
                    break;
                }
                zArr[num.intValue()] = true;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : providers) {
                    if (((DecorProvider) obj).getAlignedBounds().contains(num)) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                List list = (List) pair.getSecond();
                int iIntValue3 = num.intValue();
                List list2 = (List) pair.getFirst();
                if (this.mOverlays == null) {
                    this.mOverlays = new OverlayWindow[4];
                }
                OverlayWindow[] overlayWindowArr2 = this.mOverlays;
                OverlayWindow overlayWindow3 = overlayWindowArr2[iIntValue3];
                if (overlayWindow3 != null) {
                    initOverlay(overlayWindow3, list2, zShouldOptimizeVisibility);
                } else {
                    Context context2 = this.mContext;
                    OverlayWindow overlayWindow4 = new OverlayWindow();
                    overlayWindow4.context = context2;
                    overlayWindow4.rootView = new RegionInterceptingFrameLayout(context2);
                    overlayWindow4.viewProviderMap = new LinkedHashMap();
                    VarHandle.storeStoreFence();
                    overlayWindowArr2[iIntValue3] = overlayWindow4;
                    initOverlay(this.mOverlays[iIntValue3], list2, zShouldOptimizeVisibility);
                    RegionInterceptingFrameLayout regionInterceptingFrameLayout = this.mOverlays[iIntValue3].rootView;
                    regionInterceptingFrameLayout.setSystemUiVisibility(LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
                    regionInterceptingFrameLayout.setAlpha(0.0f);
                    regionInterceptingFrameLayout.setForceDarkAllowed(false);
                    this.mWindowManager.addView(regionInterceptingFrameLayout, getWindowLayoutParams(iIntValue3));
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                    anonymousClass5.val$overlayView = regionInterceptingFrameLayout;
                    VarHandle.storeStoreFence();
                    regionInterceptingFrameLayout.addOnLayoutChangeListener(anonymousClass5);
                    regionInterceptingFrameLayout.getRootView().getViewTreeObserver().addOnPreDrawListener(new ValidatingPreDrawListener(regionInterceptingFrameLayout.getRootView()));
                }
                providers = list;
            }
            for (int i5 = 0; i5 < 4; i5++) {
                if (!zArr[i5] && (overlayWindowArr = this.mOverlays) != null && (overlayWindow = overlayWindowArr[i5]) != null) {
                    this.mWindowManager.removeViewImmediate(overlayWindow.rootView);
                    this.mOverlays[i5] = null;
                }
            }
            PrivacyDotViewController privacyDotViewController = this.mDotViewController;
            if (zShouldOptimizeVisibility) {
                ((PrivacyDotViewControllerImpl) privacyDotViewController).showingListener = this.mPrivacyDotShowingListener;
            } else {
                ((PrivacyDotViewControllerImpl) privacyDotViewController).showingListener = null;
            }
            View overlayView4 = getOverlayView(R.id.privacy_dot_top_left_container);
            if (overlayView4 != null && (overlayView = getOverlayView(R.id.privacy_dot_top_right_container)) != null && (overlayView2 = getOverlayView(R.id.privacy_dot_bottom_left_container)) != null && (overlayView3 = getOverlayView(R.id.privacy_dot_bottom_right_container)) != null) {
                ((PrivacyDotViewControllerImpl) privacyDotViewController).initialize(overlayView4, overlayView, overlayView2, overlayView3);
            }
        } else {
            removeAllOverlays();
            removeHwcOverlay();
        }
        if (!hasOverlays() && this.mScreenDecorHwcWindow == null) {
            AnonymousClass4 anonymousClass4 = this.mColorInversionSetting;
            if (anonymousClass4 != null) {
                anonymousClass4.setListening(false);
            }
            ((UserTrackerImpl) userTracker).removeCallback(this.mUserChangedCallback);
            this.mIsRegistered = false;
        } else if (!this.mIsRegistered) {
            if (this.mColorInversionSetting == null) {
                this.mColorInversionSetting = new UserSettingObserver(this.mSecureSettings, this.mHandler, ((UserTrackerImpl) userTracker).getUserId()) { // from class: com.android.systemui.ScreenDecorations.4
                    @Override // com.android.systemui.qs.UserSettingObserver
                    public final void handleValueChanged(int i6) {
                        ScreenDecorations.this.updateColorInversion(i6);
                    }
                };
            }
            setListening(true);
            onChange(false);
            updateColorInversion(getValue());
            ((UserTrackerImpl) userTracker).addCallback(this.mUserChangedCallback, this.mExecutor);
            this.mIsRegistered = true;
        }
        Trace.endSection();
    }

    public final boolean shouldOptimizeVisibility() {
        if (!this.mDotFactory.getHasProviders() && !this.mFaceScanningFactory.getHasProviders()) {
            return false;
        }
        if (this.mHwcScreenDecorationSupport == null) {
            return (this.mRoundedCornerFactory.getHasProviders() || this.mDebugRoundedCornerFactory.getHasProviders() || this.mCutoutFactory.getHasProviders()) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void showCameraProtection(android.graphics.Path r17, android.graphics.Rect r18) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ScreenDecorations.showCameraProtection(android.graphics.Path, android.graphics.Rect):void");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (DEBUG_DISABLE_SCREEN_DECORATIONS) {
            Log.i("ScreenDecorations", "ScreenDecorations is disabled");
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(4);
        screenDecorations$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        ScreenDecorations$$ExternalSyntheticLambda9 screenDecorations$$ExternalSyntheticLambda9 = new ScreenDecorations$$ExternalSyntheticLambda9();
        screenDecorations$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandRegistry.registerCommand("screen-decor", screenDecorations$$ExternalSyntheticLambda9);
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.android.systemui.CameraAvailabilityListener$availabilityCallback$1] */
    public final void startOnScreenDecorationsThread() throws Throwable {
        Trace.beginSection("ScreenDecorations#startOnScreenDecorationsThread");
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        DisplayInfo displayInfo = this.mDisplayInfo;
        this.mRotation = displayInfo.rotation;
        this.mDisplaySize.x = displayInfo.getNaturalWidth();
        this.mDisplaySize.y = this.mDisplayInfo.getNaturalHeight();
        DisplayInfo displayInfo2 = this.mDisplayInfo;
        this.mDisplayUniqueId = displayInfo2.uniqueId;
        this.mDisplayCutout = displayInfo2.displayCutout;
        Resources resources = this.mContext.getResources();
        String str = this.mDisplayUniqueId;
        RoundedCornerResDelegateImpl roundedCornerResDelegateImpl = new RoundedCornerResDelegateImpl();
        roundedCornerResDelegateImpl.res = resources;
        roundedCornerResDelegateImpl.displayUniqueId = str;
        roundedCornerResDelegateImpl.topRoundedSize = new Size(0, 0);
        roundedCornerResDelegateImpl.bottomRoundedSize = new Size(0, 0);
        roundedCornerResDelegateImpl.physicalPixelDisplaySizeRatio = 1.0f;
        roundedCornerResDelegateImpl.reloadRes();
        roundedCornerResDelegateImpl.reloadMeasures();
        VarHandle.storeStoreFence();
        this.mRoundedCornerResDelegate = roundedCornerResDelegateImpl;
        float physicalPixelDisplaySizeRatio = getPhysicalPixelDisplaySizeRatio();
        if (roundedCornerResDelegateImpl.physicalPixelDisplaySizeRatio != physicalPixelDisplaySizeRatio) {
            roundedCornerResDelegateImpl.physicalPixelDisplaySizeRatio = physicalPixelDisplaySizeRatio;
            roundedCornerResDelegateImpl.reloadMeasures();
        }
        this.mRoundedCornerFactory = new RoundedCornerDecorProviderFactory(this.mRoundedCornerResDelegate);
        this.mDebugRoundedCornerFactory = new RoundedCornerDecorProviderFactory(this.mDebugRoundedCornerDelegate);
        Resources resources2 = this.mContext.getResources();
        Display display = this.mContext.getDisplay();
        CutoutDecorProviderFactory cutoutDecorProviderFactory = new CutoutDecorProviderFactory();
        cutoutDecorProviderFactory.res = resources2;
        cutoutDecorProviderFactory.display = display;
        cutoutDecorProviderFactory.displayInfo = new DisplayInfo();
        VarHandle.storeStoreFence();
        this.mCutoutFactory = cutoutDecorProviderFactory;
        this.mHwcScreenDecorationSupport = this.mContext.getDisplay().getDisplayDecorationSupport();
        updateHwLayerRoundedCornerDrawable();
        setupDecorations();
        if (this.mContext.getResources().getBoolean(R.bool.config_enableDisplayCutoutProtection)) {
            Context context = this.mContext;
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            Resources resources3 = context.getResources();
            List listLoadCameraProtectionInfoList = this.mCameraProtectionLoader.loadCameraProtectionInfoList();
            String string = resources3.getString(R.string.config_cameraProtectionExcludedPackages);
            final CameraAvailabilityListener cameraAvailabilityListener = new CameraAvailabilityListener();
            cameraAvailabilityListener.cameraManager = cameraManager;
            cameraAvailabilityListener.cameraProtectionInfoList = listLoadCameraProtectionInfoList;
            cameraAvailabilityListener.executor = this.mExecutor;
            cameraAvailabilityListener.unavailablePhysicalCameras = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            cameraAvailabilityListener.listeners = arrayList;
            cameraAvailabilityListener.availabilityCallback = new CameraManager.AvailabilityCallback() { // from class: com.android.systemui.CameraAvailabilityListener$availabilityCallback$1
                public final void onCameraClosed(String str2) {
                    CameraAvailabilityListener cameraAvailabilityListener2 = cameraAvailabilityListener;
                    cameraAvailabilityListener2.openCamera = null;
                    CameraProtectionInfo cameraProtectionInfo = cameraAvailabilityListener2.activeProtectionInfo;
                    if (Intrinsics.areEqual(cameraProtectionInfo != null ? cameraProtectionInfo.logicalCameraId : null, str2)) {
                        CameraAvailabilityListener.access$notifyCameraInactive(cameraAvailabilityListener);
                    }
                    cameraAvailabilityListener.activeProtectionInfo = null;
                }

                public final void onCameraOpened(String str2, String str3) {
                    Object next;
                    CameraAvailabilityListener cameraAvailabilityListener2 = cameraAvailabilityListener;
                    CameraAvailabilityListener.OpenCameraInfo openCameraInfo = new CameraAvailabilityListener.OpenCameraInfo();
                    openCameraInfo.logicalCameraId = str2;
                    openCameraInfo.packageId = str3;
                    VarHandle.storeStoreFence();
                    cameraAvailabilityListener2.openCamera = openCameraInfo;
                    if (cameraAvailabilityListener2.excludedPackageIds.contains(str3)) {
                        return;
                    }
                    CameraAvailabilityListener cameraAvailabilityListener3 = cameraAvailabilityListener;
                    Iterator it = cameraAvailabilityListener3.cameraProtectionInfoList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) next;
                        if (Intrinsics.areEqual(str2, cameraProtectionInfo.logicalCameraId) && !CollectionsKt.contains(cameraAvailabilityListener3.unavailablePhysicalCameras, cameraProtectionInfo.physicalCameraId)) {
                            break;
                        }
                    }
                    CameraProtectionInfo cameraProtectionInfo2 = (CameraProtectionInfo) next;
                    if (cameraProtectionInfo2 != null) {
                        CameraAvailabilityListener cameraAvailabilityListener4 = cameraAvailabilityListener;
                        cameraAvailabilityListener4.activeProtectionInfo = cameraProtectionInfo2;
                        cameraAvailabilityListener4.notifyCameraActive(cameraProtectionInfo2);
                    }
                }

                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onPhysicalCameraAvailable(String str2, String str3) {
                    Object next;
                    cameraAvailabilityListener.unavailablePhysicalCameras.remove(str3);
                    CameraAvailabilityListener.OpenCameraInfo openCameraInfo = cameraAvailabilityListener.openCamera;
                    if (openCameraInfo != null && Intrinsics.areEqual(openCameraInfo.logicalCameraId, str2)) {
                        CameraAvailabilityListener cameraAvailabilityListener2 = cameraAvailabilityListener;
                        if (cameraAvailabilityListener2.excludedPackageIds.contains(openCameraInfo.packageId)) {
                            return;
                        }
                        Iterator it = cameraAvailabilityListener.cameraProtectionInfoList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) next;
                            if (Intrinsics.areEqual(cameraProtectionInfo.logicalCameraId, str2) && Intrinsics.areEqual(cameraProtectionInfo.physicalCameraId, str3)) {
                                break;
                            }
                        }
                        CameraProtectionInfo cameraProtectionInfo2 = (CameraProtectionInfo) next;
                        if (cameraProtectionInfo2 != null) {
                            CameraAvailabilityListener cameraAvailabilityListener3 = cameraAvailabilityListener;
                            cameraAvailabilityListener3.activeProtectionInfo = cameraProtectionInfo2;
                            cameraAvailabilityListener3.notifyCameraActive(cameraProtectionInfo2);
                        }
                    }
                }

                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onPhysicalCameraUnavailable(String str2, String str3) {
                    cameraAvailabilityListener.unavailablePhysicalCameras.add(str3);
                    CameraProtectionInfo cameraProtectionInfo = cameraAvailabilityListener.activeProtectionInfo;
                    if (cameraProtectionInfo != null && Intrinsics.areEqual(cameraProtectionInfo.logicalCameraId, str2) && Intrinsics.areEqual(cameraProtectionInfo.physicalCameraId, str3)) {
                        CameraAvailabilityListener cameraAvailabilityListener2 = cameraAvailabilityListener;
                        cameraAvailabilityListener2.activeProtectionInfo = null;
                        CameraAvailabilityListener.access$notifyCameraInactive(cameraAvailabilityListener2);
                    }
                }
            };
            cameraAvailabilityListener.excludedPackageIds = CollectionsKt.toSet(StringsKt.split$default(string, new String[]{","}, 6));
            VarHandle.storeStoreFence();
            this.mCameraListener = cameraAvailabilityListener;
            arrayList.add(this.mCameraTransitionCallback);
            CameraAvailabilityListener cameraAvailabilityListener2 = this.mCameraListener;
            cameraAvailabilityListener2.cameraManager.registerAvailabilityCallback(cameraAvailabilityListener2.executor, cameraAvailabilityListener2.availabilityCallback);
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass3;
        ((DisplayTrackerImpl) this.mDisplayTracker).addDisplayChangeCallback(anonymousClass3, new HandlerExecutor(this.mHandler));
        updateConfiguration();
        ReadonlyStateFlow readonlyStateFlow = this.mFacePropertyRepository.sensorLocation;
        ScreenDecorations$$ExternalSyntheticLambda7 screenDecorations$$ExternalSyntheticLambda7 = new ScreenDecorations$$ExternalSyntheticLambda7();
        screenDecorations$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(readonlyStateFlow, screenDecorations$$ExternalSyntheticLambda7);
        Trace.endSection();
    }

    public final void updateColorInversion(int i) {
        this.mTintColor = i != 0 ? -1 : DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        if (this.mDebug) {
            int i2 = this.mDebugColor;
            this.mTintColor = i2;
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
            if (debugRoundedCornerDelegate.color != i2) {
                debugRoundedCornerDelegate.color = i2;
                debugRoundedCornerDelegate.paint.setColor(i2);
            }
        }
        updateOverlayProviderViews(new Integer[]{Integer.valueOf(this.mFaceScanningViewId), Integer.valueOf(R.id.display_cutout), Integer.valueOf(R.id.display_cutout_left), Integer.valueOf(R.id.display_cutout_right), Integer.valueOf(R.id.display_cutout_bottom), Integer.valueOf(R.id.rounded_corner_top_left), Integer.valueOf(R.id.rounded_corner_top_right), Integer.valueOf(R.id.rounded_corner_bottom_left), Integer.valueOf(R.id.rounded_corner_bottom_right)});
    }

    public void updateConfiguration() throws Throwable {
        Object obj;
        Preconditions.checkState(this.mHandler.getLooper().getThread() == Thread.currentThread(), "must call on " + this.mHandler.getLooper().getThread() + ", but was " + Thread.currentThread());
        this.mContext.getDisplay().getDisplayInfo(this.mDisplayInfo);
        int i = this.mDisplayInfo.rotation;
        if (this.mRotation != i) {
            PrivacyDotViewControllerImpl privacyDotViewControllerImpl = (PrivacyDotViewControllerImpl) this.mDotViewController;
            synchronized (privacyDotViewControllerImpl.lock) {
                ViewState viewState = privacyDotViewControllerImpl.nextViewState;
                if (i != viewState.rotation) {
                    boolean z = viewState.layoutRtl;
                    privacyDotViewControllerImpl.setCornerVisibilities();
                    View viewSelectDesignatedCorner = privacyDotViewControllerImpl.selectDesignatedCorner(i, z);
                    PrivacyDotCorner privacyDotCornerCornerForView = viewSelectDesignatedCorner != null ? privacyDotViewControllerImpl.cornerForView(viewSelectDesignatedCorner) : null;
                    StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) privacyDotViewControllerImpl.contentInsetsProvider;
                    statusBarContentInsetsProviderImpl.getClass();
                    Resources resourcesForRotation = RotationUtils.getResourcesForRotation(i, statusBarContentInsetsProviderImpl.context);
                    if (resourcesForRotation == null) {
                        resourcesForRotation = statusBarContentInsetsProviderImpl.context.getResources();
                    }
                    int dimensionPixelSize = resourcesForRotation.getDimensionPixelSize(R.dimen.status_bar_padding_top);
                    Object obj2 = privacyDotViewControllerImpl.lock;
                    synchronized (obj2) {
                        try {
                            obj = obj2;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                        }
                        try {
                            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, false, false, null, null, null, null, false, i, dimensionPixelSize, privacyDotCornerCornerForView, viewSelectDesignatedCorner, null, 34815));
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                }
            }
        }
        DisplayInfo displayInfo = this.mDisplayInfo;
        DisplayCutout displayCutout = displayInfo.displayCutout;
        if (!this.mPendingConfigChange && (i != this.mRotation || displaySizeChanged(this.mDisplaySize, displayInfo) || !Objects.equals(displayCutout, this.mDisplayCutout))) {
            this.mRotation = i;
            this.mDisplaySize.x = this.mDisplayInfo.getNaturalWidth();
            this.mDisplaySize.y = this.mDisplayInfo.getNaturalHeight();
            this.mDisplayCutout = displayCutout;
            float physicalPixelDisplaySizeRatio = getPhysicalPixelDisplaySizeRatio();
            RoundedCornerResDelegateImpl roundedCornerResDelegateImpl = this.mRoundedCornerResDelegate;
            if (roundedCornerResDelegateImpl.physicalPixelDisplaySizeRatio != physicalPixelDisplaySizeRatio) {
                roundedCornerResDelegateImpl.physicalPixelDisplaySizeRatio = physicalPixelDisplaySizeRatio;
                roundedCornerResDelegateImpl.reloadMeasures();
            }
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
            if (debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio != physicalPixelDisplaySizeRatio) {
                debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio = physicalPixelDisplaySizeRatio;
                PathDrawable pathDrawable = debugRoundedCornerDelegate.topRoundedDrawable;
                if (pathDrawable != null) {
                    debugRoundedCornerDelegate.topRoundedSize = new Size(pathDrawable.width, pathDrawable.height);
                }
                PathDrawable pathDrawable2 = debugRoundedCornerDelegate.bottomRoundedDrawable;
                if (pathDrawable2 != null) {
                    debugRoundedCornerDelegate.bottomRoundedSize = new Size(pathDrawable2.width, pathDrawable2.height);
                }
                if (debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio != 1.0f) {
                    if (debugRoundedCornerDelegate.topRoundedSize.getWidth() != 0) {
                        debugRoundedCornerDelegate.topRoundedSize = new Size((int) ((debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio * debugRoundedCornerDelegate.topRoundedSize.getWidth()) + 0.5f), (int) ((debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio * debugRoundedCornerDelegate.topRoundedSize.getHeight()) + 0.5f));
                    }
                    if (debugRoundedCornerDelegate.bottomRoundedSize.getWidth() != 0) {
                        debugRoundedCornerDelegate.bottomRoundedSize = new Size((int) ((debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio * debugRoundedCornerDelegate.bottomRoundedSize.getWidth()) + 0.5f), (int) ((debugRoundedCornerDelegate.physicalPixelDisplaySizeRatio * debugRoundedCornerDelegate.bottomRoundedSize.getHeight()) + 0.5f));
                    }
                }
            }
            ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
            if (screenDecorHwcLayer != null) {
                screenDecorHwcLayer.pendingConfigChange = false;
                screenDecorHwcLayer.updateConfiguration(this.mDisplayUniqueId);
                updateHwLayerRoundedCornerExistAndSize();
                updateHwLayerRoundedCornerDrawable();
            }
            updateLayoutParams();
            updateOverlayProviderViews(null);
        }
        FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) getOverlayView(this.mFaceScanningViewId);
        if (faceScanningOverlay != null) {
            faceScanningOverlay.lockscreenAnimationColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, faceScanningOverlay.getContext());
            faceScanningOverlay.onScrimColor = faceScanningOverlay.getContext().getColor(android.R.color.materialColorSecondary);
        }
    }

    public final void updateHwLayerRoundedCornerDrawable() {
        if (this.mScreenDecorHwcLayer == null) {
            return;
        }
        RoundedCornerResDelegateImpl roundedCornerResDelegateImpl = this.mRoundedCornerResDelegate;
        Drawable drawable = roundedCornerResDelegateImpl.topRoundedDrawable;
        Drawable drawable2 = roundedCornerResDelegateImpl.bottomRoundedDrawable;
        if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
            drawable = debugRoundedCornerDelegate.topRoundedDrawable;
            drawable2 = debugRoundedCornerDelegate.bottomRoundedDrawable;
        }
        if (drawable == null && drawable2 == null) {
            return;
        }
        ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
        screenDecorHwcLayer.roundedCornerDrawableTop = drawable;
        screenDecorHwcLayer.roundedCornerDrawableBottom = drawable2;
        if (drawable != null) {
            int i = screenDecorHwcLayer.roundedCornerTopSize;
            drawable.setBounds(0, 0, i, i);
        }
        Drawable drawable3 = screenDecorHwcLayer.roundedCornerDrawableBottom;
        if (drawable3 != null) {
            int i2 = screenDecorHwcLayer.roundedCornerBottomSize;
            drawable3.setBounds(0, 0, i2, i2);
        }
        screenDecorHwcLayer.invalidate();
        screenDecorHwcLayer.invalidate();
    }

    public final void updateHwLayerRoundedCornerExistAndSize() {
        if (this.mScreenDecorHwcLayer == null) {
            return;
        }
        if (this.mDebug && this.mDebugRoundedCornerFactory.getHasProviders()) {
            ScreenDecorHwcLayer screenDecorHwcLayer = this.mScreenDecorHwcLayer;
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = this.mDebugRoundedCornerDelegate;
            screenDecorHwcLayer.updateRoundedCornerExistenceAndSize(debugRoundedCornerDelegate.topRoundedSize.getWidth(), this.mDebugRoundedCornerDelegate.bottomRoundedSize.getWidth(), debugRoundedCornerDelegate.hasTop, debugRoundedCornerDelegate.hasBottom);
            return;
        }
        ScreenDecorHwcLayer screenDecorHwcLayer2 = this.mScreenDecorHwcLayer;
        RoundedCornerResDelegateImpl roundedCornerResDelegateImpl = this.mRoundedCornerResDelegate;
        screenDecorHwcLayer2.updateRoundedCornerExistenceAndSize(roundedCornerResDelegateImpl.topRoundedSize.getWidth(), this.mRoundedCornerResDelegate.bottomRoundedSize.getWidth(), roundedCornerResDelegateImpl.hasTop, roundedCornerResDelegateImpl.hasBottom);
    }

    public final void updateLayoutParams() {
        Trace.beginSection("ScreenDecorations#updateLayoutParams");
        ViewGroup viewGroup = this.mScreenDecorHwcWindow;
        if (viewGroup != null) {
            this.mWindowManager.updateViewLayout(viewGroup, getHwcWindowLayoutParams());
        }
        if (this.mOverlays != null) {
            for (int i = 0; i < 4; i++) {
                OverlayWindow overlayWindow = this.mOverlays[i];
                if (overlayWindow != null) {
                    this.mWindowManager.updateViewLayout(overlayWindow.rootView, getWindowLayoutParams(i));
                }
            }
        }
        Trace.endSection();
    }

    public void updateOverlayProviderViews(Integer[] numArr) {
        OverlayWindow[] overlayWindowArr = this.mOverlays;
        if (overlayWindowArr == null || this.mPendingConfigChange) {
            return;
        }
        this.mProviderRefreshToken++;
        for (OverlayWindow overlayWindow : overlayWindowArr) {
            if (overlayWindow != null) {
                int i = this.mProviderRefreshToken;
                int i2 = this.mRotation;
                int i3 = this.mTintColor;
                String str = this.mDisplayUniqueId;
                if (numArr != null) {
                    for (Integer num : numArr) {
                        Pair pair = (Pair) overlayWindow.viewProviderMap.get(Integer.valueOf(num.intValue()));
                        if (pair != null) {
                            ((DecorProvider) pair.getSecond()).onReloadResAndMeasure((View) pair.getFirst(), i, i2, i3, str);
                        }
                    }
                } else {
                    for (Pair pair2 : overlayWindow.viewProviderMap.values()) {
                        ((DecorProvider) pair2.getSecond()).onReloadResAndMeasure((View) pair2.getFirst(), i, i2, i3, str);
                    }
                }
            }
        }
    }

    public void updateOverlayWindowVisibilityIfViewExists(View view) {
        if (view == null) {
            return;
        }
        ScreenDecorations$$ExternalSyntheticLambda5 screenDecorations$$ExternalSyntheticLambda5 = new ScreenDecorations$$ExternalSyntheticLambda5(0);
        screenDecorations$$ExternalSyntheticLambda5.f$0 = this;
        screenDecorations$$ExternalSyntheticLambda5.f$1 = view;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mExecutor).execute(screenDecorations$$ExternalSyntheticLambda5);
    }
}
