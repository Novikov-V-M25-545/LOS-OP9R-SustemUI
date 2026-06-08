package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.core.os.CancellationSignal;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipUiEvent;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener;
import com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinderLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionLogger;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator implements Coordinator {
    public CoroutineScope applicationScope;
    public HeadsUpCoordinator$mActionPressListener$1 mActionPressListener;
    public NotifCollection$$ExternalSyntheticLambda12 mEndLifetimeExtension;
    public ArrayMap mEntriesBindingUntil;
    public ArrayMap mEntriesUpdateTimes;
    public DelayableExecutor mExecutor;
    public ArrayMap mFSIUpdateCandidates;
    public HeadsUpManager mHeadsUpManager;
    public HeadsUpViewBinder mHeadsUpViewBinder;
    public VisualInterruptionDecisionLogger mInterruptLogger;
    public LaunchFullScreenIntentProvider mLaunchFullScreenIntentProvider;
    public HeadsUpCoordinator$mLifetimeExtender$1 mLifetimeExtender;
    public HeadsUpCoordinatorLogger mLogger;
    public HeadsUpCoordinator$mNotifCollectionListener$1 mNotifCollectionListener;
    public NotifPipeline mNotifPipeline;
    public HeadsUpCoordinator$mNotifPromoter$1 mNotifPromoter;
    public ArrayMap mNotifsExtendingLifetime;
    public long mNow;
    public HeadsUpCoordinator$mOnHeadsUpChangedListener$1 mOnHeadsUpChangedListener;
    public LinkedHashMap mPostedEntries;
    public NotificationRemoteInputManager mRemoteInputManager;
    public SystemClock mSystemClock;
    public VisualInterruptionDecisionProvider mVisualInterruptionDecisionProvider;
    public NotifCollection notifCollection;
    public NotificationActionClickManager notificationActionClickManager;
    public HeadsUpCoordinator$sectioner$1 sectioner;
    public StatusBarChipsUiEventLogger statusBarChipsUiEventLogger;
    public StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PostedEntry {
        public final NotificationEntry entry;
        public boolean isBinding;
        public boolean isHeadsUpEntry;
        public final boolean isPinnedByUser;
        public final String key;
        public boolean shouldHeadsUpAgain;
        public boolean shouldHeadsUpEver;
        public final boolean wasAdded;
        public boolean wasUpdated;

        public PostedEntry(NotificationEntry notificationEntry, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
            this.entry = notificationEntry;
            this.wasAdded = z;
            this.wasUpdated = z2;
            this.shouldHeadsUpEver = z3;
            this.shouldHeadsUpAgain = z4;
            this.isPinnedByUser = z5;
            this.isHeadsUpEntry = z6;
            this.isBinding = z7;
            this.key = notificationEntry.key;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PostedEntry)) {
                return false;
            }
            PostedEntry postedEntry = (PostedEntry) obj;
            return Intrinsics.areEqual(this.entry, postedEntry.entry) && this.wasAdded == postedEntry.wasAdded && this.wasUpdated == postedEntry.wasUpdated && this.shouldHeadsUpEver == postedEntry.shouldHeadsUpEver && this.shouldHeadsUpAgain == postedEntry.shouldHeadsUpAgain && this.isPinnedByUser == postedEntry.isPinnedByUser && this.isHeadsUpEntry == postedEntry.isHeadsUpEntry && this.isBinding == postedEntry.isBinding;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isBinding) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(this.entry.hashCode() * 31, 31, this.wasAdded), 31, this.wasUpdated), 31, this.shouldHeadsUpEver), 31, this.shouldHeadsUpAgain), 31, this.isPinnedByUser), 31, this.isHeadsUpEntry);
        }

        public final String toString() {
            boolean z = this.wasUpdated;
            boolean z2 = this.shouldHeadsUpEver;
            boolean z3 = this.shouldHeadsUpAgain;
            boolean z4 = this.isHeadsUpEntry;
            boolean z5 = this.isBinding;
            StringBuilder sb = new StringBuilder("PostedEntry(entry=");
            sb.append(this.entry);
            sb.append(", wasAdded=");
            sb.append(this.wasAdded);
            sb.append(", wasUpdated=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", shouldHeadsUpEver=", ", shouldHeadsUpAgain=", sb, z, z2);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isPinnedByUser=", ", isHeadsUpEntry=", sb, z3, this.isPinnedByUser);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isBinding=", ")", sb, z4, z5);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OnBeforeTransformGroupsListener {
        public /* synthetic */ HeadsUpCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeTransformGroupsListener
        public final void onBeforeTransformGroups(List list) {
            HeadsUpCoordinator headsUpCoordinator = this.this$0;
            ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
            headsUpCoordinator.mNow = System.currentTimeMillis();
            if (headsUpCoordinator.mPostedEntries.isEmpty()) {
                return;
            }
            HeadsUpManager headsUpManager = headsUpCoordinator.mHeadsUpManager;
            HeadsUpCoordinator$$ExternalSyntheticLambda0 headsUpCoordinator$$ExternalSyntheticLambda0 = new HeadsUpCoordinator$$ExternalSyntheticLambda0(0);
            headsUpCoordinator$$ExternalSyntheticLambda0.f$0 = headsUpCoordinator;
            VarHandle.storeStoreFence();
            HeadsUpCoordinatorKt.access$modifyHuns(headsUpManager, headsUpCoordinator$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ HeadsUpCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            HeadsUpCoordinator headsUpCoordinator = this.$tmp0;
            HeadsUpManager headsUpManager = headsUpCoordinator.mHeadsUpManager;
            HeadsUpCoordinator$$ExternalSyntheticLambda1 headsUpCoordinator$$ExternalSyntheticLambda1 = new HeadsUpCoordinator$$ExternalSyntheticLambda1();
            headsUpCoordinator$$ExternalSyntheticLambda1.f$0 = headsUpCoordinator;
            headsUpCoordinator$$ExternalSyntheticLambda1.f$1 = list;
            VarHandle.storeStoreFence();
            HeadsUpCoordinatorKt.access$modifyHuns(headsUpManager, headsUpCoordinator$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$attach$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ HeadsUpCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ChipsVisibilityModel chipsVisibilityModel;
                MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel;
                List list;
                String str = (String) obj;
                HeadsUpCoordinator headsUpCoordinator = this.this$0;
                StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = headsUpCoordinator.statusBarChipsUiEventLogger;
                LogBuffer logBuffer = headsUpCoordinator.mLogger.buffer;
                NotificationEntry entry = headsUpCoordinator.notifCollection.getEntry(str);
                if (entry == null) {
                    LogMessage logMessageObtain = logBuffer.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(3), null);
                    ((LogMessageImpl) logMessageObtain).str1 = str;
                    logBuffer.commit(logMessageObtain);
                } else {
                    boolean zIsHeadsUpEntry = ((HeadsUpManagerImpl) headsUpCoordinator.mHeadsUpManager).isHeadsUpEntry(entry.key);
                    if (zIsHeadsUpEntry) {
                        InstanceId instanceId = entry.mSbn.getInstanceId();
                        UiEventLogger uiEventLogger = statusBarChipsUiEventLogger.logger;
                        StatusBarChipUiEvent statusBarChipUiEvent = StatusBarChipUiEvent.STATUS_BAR_CHIP_TAP_TO_HIDE;
                        uiEventLogger.log(statusBarChipUiEvent, instanceId);
                        int id = statusBarChipUiEvent.getId();
                        int iAccess$chipTypeValue = StatusBarChipsUiEventLogger.Companion.access$chipTypeValue(str);
                        int size = 0;
                        int id2 = instanceId != null ? instanceId.getId() : 0;
                        StateFlow stateFlow = statusBarChipsUiEventLogger.chipsFlow;
                        if (stateFlow != null && (chipsVisibilityModel = (ChipsVisibilityModel) stateFlow.getValue()) != null && (multipleOngoingActivityChipsModel = chipsVisibilityModel.chips) != null && (list = multipleOngoingActivityChipsModel.active) != null) {
                            size = list.size();
                        }
                        SysUiStatsLog.write(id, iAccess$chipTypeValue, id2, size, statusBarChipsUiEventLogger.getChipRank(str));
                    } else {
                        statusBarChipsUiEventLogger.logChipTapToShow(entry.mSbn.getInstanceId(), str);
                    }
                    boolean z = !zIsHeadsUpEntry;
                    PostedEntry postedEntry = new PostedEntry(entry, false, false, z, z, true, zIsHeadsUpEntry, headsUpCoordinator.isEntryBinding(entry));
                    if (zIsHeadsUpEntry) {
                        LogMessage logMessageObtain2 = logBuffer.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(4), null);
                        ((LogMessageImpl) logMessageObtain2).str1 = str;
                        logBuffer.commit(logMessageObtain2);
                    } else {
                        LogMessage logMessageObtain3 = logBuffer.obtain("HeadsUpCoordinator", LogLevel.DEBUG, new HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0(5), null);
                        ((LogMessageImpl) logMessageObtain3).str1 = str;
                        logBuffer.commit(logMessageObtain3);
                    }
                    DelayableExecutor delayableExecutor = headsUpCoordinator.mExecutor;
                    HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1 headsUpCoordinator$onPromotedNotificationChipTapEvent$1 = new HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1();
                    headsUpCoordinator$onPromotedNotificationChipTapEvent$1.this$0 = headsUpCoordinator;
                    headsUpCoordinator$onPromotedNotificationChipTapEvent$1.$entry = entry;
                    headsUpCoordinator$onPromotedNotificationChipTapEvent$1.$posted = postedEntry;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(headsUpCoordinator$onPromotedNotificationChipTapEvent$1);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HeadsUpCoordinator.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HeadsUpCoordinator headsUpCoordinator = HeadsUpCoordinator.this;
                ReadonlySharedFlow readonlySharedFlow = headsUpCoordinator.statusBarNotificationChipsInteractor.promotedNotificationChipTapEvent;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = headsUpCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlySharedFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator$bindForAsyncHeadsUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class C07891 {
        public /* synthetic */ HeadsUpCoordinator $tmp0;
    }

    public static final void access$endNotifLifetimeExtensionIfExtended(HeadsUpCoordinator headsUpCoordinator, NotificationEntry notificationEntry) {
        if (headsUpCoordinator.mNotifsExtendingLifetime.containsKey(notificationEntry)) {
            Runnable runnable = (Runnable) headsUpCoordinator.mNotifsExtendingLifetime.remove(notificationEntry);
            if (runnable != null) {
                runnable.run();
            }
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = headsUpCoordinator.mEndLifetimeExtension;
            if (notifCollection$$ExternalSyntheticLambda12 != null) {
                notifCollection$$ExternalSyntheticLambda12.onEndLifetimeExtension(headsUpCoordinator.mLifetimeExtender, notificationEntry);
            }
        }
    }

    public static final boolean access$isGoingToShowHunNoRetract(HeadsUpCoordinator headsUpCoordinator, PipelineEntry pipelineEntry) {
        PostedEntry postedEntry = (PostedEntry) headsUpCoordinator.mPostedEntries.get(pipelineEntry.key);
        if (postedEntry == null) {
            return headsUpCoordinator.isAttemptingToShowHun(pipelineEntry);
        }
        if (postedEntry.isHeadsUpEntry || postedEntry.isBinding) {
            return true;
        }
        if (postedEntry.shouldHeadsUpEver) {
            return postedEntry.wasAdded || postedEntry.shouldHeadsUpAgain;
        }
        return false;
    }

    public final void addForFSIReconsideration(NotificationEntry notificationEntry, long j) {
        this.mFSIUpdateCandidates.put(notificationEntry.key, Long.valueOf(j));
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mNotifPipeline = notifPipeline;
        ((HeadsUpManagerImpl) this.mHeadsUpManager).addListener(this.mOnHeadsUpChangedListener);
        notifPipeline.addCollectionListener(this.mNotifCollectionListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeTransformGroupsListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass2);
        notifPipeline.addPromoter(this.mNotifPromoter);
        notifPipeline.addNotificationLifetimeExtender(this.mLifetimeExtender);
        NotificationActionClickManager notificationActionClickManager = this.notificationActionClickManager;
        notificationActionClickManager.actionClickListeners.addIfAbsent(this.mActionPressListener);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass3(null), 3);
    }

    public final void bindForAsyncHeadsUp(PostedEntry postedEntry) {
        boolean z = postedEntry.isPinnedByUser;
        this.mEntriesBindingUntil.put(postedEntry.key, Long.valueOf(this.mNow + 1000));
        HeadsUpViewBinder headsUpViewBinder = this.mHeadsUpViewBinder;
        NotificationEntry notificationEntry = postedEntry.entry;
        C07891 c07891 = new C07891();
        c07891.$tmp0 = this;
        VarHandle.storeStoreFence();
        RowContentBindStage rowContentBindStage = headsUpViewBinder.mStage;
        ((RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry)).requireContentViews(4);
        HeadsUpViewBinder$$ExternalSyntheticLambda1 headsUpViewBinder$$ExternalSyntheticLambda1 = new HeadsUpViewBinder$$ExternalSyntheticLambda1();
        headsUpViewBinder$$ExternalSyntheticLambda1.f$0 = headsUpViewBinder;
        headsUpViewBinder$$ExternalSyntheticLambda1.f$1 = notificationEntry;
        headsUpViewBinder$$ExternalSyntheticLambda1.f$2 = c07891;
        headsUpViewBinder$$ExternalSyntheticLambda1.f$3 = z;
        VarHandle.storeStoreFence();
        CancellationSignal cancellationSignalRequestRebind = rowContentBindStage.requestRebind(notificationEntry, headsUpViewBinder$$ExternalSyntheticLambda1);
        headsUpViewBinder.abortBindCallback(notificationEntry);
        LogBuffer logBuffer = headsUpViewBinder.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpViewBinder", LogLevel.INFO, new HeadsUpViewBinderLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        ((ArrayMap) headsUpViewBinder.mOngoingBindCallbacks).put(notificationEntry, cancellationSignalRequestRebind);
    }

    public final void cancelHeadsUpBind(NotificationEntry notificationEntry) {
        this.mEntriesBindingUntil.remove(notificationEntry.key);
        this.mHeadsUpViewBinder.abortBindCallback(notificationEntry);
    }

    public final void handlePostedEntry(PostedEntry postedEntry, HunMutatorImpl hunMutatorImpl, String str) {
        boolean z = postedEntry.wasAdded;
        NotificationEntry notificationEntry = postedEntry.entry;
        String str2 = postedEntry.key;
        boolean z2 = postedEntry.isPinnedByUser;
        if (z) {
            if (postedEntry.shouldHeadsUpEver) {
                bindForAsyncHeadsUp(postedEntry);
                return;
            }
            return;
        }
        boolean z3 = postedEntry.isHeadsUpEntry;
        if (!z3 && !postedEntry.isBinding) {
            if (postedEntry.shouldHeadsUpEver && postedEntry.shouldHeadsUpAgain) {
                bindForAsyncHeadsUp(postedEntry);
                return;
            }
            return;
        }
        if (postedEntry.shouldHeadsUpEver) {
            if (z3) {
                ((HeadsUpManagerImpl) hunMutatorImpl.headsUpManager).updateNotification(str2, postedEntry.shouldHeadsUpAgain ? z2 ? PinnedStatus.PinnedByUser : PinnedStatus.PinnedBySystem : PinnedStatus.NotPinned);
            }
        } else {
            if (!z3) {
                cancelHeadsUpBind(notificationEntry);
                return;
            }
            if (!z2) {
                if (!((HeadsUpManagerImpl) this.mHeadsUpManager).canRemoveImmediately(notificationEntry.key)) {
                    return;
                }
            }
            hunMutatorImpl.getClass();
            hunMutatorImpl.deferred.add(new Pair(str2, Boolean.TRUE));
        }
    }

    public final boolean isAttemptingToShowHun(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ExpandableNotificationRow expandableNotificationRow;
        if (((HeadsUpManagerImpl) this.mHeadsUpManager).isHeadsUpEntry(pipelineEntry.key) || isEntryBinding(pipelineEntry)) {
            return true;
        }
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        return (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (expandableNotificationRow = representativeEntry.row) == null) ? false : expandableNotificationRow.mHeadsupDisappearRunning;
    }

    public final boolean isEntryBinding(PipelineEntry pipelineEntry) {
        Long l = (Long) this.mEntriesBindingUntil.get(pipelineEntry.key);
        return l != null && l.longValue() >= this.mNow;
    }

    public final void setUpdateTime(NotificationEntry notificationEntry, long j) {
        this.mEntriesUpdateTimes.put(notificationEntry.key, Long.valueOf(j));
    }
}
