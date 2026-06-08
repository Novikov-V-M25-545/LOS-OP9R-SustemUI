package com.android.systemui.keyguard.ui.binder;

import android.graphics.PointF;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSettingsButtonOnTouchListener implements View.OnTouchListener {
    public PointF downPositionDisplayCoords;
    public KeyguardSettingsMenuViewModel viewModel;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            view.setPressed(true);
            this.downPositionDisplayCoords.set(motionEvent.getRawX(), motionEvent.getRawY());
            KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor = this.viewModel.interactor;
            Job job = keyguardTouchHandlingInteractor.delayedHideMenuJob;
            if (job != null) {
                job.cancel(null);
            }
            keyguardTouchHandlingInteractor.delayedHideMenuJob = null;
            return true;
        }
        if (actionMasked == 1) {
            view.setPressed(false);
            PointF pointF = this.downPositionDisplayCoords;
            boolean z = MathUtils.dist(motionEvent.getRawX(), motionEvent.getRawY(), pointF.x, pointF.y) < ((float) ViewConfiguration.getTouchSlop());
            KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor2 = this.viewModel.interactor;
            if (z) {
                keyguardTouchHandlingInteractor2.hideMenu();
                keyguardTouchHandlingInteractor2.logger.log(KeyguardTouchHandlingInteractor.LogEvents.LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED);
                StateFlowImpl stateFlowImpl = keyguardTouchHandlingInteractor2._shouldOpenSettings;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
            } else {
                keyguardTouchHandlingInteractor2.scheduleAutomaticMenuHiding();
            }
            if (z) {
                view.performClick();
            }
        } else if (actionMasked == 3) {
            view.setPressed(false);
            this.viewModel.interactor.scheduleAutomaticMenuHiding();
            return true;
        }
        return true;
    }
}
