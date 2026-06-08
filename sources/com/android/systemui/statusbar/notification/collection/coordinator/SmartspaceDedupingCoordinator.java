package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.smartspace.SmartspaceTarget;
import android.os.Parcelable;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator implements Coordinator {
    public SystemClock clock;
    public SmartspaceDedupingCoordinator$collectionListener$1 collectionListener;
    public DelayableExecutor executor;
    public SmartspaceDedupingCoordinator$filter$1 filter;
    public boolean isOnLockscreen;
    public NotifPipeline notifPipeline;
    public LockscreenSmartspaceController smartspaceController;
    public StatusBarStateControllerImpl statusBarStateController;
    public SmartspaceDedupingCoordinator$statusBarStateListener$1 statusBarStateListener;
    public Map trackedSmartspaceTargets;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.SmartspaceDedupingCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements BcSmartspaceDataPlugin.SmartspaceTargetListener {
        public /* synthetic */ SmartspaceDedupingCoordinator $tmp0;

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceTargetListener
        public final void onSmartspaceTargetsUpdated(List list) {
            ExecutorImpl.ExecutionToken executionToken;
            String sourceNotificationKey;
            SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.$tmp0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map map = smartspaceDedupingCoordinator.trackedSmartspaceTargets;
            Iterator it = list.iterator();
            boolean zUpdateFilterStatus = false;
            if (it.hasNext()) {
                SmartspaceTarget smartspaceTarget = (Parcelable) it.next();
                SmartspaceTarget smartspaceTarget2 = smartspaceTarget instanceof SmartspaceTarget ? smartspaceTarget : null;
                if (smartspaceTarget2 != null && (sourceNotificationKey = smartspaceTarget2.getSourceNotificationKey()) != null) {
                    Object obj = map.get(sourceNotificationKey);
                    Object obj2 = obj;
                    if (obj == null) {
                        TrackedSmartspaceTarget trackedSmartspaceTarget = new TrackedSmartspaceTarget();
                        trackedSmartspaceTarget.key = sourceNotificationKey;
                        VarHandle.storeStoreFence();
                        obj2 = trackedSmartspaceTarget;
                    }
                    TrackedSmartspaceTarget trackedSmartspaceTarget2 = (TrackedSmartspaceTarget) obj2;
                    linkedHashMap.put(sourceNotificationKey, trackedSmartspaceTarget2);
                    zUpdateFilterStatus = smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget2);
                }
            }
            for (String str : map.keySet()) {
                if (!linkedHashMap.containsKey(str)) {
                    TrackedSmartspaceTarget trackedSmartspaceTarget3 = (TrackedSmartspaceTarget) map.get(str);
                    if (trackedSmartspaceTarget3 != null && (executionToken = trackedSmartspaceTarget3.cancelTimeoutRunnable) != null) {
                        executionToken.run();
                    }
                    zUpdateFilterStatus = true;
                }
            }
            if (zUpdateFilterStatus) {
                smartspaceDedupingCoordinator.filter.invalidateList("onNewSmartspaceTargets");
            }
            smartspaceDedupingCoordinator.trackedSmartspaceTargets = linkedHashMap;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        SmartspaceDedupingCoordinator$filter$1 smartspaceDedupingCoordinator$filter$1 = this.filter;
        notifPipeline.addPreGroupFilter(smartspaceDedupingCoordinator$filter$1);
        notifPipeline.addCollectionListener(this.collectionListener);
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.statusBarStateController;
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) this.statusBarStateListener);
        LockscreenSmartspaceController lockscreenSmartspaceController = this.smartspaceController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        lockscreenSmartspaceController.execution.assertIsMainThread();
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = lockscreenSmartspaceController.plugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.registerListener(anonymousClass1);
        }
        int i = statusBarStateControllerImpl.mState;
        boolean z = this.isOnLockscreen;
        boolean z2 = i == 1;
        this.isOnLockscreen = z2;
        if (z2 != z) {
            smartspaceDedupingCoordinator$filter$1.invalidateList("recordStatusBarState: ".concat(StatusBarState.toString(i)));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean updateFilterStatus(TrackedSmartspaceTarget trackedSmartspaceTarget) {
        SystemClock systemClock = this.clock;
        boolean z = trackedSmartspaceTarget.shouldFilter;
        NotificationEntry entry = this.notifPipeline.mNotifCollection.getEntry(trackedSmartspaceTarget.key);
        if (entry != null) {
            SystemClockImpl systemClockImpl = (SystemClockImpl) systemClock;
            systemClockImpl.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long lastAudiblyAlertedMillis = entry.mRanking.getLastAudiblyAlertedMillis();
            long j = SmartspaceDedupingCoordinatorKt.ALERT_WINDOW;
            long j2 = lastAudiblyAlertedMillis + j;
            if (j2 != trackedSmartspaceTarget.alertExceptionExpires && j2 > jCurrentTimeMillis) {
                ExecutorImpl.ExecutionToken executionToken = trackedSmartspaceTarget.cancelTimeoutRunnable;
                if (executionToken != null) {
                    executionToken.run();
                }
                trackedSmartspaceTarget.alertExceptionExpires = j2;
                DelayableExecutor delayableExecutor = this.executor;
                SmartspaceDedupingCoordinator$updateAlertException$1 smartspaceDedupingCoordinator$updateAlertException$1 = new SmartspaceDedupingCoordinator$updateAlertException$1();
                smartspaceDedupingCoordinator$updateAlertException$1.$target = trackedSmartspaceTarget;
                smartspaceDedupingCoordinator$updateAlertException$1.this$0 = this;
                smartspaceDedupingCoordinator$updateAlertException$1.$entry = entry;
                VarHandle.storeStoreFence();
                trackedSmartspaceTarget.cancelTimeoutRunnable = delayableExecutor.executeDelayed(smartspaceDedupingCoordinator$updateAlertException$1, j2 - jCurrentTimeMillis);
            }
            systemClockImpl.getClass();
            trackedSmartspaceTarget.shouldFilter = !(System.currentTimeMillis() - entry.mRanking.getLastAudiblyAlertedMillis() <= j);
        }
        return trackedSmartspaceTarget.shouldFilter != z && this.isOnLockscreen;
    }
}
