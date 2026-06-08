package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.statusbar.notification.promoted.AODPromotedNotificationKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ AodPromotedNotificationAreaElementProvider f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AodPromotedNotificationAreaElementProvider aodPromotedNotificationAreaElementProvider = this.f$0;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.AodPromotedNotificationArea.<anonymous> (AodPromotedNotificationAreaElementProvider.kt:93)");
        }
        AODPromotedNotificationKt.AODPromotedNotification(aodPromotedNotificationAreaElementProvider.aodPromotedNotificationViewModelFactory, SysuiTestTagKt.sysuiResTag(Modifier.Companion, "aod_promoted_notification_frame"), composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
