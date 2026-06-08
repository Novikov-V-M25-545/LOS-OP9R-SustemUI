package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OriginalUnseenKeyguardCoordinator implements Coordinator, Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long SEEN_TIMEOUT;
    public OriginalUnseenKeyguardCoordinator$collectionListener$1 collectionListener;
    public DumpManager dumpManager;
    public HeadsUpManager headsUpManager;
    public KeyguardRepositoryImpl keyguardRepository;
    public KeyguardTransitionInteractor keyguardTransitionInteractor;
    public KeyguardCoordinatorLogger logger;
    public CoroutineScope scope;
    public SeenNotificationsInteractor seenNotificationsInteractor;
    public StatusBarStateController statusBarStateController;
    public SharedFlowImpl unseenEntryAdded;
    public SharedFlowImpl unseenEntryRemoved;
    public boolean unseenFilterEnabled;
    public OriginalUnseenKeyguardCoordinator$unseenNotifFilter$1 unseenNotifFilter;
    public Set unseenNotifications;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OriginalUnseenKeyguardCoordinator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = OriginalUnseenKeyguardCoordinator.this;
            this.label = 1;
            Object objCollectLatest = FlowKt.collectLatest(originalUnseenKeyguardCoordinator.seenNotificationsInteractor.isLockScreenShowOnlyUnseenNotificationsEnabled(), new OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2(originalUnseenKeyguardCoordinator, null), this);
            if (objCollectLatest != coroutineSingletons) {
                objCollectLatest = unit;
            }
            return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        SEEN_TIMEOUT = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addFinalizeFilter(this.unseenNotifFilter);
        notifPipeline.addCollectionListener(this.collectionListener);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
        this.dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("notificationListInteractor.hasFilteredOutSeenNotifications.value=" + this.seenNotificationsInteractor.hasFilteredOutSeenNotifications.getValue());
        indentingPrintWriterAsIndenting.println("unseen notifications:");
        indentingPrintWriterAsIndenting.increaseIndent();
        Iterator it = this.unseenNotifications.iterator();
        while (it.hasNext()) {
            indentingPrintWriterAsIndenting.println(((NotificationEntry) it.next()).key);
        }
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public static /* synthetic */ void getUnseenNotifFilter$annotations() {
    }
}
