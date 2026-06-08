package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.BoxShadowHelper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowDecoration2 implements AutoCloseable {
    public CaptionController captionController;
    public Context context;
    public Context decorWindowContext;
    public SurfaceControl decorationContainerSurface;
    public Display display;
    public DisplayController displayController;
    public Region exclusionRegion;
    public Handler handler;
    public boolean hasGlobalFocus;
    public boolean isKeyguardVisibleAndOccluded;
    public boolean isStatusBarVisible;
    public Rect lastValidDragArea;
    public CoroutineScope mainScope;
    public WindowDecoration2$onDisplaysChangedListener$1 onDisplaysChangedListener;
    public WindowDecoration2$$ExternalSyntheticLambda0 surfaceControlBuilderSupplier;
    public DefaultWindowDecoration$$ExternalSyntheticLambda0 surfaceControlSupplier;
    public WindowDecoration2$$ExternalSyntheticLambda0 surfaceControlTransactionSupplier;
    public TaskPositioner taskDragResizer;
    public ActivityManager.RunningTaskInfo taskInfo;
    public ShellTaskOrganizer taskOrganizer;
    public SurfaceControl taskSurface;
    public Transitions transitions;
    public WindowDecoration2$$ExternalSyntheticLambda0 windowContainerTransactionSupplier;
    public Configuration windowDecorConfig;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RelayoutParams {
        public boolean applyStartTransactionOnDraw;
        public boolean asyncViewHost;
        public int borderSettingsId;
        public int[] boxShadowSettingsIds;
        public CaptionController.CaptionType captionType;
        public int cornerRadius;
        public int cornerRadiusId;
        public Region displayExclusionRegion;
        public boolean hasGlobalFocus;
        public boolean inSyncWithTransition;
        public int inputFeatures;
        public int insetSourceFlags;
        public boolean isCaptionVisible;
        public boolean isInsetSource;
        public ActivityManager.RunningTaskInfo runningTaskInfo;
        public boolean setTaskVisibilityPositionAndCrop;
        public int shadowRadius;
        public int shadowRadiusId;
        public boolean shouldSetAppBounds;
        public boolean shouldSetBackground;
        public Configuration windowDecorConfig;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RelayoutParams)) {
                return false;
            }
            RelayoutParams relayoutParams = (RelayoutParams) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, relayoutParams.runningTaskInfo) && this.captionType == relayoutParams.captionType && this.inputFeatures == relayoutParams.inputFeatures && this.isInsetSource == relayoutParams.isInsetSource && this.insetSourceFlags == relayoutParams.insetSourceFlags && Intrinsics.areEqual(this.displayExclusionRegion, relayoutParams.displayExclusionRegion) && this.shadowRadius == relayoutParams.shadowRadius && this.cornerRadius == relayoutParams.cornerRadius && this.shadowRadiusId == relayoutParams.shadowRadiusId && this.cornerRadiusId == relayoutParams.cornerRadiusId && this.borderSettingsId == relayoutParams.borderSettingsId && Intrinsics.areEqual(this.boxShadowSettingsIds, relayoutParams.boxShadowSettingsIds) && this.isCaptionVisible == relayoutParams.isCaptionVisible && this.windowDecorConfig.equals((Object) relayoutParams.windowDecorConfig) && this.asyncViewHost == relayoutParams.asyncViewHost && this.applyStartTransactionOnDraw == relayoutParams.applyStartTransactionOnDraw && this.setTaskVisibilityPositionAndCrop == relayoutParams.setTaskVisibilityPositionAndCrop && this.hasGlobalFocus == relayoutParams.hasGlobalFocus && this.shouldSetAppBounds == relayoutParams.shouldSetAppBounds && this.shouldSetBackground == relayoutParams.shouldSetBackground && this.inSyncWithTransition == relayoutParams.inSyncWithTransition;
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.borderSettingsId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.cornerRadiusId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.shadowRadiusId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.cornerRadius, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.shadowRadius, (this.displayExclusionRegion.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.insetSourceFlags, TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.inputFeatures, (this.captionType.hashCode() + (this.runningTaskInfo.hashCode() * 31)) * 31, 31), 31, this.isInsetSource), 31)) * 31, 31), 31), 31), 31), 31);
            int[] iArr = this.boxShadowSettingsIds;
            return Boolean.hashCode(this.inSyncWithTransition) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.windowDecorConfig.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iM + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31, 31, this.isCaptionVisible)) * 31, 31, this.asyncViewHost), 31, this.applyStartTransactionOnDraw), 31, this.setTaskVisibilityPositionAndCrop), 31, this.hasGlobalFocus), 31, this.shouldSetAppBounds), 31, this.shouldSetBackground);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.runningTaskInfo;
            CaptionController.CaptionType captionType = this.captionType;
            int i = this.inputFeatures;
            boolean z = this.isInsetSource;
            int i2 = this.insetSourceFlags;
            Region region = this.displayExclusionRegion;
            int i3 = this.shadowRadius;
            int i4 = this.cornerRadius;
            int i5 = this.shadowRadiusId;
            int i6 = this.cornerRadiusId;
            int i7 = this.borderSettingsId;
            String string = Arrays.toString(this.boxShadowSettingsIds);
            boolean z2 = this.isCaptionVisible;
            Configuration configuration = this.windowDecorConfig;
            boolean z3 = this.asyncViewHost;
            boolean z4 = this.applyStartTransactionOnDraw;
            boolean z5 = this.setTaskVisibilityPositionAndCrop;
            boolean z6 = this.hasGlobalFocus;
            boolean z7 = this.shouldSetAppBounds;
            boolean z8 = this.shouldSetBackground;
            boolean z9 = this.inSyncWithTransition;
            StringBuilder sb = new StringBuilder("RelayoutParams(runningTaskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", captionType=");
            sb.append(captionType);
            sb.append(", inputFeatures=");
            sb.append(i);
            sb.append(", isInsetSource=");
            sb.append(z);
            sb.append(", insetSourceFlags=");
            sb.append(i2);
            sb.append(", displayExclusionRegion=");
            sb.append(region);
            sb.append(", shadowRadius=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, i3, ", cornerRadius=", i4, ", shadowRadiusId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, i5, ", cornerRadiusId=", i6, ", borderSettingsId=");
            sb.append(i7);
            sb.append(", boxShadowSettingsIds=");
            sb.append(string);
            sb.append(", isCaptionVisible=");
            sb.append(z2);
            sb.append(", windowDecorConfig=");
            sb.append(configuration);
            sb.append(", asyncViewHost=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", applyStartTransactionOnDraw=", ", setTaskVisibilityPositionAndCrop=", sb, z3, z4);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", hasGlobalFocus=", ", shouldSetAppBounds=", sb, z5, z6);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", shouldSetBackground=", ", inSyncWithTransition=", sb, z7, z8);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z9, ")");
        }
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "WindowDecoration2", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "WindowDecoration2#close");
        }
        try {
            this.displayController.removeDisplayWindowListener(this.onDisplaysChangedListener);
            TaskPositioner taskPositioner = this.taskDragResizer;
            if (taskPositioner != null) {
                taskPositioner.close();
            }
            getClass();
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            releaseViews(windowContainerTransaction);
            if (!windowContainerTransaction.isEmpty()) {
                if (DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue()) {
                    BuildersKt.launch$default(this.mainScope, null, null, new WindowDecoration2$close$1$1(this, windowContainerTransaction, null), 3);
                } else {
                    this.taskOrganizer.applyTransaction(windowContainerTransaction);
                }
            }
            this.taskSurface.release();
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public abstract CaptionController createCaptionController(CaptionController.CaptionType captionType);

    public final CaptionController getOrCreateCaptionController(CaptionController.CaptionType captionType) {
        CaptionController captionController = this.captionController;
        if (captionController == null) {
            this.captionController = createCaptionController(captionType);
        } else if (captionController.getCaptionType() != captionType) {
            getClass();
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            CaptionController captionController2 = this.captionController;
            if (captionController2 != null) {
                captionController2.close(windowContainerTransaction, transaction);
            }
            this.captionController = null;
            transaction.apply();
            if (!windowContainerTransaction.isEmpty()) {
                if (DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue()) {
                    BuildersKt.launch$default(this.mainScope, null, null, new WindowDecoration2$releaseCaptionController$1(this, windowContainerTransaction, null), 3);
                } else {
                    this.taskOrganizer.applyTransaction(windowContainerTransaction);
                }
            }
            this.captionController = createCaptionController(captionType);
        }
        return this.captionController;
    }

    public final void relayout(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction, SurfaceControl surfaceControl) {
        BorderSettings borderSettings;
        BoxShadowSettings boxShadowSettings;
        int dimensionPixelSize;
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "WindowDecoration2#relayout");
        }
        try {
            logD("relayout(task=%d) startT=%d finishT=%d", Integer.valueOf(this.taskInfo.taskId), Long.valueOf(transaction.getId()), Long.valueOf(transaction2.getId()));
            this.taskInfo = relayoutParams.runningTaskInfo;
            this.hasGlobalFocus = relayoutParams.hasGlobalFocus;
            this.exclusionRegion.set(relayoutParams.displayExclusionRegion);
            if (this.decorationContainerSurface != null && surfaceControl != null && !surfaceControl.isSameSurface(this.taskSurface)) {
                SurfaceControl surfaceControl2 = this.decorationContainerSurface;
                if (surfaceControl2 == null) {
                    throw new IllegalStateException("expected non-null decoration container surface");
                }
                this.taskSurface.release();
                getClass();
                SurfaceControl surfaceControl3 = new SurfaceControl();
                surfaceControl3.copyFrom(surfaceControl, "WindowDecoration2");
                this.taskSurface = surfaceControl3;
                transaction.reparent(surfaceControl2, surfaceControl3);
            }
            if (!this.taskInfo.isVisible) {
                releaseViews(windowContainerTransaction);
                if (relayoutParams.setTaskVisibilityPositionAndCrop) {
                    transaction2.hide(this.taskSurface);
                }
                CaptionController captionController = this.captionController;
                this.lastValidDragArea = captionController != null ? captionController.calculateValidDragArea() : null;
                logD("relayout(task=%d) invisible task, skipping", Integer.valueOf(this.taskInfo.taskId));
                if (zIsTagEnabled) {
                    return;
                } else {
                    return;
                }
            }
            releaseViewsIfNeeded(relayoutParams, windowContainerTransaction);
            if (this.display == null) {
                logD("relayout(task=%d) null display, skipping", Integer.valueOf(this.taskInfo.taskId));
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                    return;
                }
                return;
            }
            Rect bounds = this.taskInfo.getConfiguration().windowConfiguration.getBounds();
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            int i = relayoutParams.borderSettingsId;
            if (i != 0) {
                Context context = this.decorWindowContext;
                if (context == null) {
                    context = null;
                }
                borderSettings = BoxShadowHelper.getBorderSettings(i, context);
            } else {
                borderSettings = null;
            }
            int[] iArr = relayoutParams.boxShadowSettingsIds;
            if (iArr != null) {
                Context context2 = this.decorWindowContext;
                if (context2 == null) {
                    context2 = null;
                }
                boxShadowSettings = BoxShadowHelper.getBoxShadowSettings(context2, iArr);
            } else {
                boxShadowSettings = null;
            }
            DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX;
            int dimensionPixelSize2 = -1;
            if (desktopExperienceFlags.isTrue()) {
                Resources resources = this.context.getResources();
                int i2 = relayoutParams.cornerRadiusId;
                dimensionPixelSize = i2 == 0 ? -1 : resources.getDimensionPixelSize(i2);
            }
            if (desktopExperienceFlags.isTrue()) {
                Resources resources2 = this.context.getResources();
                int i3 = relayoutParams.shadowRadiusId;
                if (i3 != 0) {
                    dimensionPixelSize2 = resources2.getDimensionPixelSize(i3);
                }
            }
            int i4 = dimensionPixelSize2;
            zIsTagEnabled = Trace.isTagEnabled(32L);
            if (zIsTagEnabled) {
                Trace.traceBegin(32L, "WindowDecoration2#relayout-updateSurfacesAndInsets");
            }
            try {
                updateDecorationContainerSurface(transaction, iWidth, iHeight);
                updateTaskSurface(relayoutParams, transaction, transaction2, iWidth, iHeight, borderSettings, boxShadowSettings, i4, dimensionPixelSize);
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
                CaptionController orCreateCaptionController = getOrCreateCaptionController(relayoutParams.captionType);
                if (orCreateCaptionController == null) {
                    logD("relayout(task=%d) null caption controller, skipping", Integer.valueOf(this.taskInfo.taskId));
                    if (zIsTagEnabled) {
                        Trace.traceEnd(32L);
                        return;
                    }
                    return;
                }
                SurfaceControl surfaceControl4 = this.decorationContainerSurface;
                if (surfaceControl4 == null) {
                    throw new IllegalStateException("expected non-null decoration container surface control");
                }
                Display display = this.display;
                if (display == null) {
                    throw new IllegalStateException("expected non-null display");
                }
                Context context3 = this.decorWindowContext;
                if (context3 == null) {
                    context3 = null;
                }
                orCreateCaptionController.relayout(relayoutParams, surfaceControl4, display, context3, transaction, transaction2, windowContainerTransaction);
                CaptionController captionController2 = this.captionController;
                this.lastValidDragArea = captionController2 != null ? captionController2.calculateValidDragArea() : null;
                bounds.width();
                bounds.height();
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public final void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        boolean z;
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "WindowDecoration2#releaseViews");
        }
        try {
            getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.decorationContainerSurface;
            boolean z2 = true;
            if (surfaceControl != null) {
                transaction.remove(surfaceControl);
                this.decorationContainerSurface = null;
                z = true;
            } else {
                z = false;
            }
            CaptionController captionController = this.captionController;
            if (captionController == null || !captionController.close(windowContainerTransaction, transaction)) {
                z2 = false;
            }
            this.captionController = null;
            if (z | z2) {
                transaction.apply();
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public final void releaseViewsIfNeeded(RelayoutParams relayoutParams, WindowContainerTransaction windowContainerTransaction) {
        Display display;
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "WindowDecoration2#relayout-releaseViewsIfNeeded");
        }
        try {
            Configuration configuration = this.windowDecorConfig;
            boolean z = configuration != null;
            if (configuration == null) {
                configuration = this.taskInfo.configuration;
            }
            Configuration configuration2 = relayoutParams.windowDecorConfig;
            boolean z2 = configuration.fontScale == this.taskInfo.configuration.fontScale;
            boolean zAreEqual = Intrinsics.areEqual(configuration.getLocales(), this.taskInfo.configuration.getLocales());
            boolean z3 = configuration.densityDpi != configuration2.densityDpi;
            int i = configuration.uiMode & 48;
            int i2 = configuration2.uiMode & 48;
            int iDiff = configuration2.diff(configuration);
            boolean z4 = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
            this.windowDecorConfig = configuration2;
            if (z3 || (display = this.display) == null || display.getDisplayId() != this.taskInfo.displayId || i != i2 || !z || !z2 || !zAreEqual || z4) {
                releaseViews(windowContainerTransaction);
                Display display2 = this.displayController.mDisplayManager.getDisplay(this.taskInfo.displayId);
                this.display = display2;
                if (display2 == null) {
                    Handler handler = this.handler;
                    WindowDecoration2$obtainDisplayOrRegisterListener$1 windowDecoration2$obtainDisplayOrRegisterListener$1 = new WindowDecoration2$obtainDisplayOrRegisterListener$1();
                    windowDecoration2$obtainDisplayOrRegisterListener$1.this$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(windowDecoration2$obtainDisplayOrRegisterListener$1);
                    if (zIsTagEnabled) {
                        Trace.traceEnd(32L);
                        return;
                    }
                    return;
                }
                Context contextCreateConfigurationContext = this.context.createConfigurationContext(configuration2);
                this.decorWindowContext = contextCreateConfigurationContext;
                if (contextCreateConfigurationContext == null) {
                    contextCreateConfigurationContext = null;
                }
                contextCreateConfigurationContext.setTheme(this.context.getThemeResId());
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public final void updateDecorationContainerSurface(SurfaceControl.Transaction transaction, int i, int i2) {
        if (this.decorationContainerSurface == null) {
            getClass();
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("Decor container of Task=" + this.taskInfo.taskId).setContainerLayer().setParent(this.taskSurface).setCallsite("WindowDecoration2.updateDecorationContainerSurface").build();
            transaction.setTrustedOverlay(surfaceControlBuild, true).setLayer(surfaceControlBuild, 30000);
            this.decorationContainerSurface = surfaceControlBuild;
        }
        SurfaceControl surfaceControl = this.decorationContainerSurface;
        if (surfaceControl == null) {
            throw new IllegalStateException("expected non-null decoration container surface");
        }
        transaction.setWindowCrop(surfaceControl, i, i2).show(surfaceControl);
    }

    public final void updateTaskSurface(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i, int i2, BorderSettings borderSettings, BoxShadowSettings boxShadowSettings, int i3, int i4) {
        boolean z = relayoutParams.setTaskVisibilityPositionAndCrop;
        int i5 = relayoutParams.shadowRadius;
        if (z) {
            Point point = this.taskInfo.positionInParent;
            transaction.setWindowCrop(this.taskSurface, i, i2);
            transaction2.setWindowCrop(this.taskSurface, i, i2).setPosition(this.taskSurface, point.x, point.y);
        }
        if (z) {
            transaction.show(this.taskSurface);
        }
        if (relayoutParams.shouldSetBackground) {
            transaction.setColor(this.taskSurface, new float[]{Color.red(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) / 255.0f, Color.green(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) / 255.0f, Color.blue(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) / 255.0f});
        } else {
            transaction.unsetColor(this.taskSurface);
        }
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX;
        if ((desktopExperienceFlags.isTrue() || DesktopExperienceFlags.ENABLE_FREEFORM_BOX_SHADOWS.isTrue()) && !relayoutParams.inSyncWithTransition) {
            return;
        }
        if (borderSettings != null && borderSettings.strokeWidth > 0.0f) {
            transaction.setBorderSettings(this.taskSurface, borderSettings);
            transaction2.setBorderSettings(this.taskSurface, borderSettings);
        }
        if (boxShadowSettings != null && boxShadowSettings.boxShadows.length != 0) {
            transaction.setBoxShadowSettings(this.taskSurface, boxShadowSettings);
            transaction2.setBoxShadowSettings(this.taskSurface, boxShadowSettings);
        }
        if (desktopExperienceFlags.isTrue()) {
            if (i3 != -1) {
                float f = i3;
                transaction.setShadowRadius(this.taskSurface, f);
                transaction2.setShadowRadius(this.taskSurface, f);
            }
            if (i4 != -1) {
                float f2 = i4;
                transaction.setCornerRadius(this.taskSurface, f2);
                transaction2.setCornerRadius(this.taskSurface, f2);
                return;
            }
            return;
        }
        int i6 = relayoutParams.cornerRadius;
        if (i5 != -1) {
            float f3 = i5;
            transaction.setShadowRadius(this.taskSurface, f3);
            transaction2.setShadowRadius(this.taskSurface, f3);
        }
        if (i6 != -1) {
            float f4 = i6;
            transaction.setCornerRadius(this.taskSurface, f4);
            transaction2.setCornerRadius(this.taskSurface, f4);
        }
    }
}
