package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationActivityStarterScope {
    public NotificationActivityStarter starter;
    public OnboardingAffordanceView view;

    public final Object startSettingsIntent(NotificationActivityStarter.SettingsIntent settingsIntent, SuspendLambda suspendLambda) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        cancellableContinuationImpl.initCancellability();
        OnboardingAffordanceView onboardingAffordanceView = this.view;
        NotificationActivityStarterScope$startSettingsIntent$2$1 notificationActivityStarterScope$startSettingsIntent$2$1 = new NotificationActivityStarterScope$startSettingsIntent$2$1();
        notificationActivityStarterScope$startSettingsIntent$2$1.$k = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        onboardingAffordanceView.mOnActivityLaunchEndListener = notificationActivityStarterScope$startSettingsIntent$2$1;
        ((StatusBarNotificationActivityStarter) this.starter).startSettingsIntent(onboardingAffordanceView, settingsIntent);
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }
}
