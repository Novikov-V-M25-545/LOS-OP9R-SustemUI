package com.android.systemui.statusbar.policy;

import android.view.ViewGroup;
import android.widget.Button;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.DevicePolicyManagerWrapper;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.statusbar.policy.SmartReplyView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartReplyStateInflaterImpl implements SmartReplyStateInflater {
    public ActivityManagerWrapper activityManagerWrapper;
    public SmartReplyConstants constants;
    public DevicePolicyManagerWrapper devicePolicyManagerWrapper;
    public PackageManagerWrapper packageManagerWrapper;
    public SmartActionInflaterImpl smartActionsInflater;
    public SmartReplyInflaterImpl smartRepliesInflater;

    public static SmartReplyView.SmartButtonType getButtonType(Button button) {
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        SmartReplyView.LayoutParams layoutParams2 = layoutParams instanceof SmartReplyView.LayoutParams ? (SmartReplyView.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            return layoutParams2.mButtonType;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x012a A[LOOP:4: B:58:0x008b->B:110:0x012a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder inflateSmartReplyViewHolder(android.content.Context r17, android.content.Context r18, com.android.systemui.statusbar.notification.collection.NotificationEntry r19, com.android.systemui.statusbar.policy.InflatedSmartReplyState r20, com.android.systemui.statusbar.policy.InflatedSmartReplyState r21) {
        /*
            Method dump skipped, instruction units count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.SmartReplyStateInflaterImpl.inflateSmartReplyViewHolder(android.content.Context, android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.policy.InflatedSmartReplyState, com.android.systemui.statusbar.policy.InflatedSmartReplyState):com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder");
    }
}
