package com.android.systemui.decor;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.FaceScanningOverlay;
import com.android.systemui.RegionInterceptingFrameLayout;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceScanningOverlayProviderImpl extends BoundDecorProvider {
    public int alignedBound;
    public AuthController authController;
    public FacePropertyRepositoryImpl facePropertyRepository;
    public KeyguardInteractor keyguardInteractor;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public ScreenDecorationsLogger logger;
    public ShadeInteractor shadeInteractor;
    public StatusBarStateController statusBarStateController;
    public int viewId;

    @Override // com.android.systemui.decor.BoundDecorProvider
    public final int getAlignedBound() {
        return this.alignedBound;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final int getViewId() {
        return this.viewId;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final View inflateView(Context context, RegionInterceptingFrameLayout regionInterceptingFrameLayout, int i, int i2) {
        int i3 = this.alignedBound;
        StatusBarStateController statusBarStateController = this.statusBarStateController;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        ShadeInteractor shadeInteractor = this.shadeInteractor;
        ScreenDecorationsLogger screenDecorationsLogger = this.logger;
        AuthController authController = this.authController;
        FaceScanningOverlay faceScanningOverlay = new FaceScanningOverlay(i3, context);
        faceScanningOverlay.statusBarStateController = statusBarStateController;
        faceScanningOverlay.keyguardUpdateMonitor = keyguardUpdateMonitor;
        faceScanningOverlay.keyguardInteractor = keyguardInteractor;
        faceScanningOverlay.shadeInteractor = shadeInteractor;
        faceScanningOverlay.logger = screenDecorationsLogger;
        faceScanningOverlay.authController = authController;
        faceScanningOverlay.rimPaint = new Paint();
        faceScanningOverlay.rimRect = new RectF();
        faceScanningOverlay.cameraProtectionColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        faceScanningOverlay.lockscreenAnimationColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, faceScanningOverlay.getContext());
        faceScanningOverlay.onScrimColor = faceScanningOverlay.getContext().getColor(android.R.color.materialColorSecondary);
        faceScanningOverlay.setVisibility(4);
        VarHandle.storeStoreFence();
        faceScanningOverlay.setId(this.viewId);
        faceScanningOverlay.setColor$1(i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        updateLayoutParams(layoutParams, i);
        regionInterceptingFrameLayout.addView(faceScanningOverlay, layoutParams);
        return faceScanningOverlay;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public final void onReloadResAndMeasure(View view, int i, int i2, int i3, String str) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        updateLayoutParams(layoutParams, i2);
        view.setLayoutParams(layoutParams);
        FaceScanningOverlay faceScanningOverlay = view instanceof FaceScanningOverlay ? (FaceScanningOverlay) view : null;
        if (faceScanningOverlay != null) {
            faceScanningOverlay.setColor$1(i3);
            faceScanningOverlay.updateConfiguration(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateLayoutParams(android.widget.FrameLayout.LayoutParams r8, int r9) {
        /*
            r7 = this;
            r0 = -1
            r8.width = r0
            r8.height = r0
            com.android.systemui.log.ScreenDecorationsLogger r1 = r7.logger
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r7 = r7.facePropertyRepository
            kotlinx.coroutines.flow.ReadonlyStateFlow r2 = r7.sensorLocation
            kotlinx.coroutines.flow.StateFlow r2 = r2.$$delegate_0
            java.lang.Object r2 = r2.getValue()
            android.graphics.Point r2 = (android.graphics.Point) r2
            com.android.systemui.log.LogBuffer r1 = r1.logBuffer
            com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.log.ScreenDecorationsLogger$$ExternalSyntheticLambda0 r4 = new com.android.systemui.log.ScreenDecorationsLogger$$ExternalSyntheticLambda0
            r5 = 5
            r4.<init>(r5)
            r5 = 0
            java.lang.String r6 = "ScreenDecorationsLog"
            com.android.systemui.log.core.LogMessage r3 = r1.obtain(r6, r3, r4, r5)
            r4 = 2
            if (r2 == 0) goto L2b
            int r5 = r2.y
            int r5 = r5 * r4
            goto L2c
        L2b:
            r5 = 0
        L2c:
            r6 = r3
            com.android.systemui.log.LogMessageImpl r6 = (com.android.systemui.log.LogMessageImpl) r6
            r6.int1 = r5
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r6.str1 = r2
            r1.commit(r3)
            kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r7.sensorLocation
            kotlinx.coroutines.flow.StateFlow r7 = r7.$$delegate_0
            java.lang.Object r7 = r7.getValue()
            android.graphics.Point r7 = (android.graphics.Point) r7
            r1 = 3
            r2 = 1
            if (r7 == 0) goto L59
            int r7 = r7.y
            int r7 = r7 * r4
            if (r9 == 0) goto L57
            if (r9 == r2) goto L54
            if (r9 == r4) goto L57
            if (r9 == r1) goto L54
            goto L59
        L54:
            r8.width = r7
            goto L59
        L57:
            r8.height = r7
        L59:
            if (r9 == 0) goto L6e
            if (r9 == r2) goto L6a
            if (r9 == r4) goto L66
            if (r9 == r1) goto L62
            goto L71
        L62:
            r0 = 8388613(0x800005, float:1.175495E-38)
            goto L71
        L66:
            r0 = 8388693(0x800055, float:1.1755063E-38)
            goto L71
        L6a:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            goto L71
        L6e:
            r0 = 8388659(0x800033, float:1.1755015E-38)
        L71:
            r8.gravity = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.decor.FaceScanningOverlayProviderImpl.updateLayoutParams(android.widget.FrameLayout$LayoutParams, int):void");
    }
}
