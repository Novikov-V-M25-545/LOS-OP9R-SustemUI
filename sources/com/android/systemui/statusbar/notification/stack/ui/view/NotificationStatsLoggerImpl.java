package com.android.systemui.statusbar.notification.stack.ui.view;

import android.service.notification.NotificationListenerService;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceId;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLogger$NotificationPanelEvent;
import com.android.systemui.statusbar.notification.logging.NotificationPanelLoggerImpl;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$Notification;
import com.android.systemui.statusbar.notification.logging.nano.Notifications$NotificationList;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.google.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStatsLoggerImpl implements NotificationStatsLogger {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher bgDispatcher;
    public final NotificationListenerService notificationListenerService;
    public final NotificationPanelLoggerImpl notificationPanelLogger;
    public final IStatusBarService statusBarService;
    public final Map expansionStates = new ConcurrentHashMap();
    public final Map lastReportedExpansionValues = new ConcurrentHashMap();
    public final BufferedChannel visibilityLogger = ChannelKt.Channel$default(2, 4, BufferOverflow.DROP_OLDEST);

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStatsLoggerImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationStatsLoggerImpl notificationStatsLoggerImpl = NotificationStatsLoggerImpl.this;
                this.label = 1;
                if (NotificationStatsLoggerImpl.access$consumeVisibilityActions(notificationStatsLoggerImpl, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExpansionState {
        public final boolean isExpanded;
        public final boolean isUserAction;
        public final String key;
        public final int location;
        public final boolean visible;

        public ExpansionState(String str, boolean z, boolean z2, boolean z3, int i) {
            this.key = str;
            this.isUserAction = z;
            this.isExpanded = z2;
            this.visible = z3;
            this.location = i;
        }

        public static ExpansionState copy$default(ExpansionState expansionState, boolean z, int i) {
            String str = expansionState.key;
            boolean z2 = expansionState.isUserAction;
            boolean z3 = expansionState.isExpanded;
            expansionState.getClass();
            return new ExpansionState(str, z2, z3, z, i);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExpansionState)) {
                return false;
            }
            ExpansionState expansionState = (ExpansionState) obj;
            return Intrinsics.areEqual(this.key, expansionState.key) && this.isUserAction == expansionState.isUserAction && this.isExpanded == expansionState.isExpanded && this.visible == expansionState.visible && this.location == expansionState.location;
        }

        public final int hashCode() {
            return Integer.hashCode(this.location) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.isUserAction), 31, this.isExpanded), 31, this.visible);
        }

        public final String toString() {
            StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("ExpansionState(key=", this.key, ", isUserAction=", this.isUserAction, ", isExpanded=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", visible=", ", location=", sbM, this.isExpanded, this.visible);
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, this.location, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class VisibilityAction {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Change extends VisibilityAction {
            public int activeCount;
            public Map visibilities;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Change)) {
                    return false;
                }
                Change change = (Change) obj;
                return Intrinsics.areEqual(this.visibilities, change.visibilities) && this.activeCount == change.activeCount;
            }

            @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.VisibilityAction
            public final int getActiveCount() {
                return this.activeCount;
            }

            public final int hashCode() {
                return Integer.hashCode(this.activeCount) + (this.visibilities.hashCode() * 31);
            }

            public final String toString() {
                return "Change(visibilities=" + this.visibilities + ", activeCount=" + this.activeCount + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Clear extends VisibilityAction {
            public int activeCount;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Clear) && this.activeCount == ((Clear) obj).activeCount;
            }

            @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.VisibilityAction
            public final int getActiveCount() {
                return this.activeCount;
            }

            public final int hashCode() {
                return Integer.hashCode(this.activeCount);
            }

            public final String toString() {
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.activeCount, "Clear(activeCount=", ")");
            }
        }

        public abstract int getActiveCount();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VisibilityState {
        public String key;
        public int location;
        public int rank;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VisibilityState)) {
                return false;
            }
            VisibilityState visibilityState = (VisibilityState) obj;
            return Intrinsics.areEqual(this.key, visibilityState.key) && this.location == visibilityState.location && this.rank == visibilityState.rank;
        }

        public final int hashCode() {
            return Integer.hashCode(this.rank) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.location, this.key.hashCode() * 31, 31);
        }

        public final String toString() {
            String str = this.key;
            int i = this.location;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "VisibilityState(key=", str, ", location=", ", rank="), this.rank, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$onLockscreenOrShadeInteractive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07921 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $activeNotifications;
        final /* synthetic */ boolean $isOnLockScreen;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl$onLockscreenOrShadeInteractive$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03721 extends SuspendLambda implements Function2 {
            final /* synthetic */ List $activeNotifications;
            final /* synthetic */ boolean $isOnLockScreen;
            int label;
            final /* synthetic */ NotificationStatsLoggerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03721(NotificationStatsLoggerImpl notificationStatsLoggerImpl, boolean z, List list, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationStatsLoggerImpl;
                this.$isOnLockScreen = z;
                this.$activeNotifications = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03721(this.this$0, this.$isOnLockScreen, this.$activeNotifications, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03721 c03721 = (C03721) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03721.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                NotificationPanelLoggerImpl notificationPanelLoggerImpl = this.this$0.notificationPanelLogger;
                boolean z = this.$isOnLockScreen;
                List<ActiveNotificationModel> list = this.$activeNotifications;
                Notifications$NotificationList notifications$NotificationList = new Notifications$NotificationList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ActiveNotificationModel activeNotificationModel : list) {
                    Notifications$Notification notifications$Notification = new Notifications$Notification();
                    notifications$Notification.uid = activeNotificationModel.uid;
                    notifications$Notification.packageName = activeNotificationModel.packageName;
                    InstanceId instanceId = activeNotificationModel.instanceId;
                    if (instanceId != null) {
                        notifications$Notification.instanceId = instanceId.getId();
                    }
                    notifications$Notification.isGroupSummary = activeNotificationModel.isGroupSummary;
                    notifications$Notification.section = NotificationPanelLoggerImpl.toNotificationSection(activeNotificationModel.bucket);
                    arrayList.add(notifications$Notification);
                }
                Notifications$Notification[] notifications$NotificationArr = (Notifications$Notification[]) arrayList.toArray(new Notifications$Notification[0]);
                if (notifications$NotificationArr.length != 0) {
                    notifications$NotificationList.notifications = notifications$NotificationArr;
                }
                notificationPanelLoggerImpl.getClass();
                SysUiStatsLog.write(MessageNano.toByteArray(notifications$NotificationList), (z ? NotificationPanelLogger$NotificationPanelEvent.NOTIFICATION_PANEL_OPEN_LOCKSCREEN : NotificationPanelLogger$NotificationPanelEvent.NOTIFICATION_PANEL_OPEN_STATUS_BAR).getId(), notifications$NotificationList.notifications.length);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07921(boolean z, List list, Continuation continuation) {
            super(2, continuation);
            this.$isOnLockScreen = z;
            this.$activeNotifications = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationStatsLoggerImpl.this.new C07921(this.$isOnLockScreen, this.$activeNotifications, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07921) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationStatsLoggerImpl notificationStatsLoggerImpl = NotificationStatsLoggerImpl.this;
                CoroutineDispatcher coroutineDispatcher = notificationStatsLoggerImpl.bgDispatcher;
                C03721 c03721 = new C03721(notificationStatsLoggerImpl, this.$isOnLockScreen, this.$activeNotifications, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c03721, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public NotificationStatsLoggerImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, NotificationListenerService notificationListenerService, NotificationPanelLoggerImpl notificationPanelLoggerImpl, IStatusBarService iStatusBarService) {
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.notificationListenerService = notificationListenerService;
        this.notificationPanelLogger = notificationPanelLoggerImpl;
        this.statusBarService = iStatusBarService;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6 A[Catch: all -> 0x00f6, TRY_ENTER, TryCatch #0 {all -> 0x00f6, blocks: (B:29:0x00dc, B:32:0x00e6, B:34:0x00f0, B:40:0x0103, B:42:0x0118, B:44:0x011f, B:46:0x013d, B:48:0x0144, B:50:0x0176, B:53:0x018b, B:47:0x0140, B:43:0x011b, B:37:0x00fb, B:39:0x00ff, B:62:0x01f1, B:63:0x01f6), top: B:70:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01bb -> B:60:0x01c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$consumeVisibilityActions(com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl.access$consumeVisibilityActions(com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static NotificationVisibility[] mapToNotificationVisibilitiesAr(Map map, boolean z, int i) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            VisibilityState visibilityState = (VisibilityState) entry.getValue();
            arrayList.add(NotificationVisibility.obtain(str, visibilityState.rank, i, z, NotificationStatsLoggerImplKt.access$toNotificationLocation(visibilityState.location)));
        }
        return (NotificationVisibility[]) arrayList.toArray(new NotificationVisibility[0]);
    }

    public final void maybeLogNotificationExpansionChange(ExpansionState expansionState) {
        boolean z = expansionState.visible;
        String str = expansionState.key;
        boolean z2 = expansionState.isExpanded;
        if (z) {
            Boolean bool = (Boolean) this.lastReportedExpansionValues.get(str);
            if (bool != null || z2) {
                if (bool == null || !bool.equals(Boolean.valueOf(z2))) {
                    CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new NotificationStatsLoggerImpl$logNotificationExpansionChange$1(this, expansionState, null), 7);
                    this.lastReportedExpansionValues.put(str, Boolean.valueOf(z2));
                }
            }
        }
    }

    public final void onLockscreenOrShadeInteractive(List list, boolean z) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C07921(z, list, null), 7);
    }

    public final void updateExpansionStates(Map map, Map map2) {
        for (Map.Entry entry : ((ConcurrentHashMap) this.expansionStates).entrySet()) {
            String str = (String) entry.getKey();
            ExpansionState expansionState = (ExpansionState) entry.getValue();
            if (map.containsKey(str)) {
                ExpansionState expansionStateCopy$default = ExpansionState.copy$default(expansionState, true, ((VisibilityState) MapsKt.getValue(map, str)).location);
                this.expansionStates.put(str, expansionStateCopy$default);
                maybeLogNotificationExpansionChange(expansionStateCopy$default);
            }
            if (map2.containsKey(str)) {
                this.expansionStates.put(str, ExpansionState.copy$default(expansionState, false, ((VisibilityState) MapsKt.getValue(map2, str)).location));
            }
        }
    }

    public static /* synthetic */ void getLastReportedExpansionValues$annotations() {
    }
}
