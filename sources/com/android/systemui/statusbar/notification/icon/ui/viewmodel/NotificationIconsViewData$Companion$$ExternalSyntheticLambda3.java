package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconsViewData$Companion$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0.contains(NotificationIconsViewDataKt.access$getGroupInfo((NotificationIconInfo) obj)));
    }
}
