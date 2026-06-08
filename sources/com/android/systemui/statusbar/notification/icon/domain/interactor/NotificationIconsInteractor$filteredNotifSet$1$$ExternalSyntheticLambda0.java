package com.android.systemui.statusbar.notification.icon.domain.interactor;

import android.graphics.drawable.Icon;
import com.android.systemui.kairos.util.Either;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.shared.ActiveBundleModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.notification.shared.ActivePipelineEntryModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActiveNotificationsStore f$0;
    public /* synthetic */ NotificationIconsInteractor f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ String f$8;
    public /* synthetic */ String f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Either.Second second;
        Object obj2;
        Object objInvoke;
        ActiveNotificationsStore activeNotificationsStore = this.f$0;
        NotificationIconsInteractor notificationIconsInteractor = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        boolean z4 = this.f$5;
        boolean z5 = this.f$6;
        boolean z6 = this.f$7;
        String str = this.f$8;
        String str2 = this.f$9;
        boolean z7 = this.f$10;
        ActivePipelineEntryModel activePipelineEntryModel = activeNotificationsStore.get((ActiveNotificationsStore.Key) obj);
        if (activePipelineEntryModel != null) {
            if (activePipelineEntryModel instanceof ActiveBundleModel) {
                ActiveBundleModel activeBundleModel = (ActiveBundleModel) activePipelineEntryModel;
                notificationIconsInteractor.getClass();
                if (z2 && (z || !NotificationIconsInteractor.areAllChildrenSuppressed(activeBundleModel.children))) {
                    String str3 = activeBundleModel.key;
                    Icon icon = activeBundleModel.icon;
                    ActiveNotificationIconModel activeNotificationIconModel = new ActiveNotificationIconModel(str3, str3, icon, icon, icon, false);
                    Either.First first = new Either.First();
                    first.value = activeNotificationIconModel;
                    VarHandle.storeStoreFence();
                    obj2 = first;
                } else {
                    obj2 = null;
                }
            } else {
                if (activePipelineEntryModel instanceof ActiveNotificationGroupModel) {
                    ActiveNotificationModel activeNotificationModel = ((ActiveNotificationGroupModel) activePipelineEntryModel).summary;
                    second = new Either.Second();
                    second.value = activeNotificationModel;
                    VarHandle.storeStoreFence();
                } else {
                    if (!(activePipelineEntryModel instanceof ActiveNotificationModel)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    second = new Either.Second();
                    second.value = activePipelineEntryModel;
                    VarHandle.storeStoreFence();
                }
                obj2 = second;
            }
            if (obj2 != null) {
                NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1 = new NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1();
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$0 = notificationIconsInteractor;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$1 = z3;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$2 = z;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$3 = z2;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$4 = z4;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$5 = z5;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$6 = z6;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$7 = str;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$8 = str2;
                notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.f$9 = z7;
                VarHandle.storeStoreFence();
                if (obj2 instanceof Either.First) {
                    objInvoke = ((Either.First) obj2).value;
                } else {
                    if (!(obj2 instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objInvoke = notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda1.invoke(((Either.Second) obj2).value);
                }
                return (ActiveNotificationIconModel) objInvoke;
            }
        }
        return null;
    }
}
