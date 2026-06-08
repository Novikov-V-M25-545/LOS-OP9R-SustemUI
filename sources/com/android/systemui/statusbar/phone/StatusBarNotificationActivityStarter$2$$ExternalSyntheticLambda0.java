package com.android.systemui.statusbar.phone;

import android.content.Intent;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass2 f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Intent f$4;
    public /* synthetic */ int f$5;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationActivityStarter.AnonymousClass2 anonymousClass2 = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        int i = this.f$2;
        boolean z = this.f$3;
        Intent intent = this.f$4;
        int i2 = this.f$5;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = anonymousClass2.this$0;
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController = new StatusBarTransitionAnimatorController(statusBarNotificationActivityStarter.mNotificationAnimationProvider.getAnimatorController(expandableNotificationRow), statusBarNotificationActivityStarter.mShadeAnimationInteractor, statusBarNotificationActivityStarter.mShadeController, statusBarNotificationActivityStarter.mNotificationShadeWindowController, statusBarNotificationActivityStarter.mCommandQueue, i, true);
        ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
        ActivityTransitionAnimator activityTransitionAnimator = statusBarNotificationActivityStarter.mActivityTransitionAnimator;
        String str = intent.getPackage();
        StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1();
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$0 = anonymousClass2;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$1 = intent;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$2 = i;
        statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1.f$3 = i2;
        VarHandle.storeStoreFence();
        activityTransitionAnimator.getClass();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, statusBarTransitionAnimatorController, z, str, statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1);
    }
}
