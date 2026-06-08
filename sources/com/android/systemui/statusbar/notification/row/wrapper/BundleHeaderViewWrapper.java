package com.android.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleHeaderViewWrapper extends NotificationViewWrapper implements Roundable {
    public Context context;
    public NotificationChildrenContainer$$ExternalSyntheticLambda0 onRoundnessChangedListener;
    public RoundableState roundableState;
    public View view;

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = this.onRoundnessChangedListener;
        if (notificationChildrenContainer$$ExternalSyntheticLambda0 != null) {
            notificationChildrenContainer$$ExternalSyntheticLambda0.f$0.invalidate();
        }
        super.applyRoundnessAndInvalidate();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final int getClipHeight() {
        return this.view.getHeight();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final RoundableState getRoundableState() {
        return this.roundableState;
    }
}
