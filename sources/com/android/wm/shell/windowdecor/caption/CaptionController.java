package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.os.Binder;
import android.os.Trace;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import android.window.WindowContainerTransaction;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.ManageWindowsMenuController;
import com.android.wm.shell.windowdecor.MaximizeMenuController;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.WindowDecorationInsets;
import com.android.wm.shell.windowdecor.common.CaptionRegionHelper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.HexExtensionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaptionController {
    public WindowDecorationInsets captionInsets;
    public CaptionRelayoutResult captionLayoutResult;
    public WindowDecorViewHost captionViewHost;
    public boolean hasGlobalFocus;
    public final Binder insetsOwner = new Binder();
    public boolean isCaptionVisible;
    public boolean isRecentsTransitionRunning;
    public ActivityManager.RunningTaskInfo taskInfo;
    public final WindowDecorViewHostSupplier windowDecorViewHostSupplier;
    public WindowDecorationInsets windowDecorationInsets;
    public WindowDecorationViewHolder windowDecorationViewHolder;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CaptionRelayoutResult {
        public int captionHeight;
        public int captionTopPadding;
        public int captionWidth;
        public int captionX;
        public Region customizableCaptionRegion;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CaptionRelayoutResult)) {
                return false;
            }
            CaptionRelayoutResult captionRelayoutResult = (CaptionRelayoutResult) obj;
            return this.captionHeight == captionRelayoutResult.captionHeight && this.captionWidth == captionRelayoutResult.captionWidth && this.captionX == captionRelayoutResult.captionX && this.captionTopPadding == captionRelayoutResult.captionTopPadding && Intrinsics.areEqual(this.customizableCaptionRegion, captionRelayoutResult.customizableCaptionRegion);
        }

        public final int hashCode() {
            return this.customizableCaptionRegion.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.captionTopPadding, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.captionX, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.captionWidth, Integer.hashCode(this.captionHeight) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            int i = this.captionHeight;
            int i2 = this.captionWidth;
            int i3 = this.captionX;
            int i4 = this.captionTopPadding;
            Region region = this.customizableCaptionRegion;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "CaptionRelayoutResult(captionHeight=", ", captionWidth=", ", captionX=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", captionY=0, captionTopPadding=", i4, ", customizableCaptionRegion=");
            sbM.append(region);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CaptionType {
        public static final /* synthetic */ CaptionType[] $VALUES;
        public static final CaptionType APP_HANDLE;
        public static final CaptionType APP_HEADER;
        public static final CaptionType NO_CAPTION;

        static {
            CaptionType captionType = new CaptionType("APP_HANDLE", 0);
            APP_HANDLE = captionType;
            CaptionType captionType2 = new CaptionType("APP_HEADER", 1);
            APP_HEADER = captionType2;
            CaptionType captionType3 = new CaptionType("NO_CAPTION", 2);
            NO_CAPTION = captionType3;
            CaptionType[] captionTypeArr = {captionType, captionType2, captionType3};
            $VALUES = captionTypeArr;
            EnumEntriesKt.enumEntries(captionTypeArr);
        }

        public static CaptionType valueOf(String str) {
            return (CaptionType) Enum.valueOf(CaptionType.class, str);
        }

        public static CaptionType[] values() {
            return (CaptionType[]) $VALUES.clone();
        }
    }

    public CaptionController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier windowDecorViewHostSupplier) {
        this.taskInfo = runningTaskInfo;
        this.windowDecorViewHostSupplier = windowDecorViewHostSupplier;
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "CaptionController", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static String toReadableString(Region region) {
        RegionIterator regionIterator = new RegionIterator(region);
        Rect rect = new Rect();
        StringBuilder sb = new StringBuilder("Region[");
        boolean z = true;
        while (regionIterator.next(rect)) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(rect.toShortString());
            z = false;
        }
        sb.append("]");
        return sb.toString();
    }

    public Rect calculateValidDragArea() {
        return null;
    }

    public boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "CaptionController#releaseViews");
        }
        try {
            WindowDecorationInsets windowDecorationInsets = this.captionInsets;
            if (windowDecorationInsets != null) {
                windowDecorationInsets.remove(windowContainerTransaction);
            }
            this.captionInsets = null;
            this.windowDecorationViewHolder = null;
            WindowDecorViewHost windowDecorViewHost = this.captionViewHost;
            if (windowDecorViewHost == null) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
                return false;
            }
            this.windowDecorViewHostSupplier.release(windowDecorViewHost, transaction);
            this.captionViewHost = null;
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            return true;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public abstract WindowDecorationViewHolder createCaptionView();

    public abstract int getCaptionHeight();

    public int getCaptionTopPadding() {
        return 0;
    }

    public abstract CaptionType getCaptionType();

    public abstract int getCaptionWidth();

    public abstract HandleMenuController getHandleMenuController();

    public abstract ManageWindowsMenuController getManageWindowsMenuController();

    public MaximizeMenuController getMaximizeMenuController() {
        return null;
    }

    public abstract List getOccludingElements();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: all -> 0x003e, PHI: r2
  0x0057: PHI (r2v27 com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost) = 
  (r2v11 com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost)
  (r2v9 com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost)
 binds: [B:26:0x006f, B:22:0x0055] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003e, blocks: (B:5:0x0013, B:9:0x0031, B:11:0x0038, B:17:0x0044, B:19:0x004e, B:23:0x0057, B:28:0x0072, B:30:0x00a6, B:32:0x00d4, B:34:0x0104, B:37:0x010d, B:31:0x00af, B:8:0x0021), top: B:71:0x0013 }] */
    /* JADX WARN: Type inference failed for: r31v0, types: [android.view.SurfaceControl$Transaction] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.android.wm.shell.windowdecor.caption.CaptionController.CaptionRelayoutResult relayout(com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams r26, android.view.SurfaceControl r27, android.view.Display r28, android.content.Context r29, android.view.SurfaceControl.Transaction r30, android.view.SurfaceControl.Transaction r31, android.window.WindowContainerTransaction r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.caption.CaptionController.relayout(com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams, android.view.SurfaceControl, android.view.Display, android.content.Context, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.window.WindowContainerTransaction):com.android.wm.shell.windowdecor.caption.CaptionController$CaptionRelayoutResult");
    }

    public final void updateCaptionInsets(WindowDecoration2.RelayoutParams relayoutParams, List list, Context context, WindowContainerTransaction windowContainerTransaction, int i, Rect rect, Rect rect2) {
        if (!this.isCaptionVisible || !relayoutParams.isInsetSource) {
            WindowDecorationInsets windowDecorationInsets = this.captionInsets;
            if (windowDecorationInsets != null) {
                windowDecorationInsets.remove(windowContainerTransaction);
            }
            this.captionInsets = null;
        }
        Rect rect3 = new Rect(rect);
        rect3.bottom = rect3.top + i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CaptionRegionHelper.calculateBoundingRectLocal((OccludingElement) it.next(), rect2, context));
        }
        WindowDecorationInsets windowDecorationInsets2 = new WindowDecorationInsets(this.taskInfo.token, this.insetsOwner, rect3, rect, arrayList, relayoutParams.insetSourceFlags, relayoutParams.isInsetSource, relayoutParams.shouldSetAppBounds);
        if (windowDecorationInsets2.equals(this.captionInsets)) {
            return;
        }
        this.captionInsets = windowDecorationInsets2;
        windowDecorationInsets2.update(windowContainerTransaction);
    }

    public final void updateViewHierarchy(WindowDecoration2.RelayoutParams relayoutParams, WindowDecorViewHost windowDecorViewHost, View view, int i, int i2, SurfaceControl.Transaction transaction, Region region) {
        Region region2;
        WindowManager.LayoutParams layoutParams;
        WindowDecorViewHost windowDecorViewHost2;
        SurfaceControl.Transaction transaction2;
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "CaptionController#updateViewHierarchy");
        }
        try {
            int i3 = this.taskInfo.taskId;
            logD("updateViewHierarchy of taskId=%d size=%dx%d touchableRegion=%s view=%s viewParent=%s viewHost=%s", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), region, HexExtensionsKt.toHexString$default(System.identityHashCode(view)), HexExtensionsKt.toHexString$default(System.identityHashCode(view.getParent())), windowDecorViewHost);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, i2, 2, 8, -2);
            layoutParams2.setTitle("Caption of Task=" + i3);
            layoutParams2.setTrustedOverlay();
            int i4 = relayoutParams.inputFeatures;
            boolean z = relayoutParams.applyStartTransactionOnDraw;
            layoutParams2.inputFeatures = i4;
            if (!relayoutParams.asyncViewHost) {
                Configuration configuration = this.taskInfo.configuration;
                if (z) {
                    region2 = region;
                    layoutParams = layoutParams2;
                    windowDecorViewHost2 = windowDecorViewHost;
                    transaction2 = transaction;
                } else {
                    region2 = region;
                    layoutParams = layoutParams2;
                    windowDecorViewHost2 = windowDecorViewHost;
                    transaction2 = null;
                }
                windowDecorViewHost2.updateView(view, layoutParams, configuration, region2, transaction2);
            } else {
                if (z) {
                    throw new IllegalArgumentException("Cannot use sync draw tx with async relayout");
                }
                windowDecorViewHost.updateViewAsync(view, layoutParams2, this.taskInfo.configuration, region);
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } finally {
        }
    }

    public void onAnimatingTaskRepositioningOrResize(boolean z) {
    }
}
