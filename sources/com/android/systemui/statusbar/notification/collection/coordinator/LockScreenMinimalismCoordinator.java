package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockScreenMinimalismCoordinator implements Coordinator, Dumpable {
    public static final long HEADS_UP_SEEN_TIMEOUT;
    public static final long SHADE_VISIBLE_SEEN_TIMEOUT;
    public LockScreenMinimalismCoordinator$collectionListener$1 collectionListener;
    public DumpManager dumpManager;
    public HeadsUpNotificationInteractor headsUpInteractor;
    public boolean isShadeVisible;
    public LockScreenMinimalismCoordinatorLogger logger;
    public boolean minimalismEnabled;
    public CoroutineScope scope;
    public SeenNotificationsInteractor seenNotificationsInteractor;
    public ShadeInteractor shadeInteractor;
    public StatusBarStateController statusBarStateController;
    public LockScreenMinimalismCoordinator$topUnseenSectioner$1 topOngoingSectioner;
    public LockScreenMinimalismCoordinator$topUnseenSectioner$1 topUnseenSectioner;
    public LockScreenMinimalismCoordinator$unseenNotifPromoter$1 unseenNotifPromoter;
    public Set unseenNotifications;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeTransformGroupsListener {
        public /* synthetic */ LockScreenMinimalismCoordinator $tmp0;

        /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0] */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
        public final void onBeforeTransformGroups(List list) {
            Object next;
            Object next2;
            LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.$tmp0;
            SeenNotificationsInteractor seenNotificationsInteractor = lockScreenMinimalismCoordinator.seenNotificationsInteractor;
            if (lockScreenMinimalismCoordinator.minimalismEnabled) {
                final int i = 1;
                if (lockScreenMinimalismCoordinator.statusBarStateController.getState() != 1) {
                    seenNotificationsInteractor.notificationListRepository.topOngoingNotificationKey.setValue(null);
                    seenNotificationsInteractor.notificationListRepository.topUnseenNotificationKey.setValue(null);
                    return;
                }
                final int i2 = 0;
                FilteringSequence filteringSequenceFilter = SequencesKt.filter(SequencesKt.flatMapIterable(CollectionsKt.asSequence(list), new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i2) {
                            case 0:
                                PipelineEntry pipelineEntry = (PipelineEntry) obj;
                                if (pipelineEntry instanceof NotificationEntry) {
                                    return Collections.singletonList(pipelineEntry);
                                }
                                if (pipelineEntry instanceof GroupEntry) {
                                    return ((GroupEntry) pipelineEntry).mUnmodifiableChildren;
                                }
                                if (pipelineEntry instanceof BundleEntry) {
                                    return EmptyList.INSTANCE;
                                }
                                throw new IllegalStateException(("unhandled type of " + pipelineEntry).toString());
                            case 1:
                                return Boolean.valueOf(((NotificationEntry) obj).mRanking.getImportance() >= 3);
                            default:
                                return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                        }
                    }
                }), new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i) {
                            case 0:
                                PipelineEntry pipelineEntry = (PipelineEntry) obj;
                                if (pipelineEntry instanceof NotificationEntry) {
                                    return Collections.singletonList(pipelineEntry);
                                }
                                if (pipelineEntry instanceof GroupEntry) {
                                    return ((GroupEntry) pipelineEntry).mUnmodifiableChildren;
                                }
                                if (pipelineEntry instanceof BundleEntry) {
                                    return EmptyList.INSTANCE;
                                }
                                throw new IllegalStateException(("unhandled type of " + pipelineEntry).toString());
                            case 1:
                                return Boolean.valueOf(((NotificationEntry) obj).mRanking.getImportance() >= 3);
                            default:
                                return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                        }
                    }
                });
                final int i3 = 2;
                FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) SequencesKt.filter(filteringSequenceFilter, new Function1() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i3) {
                            case 0:
                                PipelineEntry pipelineEntry = (PipelineEntry) obj;
                                if (pipelineEntry instanceof NotificationEntry) {
                                    return Collections.singletonList(pipelineEntry);
                                }
                                if (pipelineEntry instanceof GroupEntry) {
                                    return ((GroupEntry) pipelineEntry).mUnmodifiableChildren;
                                }
                                if (pipelineEntry instanceof BundleEntry) {
                                    return EmptyList.INSTANCE;
                                }
                                throw new IllegalStateException(("unhandled type of " + pipelineEntry).toString());
                            case 1:
                                return Boolean.valueOf(((NotificationEntry) obj).mRanking.getImportance() >= 3);
                            default:
                                return Boolean.valueOf(ColorizedFgsCoordinator.isRichOngoing((NotificationEntry) obj));
                        }
                    }
                }).iterator();
                if (anonymousClass1.hasNext()) {
                    next = anonymousClass1.next();
                    if (anonymousClass1.hasNext()) {
                        int rank = ((NotificationEntry) next).mRanking.getRank();
                        do {
                            Object next3 = anonymousClass1.next();
                            int rank2 = ((NotificationEntry) next3).mRanking.getRank();
                            if (rank > rank2) {
                                next = next3;
                                rank = rank2;
                            }
                        } while (anonymousClass1.hasNext());
                    }
                } else {
                    next = null;
                }
                NotificationEntry notificationEntry = (NotificationEntry) next;
                seenNotificationsInteractor.notificationListRepository.topOngoingNotificationKey.setValue(notificationEntry != null ? notificationEntry.key : null);
                LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 = new LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(i2);
                lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3.f$0 = lockScreenMinimalismCoordinator;
                VarHandle.storeStoreFence();
                FilteringSequence.AnonymousClass1 anonymousClass12 = (FilteringSequence.AnonymousClass1) SequencesKt.filter(filteringSequenceFilter, lockScreenMinimalismCoordinator$$ExternalSyntheticLambda3).iterator();
                if (anonymousClass12.hasNext()) {
                    next2 = anonymousClass12.next();
                    if (anonymousClass12.hasNext()) {
                        int rank3 = ((NotificationEntry) next2).mRanking.getRank();
                        do {
                            Object next4 = anonymousClass12.next();
                            int rank4 = ((NotificationEntry) next4).mRanking.getRank();
                            if (rank3 > rank4) {
                                next2 = next4;
                                rank3 = rank4;
                            }
                        } while (anonymousClass12.hasNext());
                    }
                } else {
                    next2 = null;
                }
                NotificationEntry notificationEntry2 = (NotificationEntry) next2;
                seenNotificationsInteractor.notificationListRepository.topUnseenNotificationKey.setValue(notificationEntry2 != null ? notificationEntry2.key : null);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.LockScreenMinimalismCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockScreenMinimalismCoordinator.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = LockScreenMinimalismCoordinator.this;
                this.label = 1;
                Object objCollectLatest = FlowKt.collectLatest(lockScreenMinimalismCoordinator.seenNotificationsInteractor.isLockScreenNotificationMinimalismEnabled(), new LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(lockScreenMinimalismCoordinator, null), this);
                if (objCollectLatest != coroutineSingletons) {
                    objCollectLatest = unit;
                }
                if (objCollectLatest == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SHADE_VISIBLE_SEEN_TIMEOUT = DurationKt.toDuration(0.25d, durationUnit);
        HEADS_UP_SEEN_TIMEOUT = DurationKt.toDuration(0.75d, durationUnit);
    }

    public static final boolean access$anyEntry(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, PipelineEntry pipelineEntry, Function1 function1) {
        if (!(pipelineEntry instanceof ListEntry)) {
            return false;
        }
        if (((Boolean) function1.invoke(((ListEntry) pipelineEntry).getRepresentativeEntry())).booleanValue()) {
            return true;
        }
        if (!(pipelineEntry instanceof GroupEntry)) {
            return false;
        }
        List list = ((GroupEntry) pipelineEntry).mUnmodifiableChildren;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.unseenNotifPromoter);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(anonymousClass1);
        notifPipeline.addCollectionListener(this.collectionListener);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
        this.dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        ActiveNotificationListRepository activeNotificationListRepository = this.seenNotificationsInteractor.notificationListRepository;
        indentingPrintWriterAsIndenting.append("SeenNotificationsInteractor").println(":");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.print("hasFilteredOutSeenNotifications", activeNotificationListRepository.hasFilteredOutSeenNotifications.getValue());
            indentingPrintWriterAsIndenting.print("topOngoingNotificationKey", activeNotificationListRepository.topOngoingNotificationKey.getValue());
            indentingPrintWriterAsIndenting.print("topUnseenNotificationKey", activeNotificationListRepository.topUnseenNotificationKey.getValue());
            indentingPrintWriterAsIndenting.decreaseIndent();
            Set set = this.unseenNotifications;
            indentingPrintWriterAsIndenting.append("unseen notifications").append((CharSequence) ": ").println(set.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    indentingPrintWriterAsIndenting.println(((NotificationEntry) it.next()).key);
                }
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ void getUnseenNotifPromoter$annotations() {
    }
}
