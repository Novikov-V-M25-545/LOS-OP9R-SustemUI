package com.android.systemui.shade;

import android.os.Trace;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import dagger.Lazy;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseShadeControllerImpl implements ShadeController {
    public final Lazy assistManagerLazy;
    public final CommandQueue commandQueue;
    public final StatusBarKeyguardViewManager keyguardViewController;
    public StatusBarNotificationPresenter notifPresenter;
    public final NotificationShadeWindowController notificationShadeWindowController;
    public final ArrayList postCollapseActions = new ArrayList();

    public BaseShadeControllerImpl(CommandQueue commandQueue, StatusBarKeyguardViewManager statusBarKeyguardViewManager, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy) {
        this.commandQueue = commandQueue;
        this.keyguardViewController = statusBarKeyguardViewManager;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.assistManagerLazy = lazy;
    }

    public final void animateExpandQs$1() {
        if (isShadeEnabled()) {
            expandToQs();
        }
    }

    public final void animateExpandShade() {
        if (isShadeEnabled()) {
            expandToNotifications();
        }
    }

    public abstract void expandToNotifications();

    public abstract void expandToQs();

    public final void onClosingFinished() {
        runPostCollapseActions();
        StatusBarNotificationPresenter statusBarNotificationPresenter = this.notifPresenter;
        if (statusBarNotificationPresenter == null) {
            statusBarNotificationPresenter = null;
        }
        if (statusBarNotificationPresenter.mPanelExpansionInteractor.isFullyCollapsed()) {
            return;
        }
        ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).setNotificationShadeFocusable(true);
    }

    public final void runPostCollapseActions() {
        ArrayList arrayList = new ArrayList(this.postCollapseActions);
        this.postCollapseActions.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        KeyguardViewMediator.AnonymousClass5 anonymousClass5 = this.keyguardViewController.mViewMediatorCallback;
        anonymousClass5.getClass();
        Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#readyForKeyguardDone");
        KeyguardViewMediator keyguardViewMediator = anonymousClass5.this$0;
        int i2 = keyguardViewMediator.mKeyguardDonePendingForUser;
        if (i2 != -10000) {
            keyguardViewMediator.mKeyguardDonePendingForUser = -10000;
            KeyguardViewMediator.m2317$$Nest$mtryKeyguardDone(keyguardViewMediator, i2);
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.CoreStartable
    public void start() {
    }
}
