package com.android.systemui.communal.smartspace;

import android.app.smartspace.SmartspaceConfig;
import android.app.smartspace.SmartspaceManager;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTargetEvent;
import android.util.Log;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.smartspace.preconditions.LockscreenPrecondition;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSmartspaceController {
    public final ExecutionImpl execution;
    public final Set listeners;
    public final BcSmartspaceDataPlugin plugin;
    public final LockscreenPrecondition precondition;
    public SmartspaceSession session;
    public final CommunalSmartspaceController$sessionListener$1 sessionListener;
    public final Executor uiExecutor;
    public SmartspaceManager userSmartspaceManager;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.communal.smartspace.CommunalSmartspaceController$connectSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BcSmartspaceDataPlugin.SmartspaceEventDispatcher {
        public /* synthetic */ CommunalSmartspaceController this$0;

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceEventDispatcher
        public final void notifySmartspaceEvent(SmartspaceTargetEvent smartspaceTargetEvent) {
            SmartspaceSession smartspaceSession = this.this$0.session;
            if (smartspaceSession != null) {
                smartspaceSession.notifySmartspaceEvent(smartspaceTargetEvent);
            }
        }
    }

    public CommunalSmartspaceController(UserTracker userTracker, ExecutionImpl executionImpl, Executor executor, LockscreenPrecondition lockscreenPrecondition, Optional optional, Optional optional2) {
        this.userTracker = userTracker;
        this.execution = executionImpl;
        this.uiExecutor = executor;
        this.precondition = lockscreenPrecondition;
        this.plugin = (BcSmartspaceDataPlugin) optional2.orElse(null);
        if (optional.orElse(null) != null) {
            throw new ClassCastException();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.listeners = linkedHashSet;
        CommunalSmartspaceController$preconditionListener$1 communalSmartspaceController$preconditionListener$1 = new CommunalSmartspaceController$preconditionListener$1();
        communalSmartspaceController$preconditionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        synchronized (lockscreenPrecondition.listeners) {
            lockscreenPrecondition.listeners.add(communalSmartspaceController$preconditionListener$1);
        }
        if (this.session != null || linkedHashSet.isEmpty()) {
            SmartspaceSession smartspaceSession = this.session;
            if (smartspaceSession != null) {
                smartspaceSession.requestSmartspaceUpdate();
            }
        } else {
            Log.d("CommunalSmartspaceCtrlr", "Precondition criteria changed. Attempting to connect session.");
            connectSession();
        }
        CommunalSmartspaceController$sessionListener$1 communalSmartspaceController$sessionListener$1 = new CommunalSmartspaceController$sessionListener$1();
        communalSmartspaceController$sessionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sessionListener = communalSmartspaceController$sessionListener$1;
    }

    public final void connectSession() {
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin;
        UserTracker userTracker = this.userTracker;
        if (this.userSmartspaceManager == null) {
            this.userSmartspaceManager = (SmartspaceManager) ((UserTrackerImpl) userTracker).getUserContext().getSystemService(SmartspaceManager.class);
        }
        if (this.userSmartspaceManager == null || (bcSmartspaceDataPlugin = this.plugin) == null || this.session != null || this.listeners.isEmpty()) {
            return;
        }
        LockscreenPrecondition lockscreenPrecondition = this.precondition;
        lockscreenPrecondition.execution.assertIsMainThread();
        if (lockscreenPrecondition.deviceReady) {
            SmartspaceManager smartspaceManager = this.userSmartspaceManager;
            SmartspaceSession smartspaceSessionCreateSmartspaceSession = smartspaceManager != null ? smartspaceManager.createSmartspaceSession(new SmartspaceConfig.Builder(((UserTrackerImpl) userTracker).getUserContext(), BcSmartspaceDataPlugin.UI_SURFACE_GLANCEABLE_HUB).build()) : null;
            Log.d("CommunalSmartspaceCtrlr", "Starting smartspace session for communal");
            if (smartspaceSessionCreateSmartspaceSession != null) {
                smartspaceSessionCreateSmartspaceSession.addOnTargetsAvailableListener(this.uiExecutor, this.sessionListener);
            }
            this.session = smartspaceSessionCreateSmartspaceSession;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            bcSmartspaceDataPlugin.setEventDispatcher(anonymousClass1);
            SmartspaceSession smartspaceSession = this.session;
            if (smartspaceSession != null) {
                smartspaceSession.requestSmartspaceUpdate();
            }
        }
    }
}
