package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleBarnKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ BundleHeaderViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        BundleHeaderViewModel bundleHeaderViewModel = this.f$1;
        NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
        childrenContainerNonNull.mBundleHeaderViewModel = bundleHeaderViewModel;
        childrenContainerNonNull.setChildrenExpanded(childrenContainerNonNull.mContainingNotification.isGroupExpanded$1());
        childrenContainerNonNull.invalidate();
        expandableNotificationRow.updateBackgroundForGroupState();
        BundleBarnKt$HeaderComposeViewContent$1$1$1$1 bundleBarnKt$HeaderComposeViewContent$1$1$1$1 = new BundleBarnKt$HeaderComposeViewContent$1$1$1$1();
        bundleBarnKt$HeaderComposeViewContent$1$1$1$1.$viewModel = bundleHeaderViewModel;
        bundleBarnKt$HeaderComposeViewContent$1$1$1$1.$row = expandableNotificationRow;
        VarHandle.storeStoreFence();
        expandableNotificationRow.setOnClickListener(bundleBarnKt$HeaderComposeViewContent$1$1$1$1);
        BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 = new BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1();
        bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1.$row$inlined = expandableNotificationRow;
        VarHandle.storeStoreFence();
        return bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1;
    }
}
