package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.content.Context;
import android.os.Handler;
import android.service.notification.NotificationListenerService;
import com.android.internal.widget.ConversationLayout;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManager$Listener;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManagerImpl;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationNotificationManager {
    public final Context context;
    public final Handler mainHandler;
    public final CommonNotifCollection notifCollection;
    public final ConcurrentHashMap states = new ConcurrentHashMap();
    public boolean notifPanelCollapsed = true;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ ConversationNotificationManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            this.this$0.states.remove(notificationEntry.key);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            ConversationNotificationManager conversationNotificationManager = this.this$0;
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(conversationNotificationManager.states.keySet());
            int i = 1;
            ConversationNotificationManager$$ExternalSyntheticLambda0 conversationNotificationManager$$ExternalSyntheticLambda0 = new ConversationNotificationManager$$ExternalSyntheticLambda0(i);
            conversationNotificationManager$$ExternalSyntheticLambda0.f$0 = conversationNotificationManager;
            VarHandle.storeStoreFence();
            Iterator it = SequencesKt.mapNotNull(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, conversationNotificationManager$$ExternalSyntheticLambda0).iterator();
            while (true) {
                FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
                if (!anonymousClass1.hasNext()) {
                    return;
                }
                NotificationEntry notificationEntry = (NotificationEntry) anonymousClass1.next();
                if (rankingMap.getRanking(notificationEntry.mSbn.getKey(), ranking) && ranking.isConversation()) {
                    boolean zIsImportantConversation = ranking.getChannel().isImportantConversation();
                    ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                    if (expandableNotificationRow != null) {
                        NotificationContentView[] notificationContentViewArr = expandableNotificationRow.mLayouts;
                        FilteringSequence filteringSequenceMapNotNull = SequencesKt.mapNotNull(SequencesKt.flatMap(ArraysKt.asSequence((NotificationContentView[]) Arrays.copyOf(notificationContentViewArr, notificationContentViewArr.length)), ConversationNotificationManager$updateNotificationRanking$1.INSTANCE), new ConversationNotificationManager$$ExternalSyntheticLambda1(i));
                        ConversationNotificationManager$$ExternalSyntheticLambda4 conversationNotificationManager$$ExternalSyntheticLambda4 = new ConversationNotificationManager$$ExternalSyntheticLambda4();
                        conversationNotificationManager$$ExternalSyntheticLambda4.f$0 = zIsImportantConversation;
                        VarHandle.storeStoreFence();
                        Iterator it2 = SequencesKt.filterNot(filteringSequenceMapNotNull, conversationNotificationManager$$ExternalSyntheticLambda4).iterator();
                        while (true) {
                            FilteringSequence.AnonymousClass1 anonymousClass12 = (FilteringSequence.AnonymousClass1) it2;
                            if (anonymousClass12.hasNext()) {
                                ConversationLayout conversationLayout = (ConversationLayout) anonymousClass12.next();
                                if (zIsImportantConversation && notificationEntry.mIsMarkedForUserTriggeredMovement) {
                                    Handler handler = conversationNotificationManager.mainHandler;
                                    ConversationNotificationManager$updateNotificationRanking$4$1 conversationNotificationManager$updateNotificationRanking$4$1 = new ConversationNotificationManager$updateNotificationRanking$4$1();
                                    conversationNotificationManager$updateNotificationRanking$4$1.$layout = conversationLayout;
                                    conversationNotificationManager$updateNotificationRanking$4$1.$important = zIsImportantConversation;
                                    VarHandle.storeStoreFence();
                                    handler.postDelayed(conversationNotificationManager$updateNotificationRanking$4$1, 960L);
                                } else {
                                    conversationLayout.setIsImportantConversation(zIsImportantConversation, false);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements BindEventManager$Listener, FunctionAdapter {
        public /* synthetic */ ConversationNotificationManager $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof BindEventManager$Listener) && (obj instanceof FunctionAdapter)) {
                return getFunctionDelegate().equals(((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.$tmp0, ConversationNotificationManager.class, "onEntryViewBound", "onEntryViewBound(Lcom/android/systemui/statusbar/notification/collection/NotificationEntry;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // com.android.systemui.statusbar.notification.collection.inflation.BindEventManager$Listener
        public final void onViewBound(NotificationEntry notificationEntry) {
            ConversationNotificationManager conversationNotificationManager = this.$tmp0;
            conversationNotificationManager.getClass();
            if (notificationEntry.mRanking.isConversation()) {
                ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                if (expandableNotificationRow != null) {
                    ConversationNotificationManager$onEntryViewBound$1 conversationNotificationManager$onEntryViewBound$1 = new ConversationNotificationManager$onEntryViewBound$1();
                    conversationNotificationManager$onEntryViewBound$1.$entry = notificationEntry;
                    conversationNotificationManager$onEntryViewBound$1.this$0 = conversationNotificationManager;
                    VarHandle.storeStoreFence();
                    expandableNotificationRow.mExpansionChangedListener = conversationNotificationManager$onEntryViewBound$1;
                }
                boolean z = false;
                if (expandableNotificationRow != null && expandableNotificationRow.isExpanded(false)) {
                    z = true;
                }
                ConversationNotificationManager.onEntryViewBound$updateCount(conversationNotificationManager, notificationEntry, z);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConversationState {
        public final Notification notification;
        public final int unreadCount;

        public ConversationState(int i, Notification notification) {
            this.unreadCount = i;
            this.notification = notification;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationState)) {
                return false;
            }
            ConversationState conversationState = (ConversationState) obj;
            return this.unreadCount == conversationState.unreadCount && Intrinsics.areEqual(this.notification, conversationState.notification);
        }

        public final int hashCode() {
            return this.notification.hashCode() + (Integer.hashCode(this.unreadCount) * 31);
        }

        public final String toString() {
            return "ConversationState(unreadCount=" + this.unreadCount + ", notification=" + this.notification + ")";
        }
    }

    public ConversationNotificationManager(BindEventManagerImpl bindEventManagerImpl, Context context, CommonNotifCollection commonNotifCollection, Handler handler) {
        this.context = context;
        this.notifCollection = commonNotifCollection;
        this.mainHandler = handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((NotifPipeline) commonNotifCollection).addCollectionListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        bindEventManagerImpl.listeners.listeners.addIfAbsent(anonymousClass2);
    }

    public static final void onEntryViewBound$updateCount(ConversationNotificationManager conversationNotificationManager, NotificationEntry notificationEntry, boolean z) {
        if (z) {
            if (conversationNotificationManager.notifPanelCollapsed) {
                ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                if (expandableNotificationRow == null) {
                    return;
                }
                if (!(!expandableNotificationRow.mPinnedStatus.isPinned() ? false : expandableNotificationRow.mExpandedWhenPinned)) {
                    return;
                }
            }
            conversationNotificationManager.states.compute(notificationEntry.key, ConversationNotificationManager$resetCount$1.INSTANCE);
            ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
            if (expandableNotificationRow2 != null) {
                resetBadgeUi(expandableNotificationRow2);
            }
        }
    }

    public static void resetBadgeUi(ExpandableNotificationRow expandableNotificationRow) {
        NotificationContentView[] notificationContentViewArr = expandableNotificationRow.mLayouts;
        Iterator it = SequencesKt.mapNotNull(SequencesKt.flatMap(ArraysKt.asSequence((NotificationContentView[]) Arrays.copyOf(notificationContentViewArr, notificationContentViewArr.length)), new ConversationNotificationManager$$ExternalSyntheticLambda1(2)), new ConversationNotificationManager$$ExternalSyntheticLambda1(3)).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            } else {
                ((ConversationLayout) anonymousClass1.next()).setUnreadCount(0);
            }
        }
    }
}
