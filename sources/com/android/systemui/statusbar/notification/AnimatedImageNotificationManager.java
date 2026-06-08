package com.android.systemui.statusbar.notification;

import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.internal.widget.ConversationLayout;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingImageMessage;
import com.android.internal.widget.MessagingLayout;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManagerImpl;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.FlatteningSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatedImageNotificationManager {
    public final BindEventManagerImpl bindEventManager;
    public final HeadsUpManager headsUpManager;
    public boolean isStatusBarExpanded;
    public final CommonNotifCollection notifCollection;
    public final StatusBarStateController statusBarStateController;

    public AnimatedImageNotificationManager(CommonNotifCollection commonNotifCollection, BindEventManagerImpl bindEventManagerImpl, HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController) {
        this.notifCollection = commonNotifCollection;
        this.bindEventManager = bindEventManagerImpl;
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = statusBarStateController;
    }

    public static final void access$updateAnimatedImageDrawables(AnimatedImageNotificationManager animatedImageNotificationManager, NotificationEntry notificationEntry) {
        animatedImageNotificationManager.getClass();
        ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
        if (expandableNotificationRow == null) {
            return;
        }
        boolean z = expandableNotificationRow.mIsHeadsUp || animatedImageNotificationManager.isStatusBarExpanded;
        NotificationContentView[] notificationContentViewArr = expandableNotificationRow.mLayouts;
        final int i = 0;
        FlatteningSequence flatteningSequenceFlatMap = SequencesKt.flatMap(ArraysKt.asSequence((NotificationContentView[]) Arrays.copyOf(notificationContentViewArr, notificationContentViewArr.length)), new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ArrayList messagingGroups;
                ArrayList messagingGroups2;
                switch (i) {
                    case 0:
                        return ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                    case 1:
                        ConversationLayout conversationLayout = (View) obj;
                        ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                        if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null) {
                            return CollectionsKt.asSequence(messagingGroups2);
                        }
                        MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                        return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? EmptySequence.INSTANCE : CollectionsKt.asSequence(messagingGroups);
                    case 2:
                        return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                    default:
                        MessagingImageMessage messagingImageMessage = (View) obj;
                        MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                        if (messagingImageMessage2 == null) {
                            return null;
                        }
                        Drawable drawable = messagingImageMessage2.getDrawable();
                        if (drawable instanceof AnimatedImageDrawable) {
                            return (AnimatedImageDrawable) drawable;
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        FlatteningSequence flatteningSequenceFlatMap2 = SequencesKt.flatMap(flatteningSequenceFlatMap, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ArrayList messagingGroups;
                ArrayList messagingGroups2;
                switch (i2) {
                    case 0:
                        return ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                    case 1:
                        ConversationLayout conversationLayout = (View) obj;
                        ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                        if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null) {
                            return CollectionsKt.asSequence(messagingGroups2);
                        }
                        MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                        return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? EmptySequence.INSTANCE : CollectionsKt.asSequence(messagingGroups);
                    case 2:
                        return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                    default:
                        MessagingImageMessage messagingImageMessage = (View) obj;
                        MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                        if (messagingImageMessage2 == null) {
                            return null;
                        }
                        Drawable drawable = messagingImageMessage2.getDrawable();
                        if (drawable instanceof AnimatedImageDrawable) {
                            return (AnimatedImageDrawable) drawable;
                        }
                        return null;
                }
            }
        });
        final int i3 = 2;
        FlatteningSequence flatteningSequenceFlatMap3 = SequencesKt.flatMap(flatteningSequenceFlatMap2, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ArrayList messagingGroups;
                ArrayList messagingGroups2;
                switch (i3) {
                    case 0:
                        return ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                    case 1:
                        ConversationLayout conversationLayout = (View) obj;
                        ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                        if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null) {
                            return CollectionsKt.asSequence(messagingGroups2);
                        }
                        MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                        return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? EmptySequence.INSTANCE : CollectionsKt.asSequence(messagingGroups);
                    case 2:
                        return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                    default:
                        MessagingImageMessage messagingImageMessage = (View) obj;
                        MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                        if (messagingImageMessage2 == null) {
                            return null;
                        }
                        Drawable drawable = messagingImageMessage2.getDrawable();
                        if (drawable instanceof AnimatedImageDrawable) {
                            return (AnimatedImageDrawable) drawable;
                        }
                        return null;
                }
            }
        });
        final int i4 = 3;
        Iterator it = SequencesKt.mapNotNull(flatteningSequenceFlatMap3, new Function1() { // from class: com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ArrayList messagingGroups;
                ArrayList messagingGroups2;
                switch (i4) {
                    case 0:
                        return ArraysKt.asSequence(((NotificationContentView) obj).getAllViews());
                    case 1:
                        ConversationLayout conversationLayout = (View) obj;
                        ConversationLayout conversationLayout2 = conversationLayout instanceof ConversationLayout ? conversationLayout : null;
                        if (conversationLayout2 != null && (messagingGroups2 = conversationLayout2.getMessagingGroups()) != null) {
                            return CollectionsKt.asSequence(messagingGroups2);
                        }
                        MessagingLayout messagingLayout = conversationLayout instanceof MessagingLayout ? (MessagingLayout) conversationLayout : null;
                        return (messagingLayout == null || (messagingGroups = messagingLayout.getMessagingGroups()) == null) ? EmptySequence.INSTANCE : CollectionsKt.asSequence(messagingGroups);
                    case 2:
                        return ConvenienceExtensionsKt.getChildren(((MessagingGroup) obj).getMessageContainer());
                    default:
                        MessagingImageMessage messagingImageMessage = (View) obj;
                        MessagingImageMessage messagingImageMessage2 = messagingImageMessage instanceof MessagingImageMessage ? messagingImageMessage : null;
                        if (messagingImageMessage2 == null) {
                            return null;
                        }
                        Drawable drawable = messagingImageMessage2.getDrawable();
                        if (drawable instanceof AnimatedImageDrawable) {
                            return (AnimatedImageDrawable) drawable;
                        }
                        return null;
                }
            }
        }).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            }
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) anonymousClass1.next();
            if (z) {
                animatedImageDrawable.start();
            } else {
                animatedImageDrawable.stop();
            }
        }
    }
}
