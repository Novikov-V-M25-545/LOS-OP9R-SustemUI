package com.android.systemui.keyguard.ui.view.layout.sections;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.notification.promoted.AODPromotedNotificationKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodPromotedNotificationSection$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AodPromotedNotificationSection f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AodPromotedNotificationSection aodPromotedNotificationSection = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection.addViews.<anonymous>.<anonymous> (AodPromotedNotificationSection.kt:60)");
            }
            AODPromotedNotificationKt.AODPromotedNotification(aodPromotedNotificationSection.viewModelFactory, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
