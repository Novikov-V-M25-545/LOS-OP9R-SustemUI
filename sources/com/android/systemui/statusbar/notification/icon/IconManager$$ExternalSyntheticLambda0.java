package com.android.systemui.statusbar.notification.icon;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class IconManager$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ IconManager f$0;
    public /* synthetic */ NotificationEntry f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.launcherPeopleAvatarIconJobs.remove(this.f$1.key);
        return Unit.INSTANCE;
    }
}
