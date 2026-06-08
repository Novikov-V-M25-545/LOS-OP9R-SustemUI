package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarIconViewBindingFailureTracker f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.f$0;
        Collection collection = (Collection) obj;
        switch (i) {
            case 0:
                statusBarIconViewBindingFailureTracker.statusBarFailures = collection;
                break;
            default:
                statusBarIconViewBindingFailureTracker.aodFailures = collection;
                break;
        }
        return Unit.INSTANCE;
    }
}
