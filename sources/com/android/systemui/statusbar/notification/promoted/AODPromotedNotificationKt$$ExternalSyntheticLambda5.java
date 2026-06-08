package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AODPromotedNotificationKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        int i = this.f$1;
        Context context = (Context) obj;
        View view = (View) function1.invoke(context);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "AODPromotedNotification.findViews");
        }
        try {
            AODPromotedNotificationViewUpdater aODPromotedNotificationViewUpdater = new AODPromotedNotificationViewUpdater(view);
            FrameLayoutWithMaxHeight frameLayoutWithMaxHeight = new FrameLayoutWithMaxHeight(context);
            frameLayoutWithMaxHeight.maxHeight = i;
            frameLayoutWithMaxHeight.addView(view);
            frameLayoutWithMaxHeight.setTag(R.id.aod_promoted_notification_view_updater_tag, aODPromotedNotificationViewUpdater);
            return frameLayoutWithMaxHeight;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
