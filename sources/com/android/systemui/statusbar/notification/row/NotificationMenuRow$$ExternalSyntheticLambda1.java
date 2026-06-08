package com.android.systemui.statusbar.notification.row;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationMenuRow f$0;
    public /* synthetic */ BundleHeaderGutsContent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationMenuRow notificationMenuRow = this.f$0;
        BundleHeaderGutsContent bundleHeaderGutsContent = this.f$1;
        notificationMenuRow.mParent.mGuts.resetFalsingCheck();
        notificationMenuRow.mParent.getDismissButtonOnClickListener().onClick(bundleHeaderGutsContent.composeView);
        return Unit.INSTANCE;
    }
}
