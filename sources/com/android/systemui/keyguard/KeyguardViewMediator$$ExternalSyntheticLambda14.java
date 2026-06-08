package com.android.systemui.keyguard;

import android.util.Log;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda14 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator f$0;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        switch (i) {
            case 0:
                keyguardViewMediator.mWallpaperSupportsAmbientMode = ((Boolean) obj).booleanValue();
                break;
            case 1:
                ((Long) obj).getClass();
                keyguardViewMediator.mUpdateMonitor.mHandler.sendEmptyMessage(301);
                break;
            case 2:
                keyguardViewMediator.getClass();
                keyguardViewMediator.mIsKeyguardStateRelevantToDream = ((Boolean) obj).booleanValue();
                break;
            case 3:
                keyguardViewMediator.getClass();
                keyguardViewMediator.mShowCommunalWhenUnoccluding = ((Boolean) obj).booleanValue();
                break;
            case 4:
                keyguardViewMediator.finishUnoccludeAnimation();
                break;
            default:
                Float f = (Float) obj;
                if (keyguardViewMediator.mRemoteAnimationTarget != null) {
                    new SyncRtSurfaceTransactionApplier(((StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView()).scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(keyguardViewMediator.mRemoteAnimationTarget.leash).withAlpha(f.floatValue()).build()});
                } else {
                    Log.e("KeyguardViewMediator", "Attempting to set alpha on null animation target");
                }
                break;
        }
    }
}
