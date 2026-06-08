package com.android.systemui.statusbar.notification.promoted;

import android.os.Trace;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ PromotedNotificationContentModel f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        PromotedNotificationContentModel promotedNotificationContentModel = this.f$1;
        boolean z = this.f$2;
        FrameLayoutWithMaxHeight frameLayoutWithMaxHeight = (FrameLayoutWithMaxHeight) obj;
        AODPromotedNotificationViewUpdater aODPromotedNotificationViewUpdater = (AODPromotedNotificationViewUpdater) frameLayoutWithMaxHeight.getTag(R.id.aod_promoted_notification_view_updater_tag);
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "AODPromotedNotification.update");
        }
        try {
            aODPromotedNotificationViewUpdater.update(promotedNotificationContentModel, z);
            if (frameLayoutWithMaxHeight.maxHeight != i) {
                frameLayoutWithMaxHeight.maxHeight = i;
                frameLayoutWithMaxHeight.requestLayout();
            }
            return Unit.INSTANCE;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
