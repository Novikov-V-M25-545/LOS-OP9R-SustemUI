package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeEventCoordinator implements Coordinator {
    public boolean mEntryRemoved;
    public boolean mEntryRemovedByUser;
    public final ShadeEventCoordinatorLogger mLogger;
    public final Executor mMainExecutor;
    public final ShadeEventCoordinator$mNotifCollectionListener$1 mNotifCollectionListener;
    public StatusBarNotificationPresenter$$ExternalSyntheticLambda1 mNotifRemovedByUserCallback;
    public StatusBarNotificationPresenter$$ExternalSyntheticLambda1 mShadeEmptiedCallback;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ ShadeEventCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList$1(List list) {
            ShadeEventCoordinator shadeEventCoordinator = this.$tmp0;
            LogBuffer logBuffer = shadeEventCoordinator.mLogger.buffer;
            if (shadeEventCoordinator.mEntryRemoved && list.isEmpty()) {
                final int i = 0;
                logBuffer.commit(logBuffer.obtain("ShadeEventCoordinator", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i) {
                            case 0:
                                return "Shade emptied";
                            default:
                                return "Notification removed by user";
                        }
                    }
                }, null));
                StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda1 = shadeEventCoordinator.mShadeEmptiedCallback;
                if (statusBarNotificationPresenter$$ExternalSyntheticLambda1 != null) {
                    shadeEventCoordinator.mMainExecutor.execute(statusBarNotificationPresenter$$ExternalSyntheticLambda1);
                }
            }
            if (shadeEventCoordinator.mEntryRemoved && shadeEventCoordinator.mEntryRemovedByUser) {
                final int i2 = 1;
                logBuffer.commit(logBuffer.obtain("ShadeEventCoordinator", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i2) {
                            case 0:
                                return "Shade emptied";
                            default:
                                return "Notification removed by user";
                        }
                    }
                }, null));
                StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda12 = shadeEventCoordinator.mNotifRemovedByUserCallback;
                if (statusBarNotificationPresenter$$ExternalSyntheticLambda12 != null) {
                    shadeEventCoordinator.mMainExecutor.execute(statusBarNotificationPresenter$$ExternalSyntheticLambda12);
                }
            }
            shadeEventCoordinator.mEntryRemoved = false;
            shadeEventCoordinator.mEntryRemovedByUser = false;
        }
    }

    public ShadeEventCoordinator(Executor executor, ShadeEventCoordinatorLogger shadeEventCoordinatorLogger) {
        this.mMainExecutor = executor;
        this.mLogger = shadeEventCoordinatorLogger;
        ShadeEventCoordinator$mNotifCollectionListener$1 shadeEventCoordinator$mNotifCollectionListener$1 = new ShadeEventCoordinator$mNotifCollectionListener$1();
        shadeEventCoordinator$mNotifCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifCollectionListener = shadeEventCoordinator$mNotifCollectionListener$1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
    }
}
