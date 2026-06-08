package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ExpandableNotificationRow $row$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ExpandableNotificationRow expandableNotificationRow = this.$row$inlined;
        expandableNotificationRow.setOnClickListener(null);
        NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
        childrenContainerNonNull.mBundleHeaderViewModel = null;
        childrenContainerNonNull.setChildrenExpanded(childrenContainerNonNull.mContainingNotification.isGroupExpanded$1());
        childrenContainerNonNull.invalidate();
        expandableNotificationRow.updateBackgroundForGroupState();
    }
}
