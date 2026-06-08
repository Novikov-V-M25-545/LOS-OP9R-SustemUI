package com.android.systemui.wmshell;

import android.os.Trace;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProviderImpl;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionType;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda14;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda6;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                Set set = (Set) this.f$1;
                BubbleController$$ExternalSyntheticLambda6 bubbleController$$ExternalSyntheticLambda6 = (BubbleController$$ExternalSyntheticLambda6) this.f$2;
                anonymousClass5.getClass();
                ArrayList arrayList = new ArrayList();
                BubblesManager bubblesManager = anonymousClass5.this$0;
                for (NotificationEntry notificationEntry : ((NotifPipeline) bubblesManager.mCommonNotifCollection).getAllNotifs()) {
                    if (((NotificationLockscreenUserManagerImpl) bubblesManager.mNotifUserManager).isCurrentProfile(notificationEntry.mSbn.getUserId()) && set.contains(notificationEntry.key)) {
                        VisualInterruptionDecisionProviderImpl visualInterruptionDecisionProviderImpl = (VisualInterruptionDecisionProviderImpl) bubblesManager.mVisualInterruptionDecisionProvider;
                        visualInterruptionDecisionProviderImpl.getClass();
                        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                        if (zIsTagEnabled) {
                            Trace.traceBegin(4096L, "VisualInterruptionDecisionProviderImpl#makeAndLogBubbleDecision");
                        }
                        try {
                            if (!visualInterruptionDecisionProviderImpl.started) {
                                throw new IllegalStateException("Check failed.");
                            }
                            VisualInterruptionType visualInterruptionType = VisualInterruptionType.BUBBLE;
                            VisualInterruptionDecisionProviderImpl.LoggableDecision loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkConditions(visualInterruptionType);
                            if (loggableDecisionCheckConditions == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkFilters(visualInterruptionType, notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressInterruptions(notificationEntry)) == null && (loggableDecisionCheckConditions = visualInterruptionDecisionProviderImpl.checkSuppressAwakeInterruptions()) == null) {
                                loggableDecisionCheckConditions = VisualInterruptionDecisionProviderImpl.LoggableDecision.unsuppressed;
                            }
                            visualInterruptionDecisionProviderImpl.logDecision(visualInterruptionType, notificationEntry, loggableDecisionCheckConditions);
                            if (loggableDecisionCheckConditions.decision.shouldInterrupt && notificationEntry.isBubble()) {
                                arrayList.add(bubblesManager.notifToBubbleEntry(notificationEntry));
                            }
                        } finally {
                            if (zIsTagEnabled) {
                                Trace.traceEnd(4096L);
                            }
                        }
                    }
                }
                bubbleController$$ExternalSyntheticLambda6.accept(arrayList);
                return;
            default:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                String str = (String) this.f$1;
                BubbleController$$ExternalSyntheticLambda14 bubbleController$$ExternalSyntheticLambda14 = (BubbleController$$ExternalSyntheticLambda14) this.f$2;
                BubblesManager bubblesManager2 = anonymousClass52.this$0;
                NotificationEntry entry = ((NotifPipeline) bubblesManager2.mCommonNotifCollection).mNotifCollection.getEntry(str);
                bubbleController$$ExternalSyntheticLambda14.accept(entry == null ? null : bubblesManager2.notifToBubbleEntry(entry));
                return;
        }
    }
}
