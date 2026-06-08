package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass3 f$0;
    public /* synthetic */ NotificationActivityStarter.SettingsIntent f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotificationActivityStarter.AnonymousClass3 anonymousClass3 = this.f$0;
        NotificationActivityStarter.SettingsIntent settingsIntent = this.f$1;
        View view = this.f$2;
        int i = this.f$3;
        boolean z = this.f$4;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = anonymousClass3.this$0;
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(statusBarNotificationActivityStarter.mContext);
        Iterator it = settingsIntent.backStack.iterator();
        while (it.hasNext()) {
            taskStackBuilderCreate.addNextIntent((Intent) it.next());
        }
        taskStackBuilderCreate.addNextIntent(settingsIntent.targetIntent);
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorControllerFromView$default = ActivityTransitionAnimator.Companion.fromView$default(view, settingsIntent.cujType, 60);
        StatusBarTransitionAnimatorController statusBarTransitionAnimatorController = ghostedViewTransitionAnimatorControllerFromView$default == null ? null : new StatusBarTransitionAnimatorController(ghostedViewTransitionAnimatorControllerFromView$default, statusBarNotificationActivityStarter.mShadeAnimationInteractor, statusBarNotificationActivityStarter.mShadeController, statusBarNotificationActivityStarter.mNotificationShadeWindowController, statusBarNotificationActivityStarter.mCommandQueue, i, true);
        ActivityTransitionAnimator activityTransitionAnimator = statusBarNotificationActivityStarter.mActivityTransitionAnimator;
        String str = settingsIntent.targetIntent.getPackage();
        StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1();
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$0 = anonymousClass3;
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$1 = taskStackBuilderCreate;
        statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        activityTransitionAnimator.getClass();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, statusBarTransitionAnimatorController, z, str, statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1);
    }
}
