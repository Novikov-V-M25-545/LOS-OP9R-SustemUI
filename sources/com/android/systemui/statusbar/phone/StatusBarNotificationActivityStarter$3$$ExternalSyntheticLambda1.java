package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass3 f$0;
    public /* synthetic */ TaskStackBuilder f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarNotificationActivityStarter.AnonymousClass3 anonymousClass3 = this.f$0;
        TaskStackBuilder taskStackBuilder = this.f$1;
        anonymousClass3.getClass();
        return Integer.valueOf(taskStackBuilder.startActivities(CentralSurfaces.getActivityOptions(this.f$2, (RemoteAnimationAdapter) obj), ((UserTrackerImpl) anonymousClass3.this$0.mUserTracker).getUserHandle()));
    }
}
