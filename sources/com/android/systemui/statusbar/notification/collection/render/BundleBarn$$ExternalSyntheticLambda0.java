package com.android.systemui.statusbar.notification.collection.render;

import android.content.res.Resources;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.dagger.BundleRowComponent;
import com.android.systemui.statusbar.notification.row.wrapper.BundleHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleBarn$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BundleEntry f$0;
    public /* synthetic */ BundleBarn f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleEntry bundleEntry = this.f$0;
        BundleBarn bundleBarn = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) obj;
        String str = BundleCoordinator.debugBundleAppName;
        bundleEntry.row = expandableNotificationRow;
        DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentBuilder expandableNotificationRowComponentBuilder = bundleBarn.rowComponent;
        expandableNotificationRow.getClass();
        expandableNotificationRowComponentBuilder.expandableNotificationRow = expandableNotificationRow;
        expandableNotificationRowComponentBuilder.pipelineEntry = bundleEntry;
        Lazy lazy = bundleBarn.presenterLazy;
        StatusBarNotificationPresenter statusBarNotificationPresenter = lazy != null ? (StatusBarNotificationPresenter) lazy.get() : null;
        statusBarNotificationPresenter.getClass();
        expandableNotificationRowComponentBuilder.onExpandClickListener = statusBarNotificationPresenter;
        ExpandableNotificationRowController expandableNotificationRowController = ((DaggerReferenceGlobalRootComponent.ExpandableNotificationRowComponentImpl) expandableNotificationRowComponentBuilder.build()).getExpandableNotificationRowController();
        expandableNotificationRowController.init(bundleEntry);
        bundleBarn.keyToControllerMap.put(bundleEntry.key, expandableNotificationRowController);
        RepeatWhenAttachedKt.repeatWhenAttached$default(expandableNotificationRow, null, new BundleBarn$inflateBundleEntry$inflationFinishedListener$1$2(expandableNotificationRow, null), 3);
        BundleRowComponent bundleRowComponentCreate = bundleBarn.bundleRowComponentFactory.create(bundleEntry.bundleRepository);
        ComposeView composeView = new ComposeView(bundleBarn.context, null, 0, 6, null);
        NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
        Resources resources = childrenContainerNonNull.getResources();
        childrenContainerNonNull.mCollapsedHeaderMargin = childrenContainerNonNull.getHeaderHeight$1();
        childrenContainerNonNull.mAdditionalExpandedHeaderMargin = 0;
        childrenContainerNonNull.mCollapsedBottomPadding = 0.0f;
        childrenContainerNonNull.mDividerHeight = resources.getDimensionPixelOffset(R.dimen.bundle_children_container_divider_height);
        childrenContainerNonNull.mBundleHeaderView = composeView;
        childrenContainerNonNull.addView(composeView);
        BundleHeaderViewWrapper bundleHeaderViewWrapper = (BundleHeaderViewWrapper) NotificationViewWrapper.wrap(childrenContainerNonNull.getContext(), childrenContainerNonNull.mBundleHeaderView, childrenContainerNonNull.mContainingNotification);
        childrenContainerNonNull.mBundleHeaderWrapper = bundleHeaderViewWrapper;
        NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
        notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = childrenContainerNonNull;
        VarHandle.storeStoreFence();
        bundleHeaderViewWrapper.onRoundnessChangedListener = notificationChildrenContainer$$ExternalSyntheticLambda0;
        childrenContainerNonNull.invalidate();
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new BundleBarn$initBundleHeaderView$1(composeView, expandableNotificationRow, ((DaggerReferenceGlobalRootComponent.BundleRowComponentImpl) bundleRowComponentCreate).bundleViewModelFactory(), null), 3);
        return Unit.INSTANCE;
    }
}
