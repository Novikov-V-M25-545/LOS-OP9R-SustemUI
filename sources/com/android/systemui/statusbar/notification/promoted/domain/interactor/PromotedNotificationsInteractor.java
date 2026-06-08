package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.chips.call.domain.interactor.CallChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor$special$$inlined$map$2;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationsInteractor {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final DistinctFlowImpl aodPromotedNotification;
    public final ChannelFlowTransformLatest mediaProjectionChipNotification;
    public final Flow orderedChipNotificationKeys;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 orderedChipNotifications;
    public final ChannelFlowTransformLatest screenRecordChipNotification;
    public final DistinctFlowImpl topPromotedChipNotification;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotifAndPromotedContent {
        public final String key;
        public final PromotedNotificationContentModels promotedContent;

        public NotifAndPromotedContent(String str, PromotedNotificationContentModels promotedNotificationContentModels) {
            this.key = str;
            this.promotedContent = promotedNotificationContentModels;
        }

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifAndPromotedContent)) {
                return false;
            }
            NotifAndPromotedContent notifAndPromotedContent = (NotifAndPromotedContent) obj;
            return Intrinsics.areEqual(this.key, notifAndPromotedContent.key) && this.promotedContent == notifAndPromotedContent.promotedContent;
        }

        public final int hashCode() {
            String str;
            int iHashCode = this.key.hashCode() * 31;
            PromotedNotificationContentModels promotedNotificationContentModels = this.promotedContent;
            return iHashCode + ((promotedNotificationContentModels == null || (str = promotedNotificationContentModels.privateVersion.identity.key) == null) ? 0 : str.hashCode());
        }

        public final String toString() {
            return "NotifAndPromotedContent(key=" + this.key + ", promotedContent=" + this.promotedContent + ")";
        }
    }

    public PromotedNotificationsInteractor(ActiveNotificationsInteractor activeNotificationsInteractor, ScreenRecordChipInteractor screenRecordChipInteractor, MediaProjectionChipInteractor mediaProjectionChipInteractor, CallChipInteractor callChipInteractor, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(screenRecordChipInteractor.screenRecordState, new PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.screenRecordChipNotification = channelFlowTransformLatestTransformLatest;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(mediaProjectionChipInteractor.projection, new PromotedNotificationsInteractor$special$$inlined$flatMapLatest$2(this, null));
        this.mediaProjectionChipNotification = channelFlowTransformLatestTransformLatest2;
        ReadonlyStateFlow readonlyStateFlow = callChipInteractor.ongoingCallState;
        int i = 0;
        PromotedNotificationsInteractor$special$$inlined$map$1 promotedNotificationsInteractor$special$$inlined$map$1 = new PromotedNotificationsInteractor$special$$inlined$map$1(i);
        promotedNotificationsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$1);
        ReadonlyStateFlow readonlyStateFlow2 = statusBarNotificationChipsInteractor.allNotificationChips;
        int i2 = 1;
        PromotedNotificationsInteractor$special$$inlined$map$1 promotedNotificationsInteractor$special$$inlined$map$12 = new PromotedNotificationsInteractor$special$$inlined$map$1(i2);
        promotedNotificationsInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(channelFlowTransformLatestTransformLatest, channelFlowTransformLatestTransformLatest2, flowDistinctUntilChanged, FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$12), new PromotedNotificationsInteractor$orderedChipNotifications$1(5, null));
        this.orderedChipNotifications = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        PromotedNotificationsInteractor$special$$inlined$map$3 promotedNotificationsInteractor$special$$inlined$map$3 = new PromotedNotificationsInteractor$special$$inlined$map$3(i);
        promotedNotificationsInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        DistinctFlowImpl distinctFlowImplDistinctUntilChanged = FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$3, new PromotedNotificationsInteractor$$ExternalSyntheticLambda0());
        this.topPromotedChipNotification = distinctFlowImplDistinctUntilChanged;
        this.aodPromotedNotification = FlowKt.distinctUntilChanged(FlowKt.flowCombine(distinctFlowImplDistinctUntilChanged, activeNotificationsInteractor.topLevelRepresentativeNotifications, new PromotedNotificationsInteractor$aodPromotedNotification$1(this, null)), new PromotedNotificationsInteractor$$ExternalSyntheticLambda0());
        PromotedNotificationsInteractor$special$$inlined$map$3 promotedNotificationsInteractor$special$$inlined$map$32 = new PromotedNotificationsInteractor$special$$inlined$map$3(i2);
        promotedNotificationsInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        this.orderedChipNotificationKeys = FlowKt.flowOn(FlowKt.distinctUntilChanged(promotedNotificationsInteractor$special$$inlined$map$32), coroutineDispatcher);
    }

    public static final Flow access$createRecordingNotificationFlow(PromotedNotificationsInteractor promotedNotificationsInteractor, String str) {
        if (str == null) {
            promotedNotificationsInteractor.getClass();
            return FlowKt.flowOf(null);
        }
        ActiveNotificationsInteractor$special$$inlined$map$2 activeNotificationsInteractor$special$$inlined$map$2 = promotedNotificationsInteractor.activeNotificationsInteractor.allRepresentativeNotifications;
        PromotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1 promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1 = new PromotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1();
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.$this_unsafeTransform$inlined = activeNotificationsInteractor$special$$inlined$map$2;
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.this$0 = promotedNotificationsInteractor;
        promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1.$hostPackage$inlined = str;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(promotedNotificationsInteractor$createRecordingNotificationFlow$$inlined$map$1);
    }
}
