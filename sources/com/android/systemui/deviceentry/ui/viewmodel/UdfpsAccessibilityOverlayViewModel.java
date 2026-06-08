package com.android.systemui.deviceentry.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.wm.shell.R;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class UdfpsAccessibilityOverlayViewModel extends ViewModel {
    public final Context applicationContext;
    public final ReadonlyStateFlow isListeningForUdfps;
    public final ReadonlyStateFlow udfpsOverlayParams;
    public final UdfpsUtils udfpsUtils;
    public final ChannelFlowTransformLatest visible;

    public UdfpsAccessibilityOverlayViewModel(Context context, UdfpsOverlayInteractor udfpsOverlayInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor) {
        this.applicationContext = context;
        this.udfpsUtils = udfpsUtils;
        this.isListeningForUdfps = FlowKt.stateIn(deviceEntryUdfpsInteractor.isListeningForUdfps, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.Eagerly, Boolean.FALSE);
        this.visible = FlowKt.transformLatest(accessibilityInteractor.isTouchExplorationEnabled, new UdfpsAccessibilityOverlayViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.udfpsOverlayParams = udfpsOverlayInteractor.udfpsOverlayParams;
    }

    public CharSequence getUdfpsDirectionalFeedbackOnHoverEnterOrMove(MotionEvent motionEvent, boolean z) {
        return getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent);
    }

    public ReadonlyStateFlow isListeningForUdfps() {
        return this.isListeningForUdfps;
    }

    public abstract Flow isVisibleWhenTouchExplorationEnabled();

    public final CharSequence getUdfpsDirectionalFeedbackOnHoverEnterOrMove(MotionEvent motionEvent) {
        if (!((Boolean) isListeningForUdfps().$$delegate_0.getValue()).booleanValue()) {
            return null;
        }
        UdfpsOverlayParams udfpsOverlayParams = (UdfpsOverlayParams) this.udfpsOverlayParams.$$delegate_0.getValue();
        int pointerId = motionEvent.getPointerId(0);
        this.udfpsUtils.getClass();
        Point point = new Point((int) motionEvent.getRawX(pointerId), (int) motionEvent.getRawY(pointerId));
        float f = udfpsOverlayParams.scaleFactor;
        point.x = (int) (point.x / f);
        point.y = (int) (point.y / f);
        int pointerId2 = motionEvent.getPointerId(0);
        Point point2 = new Point((int) motionEvent.getRawX(pointerId2), (int) motionEvent.getRawY(pointerId2));
        if (udfpsOverlayParams.sensorBounds.contains(point2.x, point2.y)) {
            return null;
        }
        Context context = this.applicationContext;
        int i = point.x;
        int i2 = point.y;
        Resources resources = context.getResources();
        String[] strArr = {resources.getString(R.string.udfps_accessibility_touch_hints_left), resources.getString(R.string.udfps_accessibility_touch_hints_down), resources.getString(R.string.udfps_accessibility_touch_hints_right), resources.getString(R.string.udfps_accessibility_touch_hints_up)};
        float f2 = udfpsOverlayParams.scaleFactor;
        double dAtan2 = Math.atan2((udfpsOverlayParams.sensorBounds.centerY() / f2) - i2, i - (udfpsOverlayParams.sensorBounds.centerX() / f2));
        if (dAtan2 < 0.0d) {
            dAtan2 += 6.283185307179586d;
        }
        double d = 360.0d / ((double) 4);
        return strArr[((int) ((((d / 2.0d) + Math.toDegrees(dAtan2)) % 360.0d) / d)) % 4];
    }
}
