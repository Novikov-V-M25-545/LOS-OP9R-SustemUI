package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationStackScrollLayout f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.mLocationsChangedListener = null;
        return Unit.INSTANCE;
    }
}
