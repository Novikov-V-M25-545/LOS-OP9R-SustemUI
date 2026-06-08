package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.os.UserHandle;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass2 f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarNotificationActivityStarter.AnonymousClass2 anonymousClass2 = this.f$0;
        return Integer.valueOf(TaskStackBuilder.create(anonymousClass2.this$0.mContext).addNextIntentWithParentStack(this.f$1).startActivities(CentralSurfaces.getActivityOptions(this.f$2, (RemoteAnimationAdapter) obj), new UserHandle(UserHandle.getUserId(this.f$3))));
    }
}
