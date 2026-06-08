package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleCoordinator implements Coordinator {
    public Optional mBubblesManagerOptional;
    public Optional mBubblesOptional;
    public AnonymousClass2 mDismissInterceptor;
    public Set mInterceptedDismissalEntries;
    public AnonymousClass3 mNotifCallback;
    public NotifCollection mNotifCollection;
    public AnonymousClass1 mNotifFilter;
    public NotifPipeline mNotifPipeline;
    public NotifCollection$$ExternalSyntheticLambda12 mOnEndDismissInterception;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ BubbleCoordinator this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 {
        public /* synthetic */ BubbleCoordinator this$0;

        public final void removeNotification(NotificationEntry notificationEntry, DismissedByUserStats dismissedByUserStats) {
            BubbleCoordinator bubbleCoordinator = this.this$0;
            Set set = bubbleCoordinator.mInterceptedDismissalEntries;
            String str = notificationEntry.key;
            if (!set.contains(str)) {
                if (bubbleCoordinator.mNotifPipeline.mNotifCollection.getEntry(str) != null) {
                    bubbleCoordinator.mNotifCollection.dismissNotification(notificationEntry, dismissedByUserStats);
                    return;
                }
                return;
            }
            bubbleCoordinator.mInterceptedDismissalEntries.remove(str);
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = bubbleCoordinator.mOnEndDismissInterception;
            AnonymousClass2 anonymousClass2 = bubbleCoordinator.mDismissInterceptor;
            NotifCollection notifCollection = notifCollection$$ExternalSyntheticLambda12.f$0;
            notifCollection.getClass();
            Assert.isMainThread();
            if (notifCollection.mAttached) {
                notifCollection.checkForReentrantCall();
                if (notificationEntry.mDismissInterceptors.remove(anonymousClass2)) {
                    if (((ArrayList) notificationEntry.mDismissInterceptors).size() > 0) {
                        return;
                    }
                    notifCollection.dismissNotification(notificationEntry, dismissedByUserStats);
                    return;
                }
                LogBufferEulogizer logBufferEulogizer = notifCollection.mEulogizer;
                anonymousClass2.getClass();
                IllegalStateException illegalStateException = new IllegalStateException("Cannot end dismiss interceptor for interceptor \"BubbleCoordinator\" (" + anonymousClass2 + ")");
                logBufferEulogizer.record(illegalStateException);
                throw illegalStateException;
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        this.mNotifPipeline = notifPipeline;
        AnonymousClass2 anonymousClass2 = this.mDismissInterceptor;
        NotifCollection notifCollection = notifPipeline.mNotifCollection;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.checkForReentrantCall();
        if (notifCollection.mDismissInterceptors.contains(anonymousClass2)) {
            throw new IllegalArgumentException("Interceptor " + anonymousClass2 + " already added.");
        }
        notifCollection.mDismissInterceptors.add(anonymousClass2);
        NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = new NotifCollection$$ExternalSyntheticLambda12();
        notifCollection$$ExternalSyntheticLambda12.f$0 = notifCollection;
        VarHandle.storeStoreFence();
        anonymousClass2.this$0.mOnEndDismissInterception = notifCollection$$ExternalSyntheticLambda12;
        this.mNotifPipeline.addPreGroupFilter(this.mNotifFilter);
        Optional optional = this.mBubblesManagerOptional;
        BubbleCoordinator$$ExternalSyntheticLambda0 bubbleCoordinator$$ExternalSyntheticLambda0 = new BubbleCoordinator$$ExternalSyntheticLambda0();
        bubbleCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(bubbleCoordinator$$ExternalSyntheticLambda0);
    }
}
