package com.android.systemui.shade;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Trace;
import com.android.systemui.Dumpable;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.systemui.statusbar.policy.BrightnessMirrorController$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda13 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Dumpable f$0;

    public /* synthetic */ NotificationPanelViewController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        boolean z = true;
        Dumpable dumpable = this.f$0;
        switch (i) {
            case 0:
                NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) dumpable;
                BrightnessMirrorController$$ExternalSyntheticLambda0 brightnessMirrorController$$ExternalSyntheticLambda0 = notificationPanelViewController.mPanelAlphaEndAction;
                if (brightnessMirrorController$$ExternalSyntheticLambda0 != null) {
                    brightnessMirrorController$$ExternalSyntheticLambda0.run();
                }
                NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(7);
                notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = notificationPanelViewController;
                VarHandle.storeStoreFence();
                notificationPanelViewController.mView.post(notificationPanelViewController$$ExternalSyntheticLambda27);
                break;
            case 1:
                NotificationPanelViewController notificationPanelViewController2 = (NotificationPanelViewController) dumpable;
                notificationPanelViewController2.getClass();
                if (((TransitionStep) obj).transitionState == TransitionState.FINISHED) {
                    notificationPanelViewController2.updateExpandedHeightToMaxHeight();
                }
                break;
            case 2:
                NotificationPanelViewController notificationPanelViewController3 = (NotificationPanelViewController) dumpable;
                Boolean bool = (Boolean) obj;
                NotificationPanelView notificationPanelView = notificationPanelViewController3.mView;
                ShadeRepository shadeRepository = notificationPanelViewController3.mShadeRepository;
                boolean z2 = notificationPanelViewController3.mStatusBarStateController.mState != 1;
                ShadeRepositoryImpl shadeRepositoryImpl = (ShadeRepositoryImpl) shadeRepository;
                Boolean bool2 = (Boolean) shadeRepositoryImpl.legacyIsQsExpanded.$$delegate_0.getValue();
                boolean zBooleanValue = bool2.booleanValue();
                boolean z3 = ((Float) shadeRepositoryImpl.lockscreenShadeExpansion.$$delegate_0.getValue()).floatValue() > 0.0f;
                if (!z2 && !zBooleanValue && !z3) {
                    z = false;
                }
                notificationPanelViewController3.debugLog("statusBarStateIsNotKeyguard=%s, qsExpanded=%s, lockscreenShadeExpanded=%s", Boolean.valueOf(z2), bool2, Boolean.valueOf(z3));
                if (bool.booleanValue() && z) {
                    if (notificationPanelViewController3.mBlurRenderEffect == null) {
                        float f = notificationPanelViewController3.mBlurConfig.maxBlurRadiusPx;
                        notificationPanelViewController3.mBlurRenderEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
                    }
                    notificationPanelViewController3.debugLog("Applying blur RenderEffect to shade.", new Object[0]);
                    Trace.asyncTraceForTrackBegin(4096L, "ShadeBlurRenderEffect", "active", 0);
                    notificationPanelView.setRenderEffect(notificationPanelViewController3.mBlurRenderEffect);
                } else {
                    notificationPanelViewController3.debugLog("Resetting blur RenderEffect on shade.", new Object[0]);
                    Trace.asyncTraceForTrackEnd(4096L, "ShadeBlurRenderEffect", 0);
                    notificationPanelView.setRenderEffect(null);
                }
                break;
            case 3:
                NotificationPanelViewController notificationPanelViewController4 = (NotificationPanelViewController) dumpable;
                notificationPanelViewController4.getClass();
                if (((Boolean) obj).booleanValue()) {
                    notificationPanelViewController4.updateSystemUiStateFlags();
                }
                break;
            case 4:
                NotificationPanelViewController notificationPanelViewController5 = (NotificationPanelViewController) dumpable;
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue2 = bool3.booleanValue();
                StateFlowImpl stateFlowImpl = notificationPanelViewController5.mIsBrightnessMirrorShowing;
                if (!((Boolean) stateFlowImpl.getValue()).booleanValue()) {
                    stateFlowImpl.updateState(null, bool3);
                }
                notificationPanelViewController5.setAlpha(zBooleanValue2 ? 0 : 255, true);
                break;
            case 5:
                KeyguardStatusBarViewController keyguardStatusBarViewController = ((NotificationPanelViewController) dumpable).mKeyguardStatusBarViewController;
                keyguardStatusBarViewController.mExplicitAlpha = ((Float) obj).floatValue();
                keyguardStatusBarViewController.updateViewState();
                break;
            default:
                ((NotificationStackScrollLayoutController) dumpable).mView.mAmbientState.mTrackedHeadsUpRow = (ExpandableNotificationRow) obj;
                break;
        }
    }
}
