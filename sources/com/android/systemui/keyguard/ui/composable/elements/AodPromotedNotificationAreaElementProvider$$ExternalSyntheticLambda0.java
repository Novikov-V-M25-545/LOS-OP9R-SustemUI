package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AodPromotedNotificationAreaElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AodPromotedNotificationAreaElementProvider aodPromotedNotificationAreaElementProvider = this.f$0;
        AodPromotedNotificationAreaElementProvider.PromotedNotificationElement promotedNotificationElement = new AodPromotedNotificationAreaElementProvider.PromotedNotificationElement();
        promotedNotificationElement.this$0 = aodPromotedNotificationAreaElementProvider;
        promotedNotificationElement.key = LockscreenElementKeys.Notifications.AOD.INSTANCE.getPromoted();
        promotedNotificationElement.context = aodPromotedNotificationAreaElementProvider.context;
        VarHandle.storeStoreFence();
        return Collections.singletonList(promotedNotificationElement);
    }
}
