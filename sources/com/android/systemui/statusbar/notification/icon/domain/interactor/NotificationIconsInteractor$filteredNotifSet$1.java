package com.android.systemui.statusbar.notification.icon.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconsInteractor$filteredNotifSet$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ boolean $forceShowHeadsUp;
    final /* synthetic */ boolean $showAmbient;
    final /* synthetic */ boolean $showDismissed;
    final /* synthetic */ boolean $showLowPriority;
    final /* synthetic */ boolean $showPulsing;
    final /* synthetic */ boolean $showRepliedMessages;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NotificationIconsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIconsInteractor$filteredNotifSet$1(NotificationIconsInteractor notificationIconsInteractor, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Continuation continuation) {
        super(5, continuation);
        this.this$0 = notificationIconsInteractor;
        this.$showAmbient = z;
        this.$showLowPriority = z2;
        this.$forceShowHeadsUp = z3;
        this.$showDismissed = z4;
        this.$showRepliedMessages = z5;
        this.$showPulsing = z6;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        NotificationIconsInteractor$filteredNotifSet$1 notificationIconsInteractor$filteredNotifSet$1 = new NotificationIconsInteractor$filteredNotifSet$1(this.this$0, this.$showAmbient, this.$showLowPriority, this.$forceShowHeadsUp, this.$showDismissed, this.$showRepliedMessages, this.$showPulsing, (Continuation) obj5);
        notificationIconsInteractor$filteredNotifSet$1.L$0 = (ActiveNotificationsStore) obj;
        notificationIconsInteractor$filteredNotifSet$1.L$1 = (String) obj2;
        notificationIconsInteractor$filteredNotifSet$1.L$2 = (String) obj3;
        notificationIconsInteractor$filteredNotifSet$1.Z$0 = zBooleanValue;
        return notificationIconsInteractor$filteredNotifSet$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActiveNotificationsStore activeNotificationsStore = (ActiveNotificationsStore) this.L$0;
        String str = (String) this.L$1;
        String str2 = (String) this.L$2;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(activeNotificationsStore.renderList);
        NotificationIconsInteractor notificationIconsInteractor = this.this$0;
        boolean z2 = this.$showAmbient;
        boolean z3 = this.$showLowPriority;
        boolean z4 = this.$forceShowHeadsUp;
        boolean z5 = this.$showDismissed;
        boolean z6 = this.$showRepliedMessages;
        boolean z7 = this.$showPulsing;
        NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0 = new NotificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0();
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$0 = activeNotificationsStore;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$1 = notificationIconsInteractor;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$2 = z2;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$3 = z3;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$4 = z4;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$5 = z5;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$6 = z6;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$7 = z7;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$8 = str;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$9 = str2;
        notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0.f$10 = z;
        VarHandle.storeStoreFence();
        return SequencesKt.toSet(SequencesKt.mapNotNull(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, notificationIconsInteractor$filteredNotifSet$1$$ExternalSyntheticLambda0));
    }
}
