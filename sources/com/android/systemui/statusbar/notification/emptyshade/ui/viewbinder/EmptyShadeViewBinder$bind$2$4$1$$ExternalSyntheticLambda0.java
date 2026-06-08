package com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EmptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NotificationActivityStarter f$0;
    public /* synthetic */ NotificationActivityStarter.SettingsIntent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = (StatusBarNotificationActivityStarter) this.f$0;
        statusBarNotificationActivityStarter.startSettingsIntent((View) obj, this.f$1);
        return Unit.INSTANCE;
    }
}
