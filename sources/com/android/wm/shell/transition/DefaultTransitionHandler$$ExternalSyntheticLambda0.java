package com.android.wm.shell.transition;

import android.animation.Animator;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.transition.DefaultTransitionHandler;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DefaultTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                DefaultTransitionHandler defaultTransitionHandler = (DefaultTransitionHandler) obj;
                DevicePolicyResourcesManager resources = defaultTransitionHandler.mDevicePolicyManager.getResources();
                DefaultTransitionHandler$$ExternalSyntheticLambda1 defaultTransitionHandler$$ExternalSyntheticLambda1 = new DefaultTransitionHandler$$ExternalSyntheticLambda1();
                defaultTransitionHandler$$ExternalSyntheticLambda1.f$0 = defaultTransitionHandler;
                VarHandle.storeStoreFence();
                defaultTransitionHandler.mEnterpriseThumbnailDrawable = resources.getDrawable("WORK_PROFILE_ICON", "OUTLINE", "PROFILE_SWITCH_ANIMATION", defaultTransitionHandler$$ExternalSyntheticLambda1);
                Context context = defaultTransitionHandler.mContext;
                DefaultTransitionHandler.AnonymousClass1 anonymousClass1 = defaultTransitionHandler.mEnterpriseResourceUpdatedReceiver;
                IntentFilter intentFilter = new IntentFilter("android.app.action.DEVICE_POLICY_RESOURCE_UPDATED");
                Handler handler = defaultTransitionHandler.mMainHandler;
                context.registerReceiver(anonymousClass1, intentFilter, null, handler);
                TransitionAnimation.initAttributeCache(defaultTransitionHandler.mContext, handler);
                TransitionAnimationHelper.RoundedContentTracker roundedContentTracker = defaultTransitionHandler.mRoundedContentBounds;
                roundedContentTracker.mDisplayController.addDisplayWindowListener(roundedContentTracker);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((Animator) arrayList.get(i2)).start();
                }
                break;
        }
    }
}
