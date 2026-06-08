package com.android.systemui.statusbar.phone.ongoingcall;

import android.app.IActivityManager;
import android.app.UidObserver;
import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.gesture.SwipeStatusBarAwayGestureHandler;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.data.repository.OngoingCallRepository;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingCallController implements CallbackController, CoreStartable {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final LogBuffer logger;
    public final StatusBarModeRepositoryStore statusBarModeRepository;
    public final CallAppUidObserver uidObserver;

    public OngoingCallController(CoroutineScope coroutineScope, Context context, OngoingCallRepository ongoingCallRepository, ActiveNotificationsInteractor activeNotificationsInteractor, Executor executor, IActivityManager iActivityManager, DumpManager dumpManager, StatusBarWindowControllerStore statusBarWindowControllerStore, SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler, StatusBarModeRepositoryStore statusBarModeRepositoryStore, LogBuffer logBuffer) {
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.statusBarModeRepository = statusBarModeRepositoryStore;
        this.logger = logBuffer;
        new ArrayList();
        this.uidObserver = new CallAppUidObserver();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.status_bar_chips_modernization is enabled.");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Active call notification: null");
        this.uidObserver.getClass();
        printWriter.println("Call app visible: false");
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.status_bar_chips_modernization is enabled.");
    }

    public final Unit tearDownChipView() {
        return null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CallAppUidObserver extends UidObserver {
        public CallAppUidObserver() {
        }

        public final void onUidStateChanged(int i, int i2, long j, int i3) {
        }
    }
}
