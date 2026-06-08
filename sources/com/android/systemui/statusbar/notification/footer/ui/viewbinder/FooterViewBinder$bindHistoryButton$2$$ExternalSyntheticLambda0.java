package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationActivityStarter f$0;
    public /* synthetic */ NotificationActivityStarter.SettingsIntent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = (StatusBarNotificationActivityStarter) this.f$0;
                statusBarNotificationActivityStarter.startSettingsIntent((View) obj, this.f$1);
                break;
            default:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter2 = (StatusBarNotificationActivityStarter) this.f$0;
                statusBarNotificationActivityStarter2.startSettingsIntent((View) obj, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
