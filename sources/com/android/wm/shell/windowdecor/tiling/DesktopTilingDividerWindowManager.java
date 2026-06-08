package com.android.wm.shell.windowdecor.tiling;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Size;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTilingDividerWindowManager extends WindowlessWindowManager implements View.OnLayoutChangeListener {
    public static final long LONG_CUJ_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(10);
    public static final String TAG = "DesktopTilingDividerWindowManager";
    public Context displayContext;
    public Rect dividerBounds;
    public boolean dividerShown;
    public Size handleRegionSize;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isDarkMode;
    public SurfaceControl leash;
    public int maxRoundedCornerRadius;
    public ValueAnimator runningAnimator;
    public boolean setTouchRegion;
    public TilingDividerView tilingDividerView;
    public Supplier transactionSupplier;
    public DesktopTilingWindowDecoration transitionHandler;
    public SurfaceControlViewHost viewHost;
    public String windowName;

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.setTouchRegion) {
            updateTouchRegion();
            this.setTouchRegion = false;
        }
    }

    public final void release() {
        ValueAnimator valueAnimator = this.runningAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.runningAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.runningAnimator = null;
        this.tilingDividerView = null;
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        (surfaceControlViewHost != null ? surfaceControlViewHost : null).release();
        ((SurfaceControl.Transaction) this.transactionSupplier.get()).hide(this.leash).remove(this.leash).apply();
    }

    public final void setSlippery(boolean z) {
        TilingDividerView tilingDividerView = this.tilingDividerView;
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) (tilingDividerView != null ? tilingDividerView.getLayoutParams() : null);
        int i = layoutParams.flags;
        if (((i & 536870912) != 0) == z) {
            return;
        }
        if (z) {
            layoutParams.flags = i | 536870912;
        } else {
            layoutParams.flags = (-536870913) & i;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        (surfaceControlViewHost != null ? surfaceControlViewHost : null).relayout(layoutParams);
    }

    public final void showDividerBar(boolean z) {
        if (this.dividerShown || this.runningAnimator != null) {
            return;
        }
        logD("Showing tiling divider bar.", new Object[0]);
        final SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.transactionSupplier.get();
        long j = z ? 900L : 300L;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        DesktopTilingDividerWindowManager$showDividerBar$1$1 desktopTilingDividerWindowManager$showDividerBar$1$1 = new DesktopTilingDividerWindowManager$showDividerBar$1$1(0);
        desktopTilingDividerWindowManager$showDividerBar$1$1.$dividerAnimatorT = transaction;
        desktopTilingDividerWindowManager$showDividerBar$1$1.this$0 = this;
        desktopTilingDividerWindowManager$showDividerBar$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(desktopTilingDividerWindowManager$showDividerBar$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$showDividerBar$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                transaction.setAlpha(this.leash, 1.0f).apply();
                this.runningAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                transaction.setAlpha(this.leash, 0.0f).show(this.leash).apply();
            }
        });
        this.runningAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        this.dividerShown = true;
    }

    public final void updateTouchRegion() {
        int i = (-this.handleRegionSize.getWidth()) / 2;
        Rect rect = new Rect(i, 0, this.handleRegionSize.getWidth() + i, this.handleRegionSize.getHeight());
        Rect rect2 = this.dividerBounds;
        float f = this.maxRoundedCornerRadius;
        Path path = new Path();
        path.setFillType(Path.FillType.WINDING);
        float fWidth = (rect2.width() / 2.0f) + f;
        float fWidth2 = fWidth - (rect.width() / 2.0f);
        float fWidth3 = fWidth2 + rect.width();
        float fWidth4 = fWidth - (rect2.width() / 2.0f);
        float fWidth5 = fWidth4 + rect2.width();
        float fHeight = (rect2.height() / 2.0f) - (rect.height() / 2.0f);
        float fHeight2 = rect2.height() - f;
        Path.Direction direction = Path.Direction.CCW;
        path.addRect(fWidth2, fHeight, fWidth3, fHeight + rect.height(), direction);
        path.addRect(fWidth4, f, fWidth5, fHeight2, direction);
        Rect rect3 = new Rect((int) fWidth2, (int) f, (int) fWidth3, (int) fHeight2);
        Region region = new Region();
        region.setPath(path, new Region(rect3));
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost == null) {
            surfaceControlViewHost = null;
        }
        setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), region);
    }
}
