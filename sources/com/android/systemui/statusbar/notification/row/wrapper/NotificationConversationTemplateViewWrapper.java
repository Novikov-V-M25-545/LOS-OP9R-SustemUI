package com.android.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.ConversationLayout;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingImageMessage;
import com.android.internal.widget.MessagingLinearLayout;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMessagingTemplateViewWrapper;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationConversationTemplateViewWrapper extends NotificationTemplateViewWrapper {
    public View appName;
    public View conversationBadgeBg;
    public View conversationIconContainer;
    public CachingIconView conversationIconView;
    public ConversationLayout conversationLayout;
    public View conversationTitleView;
    public View expandBtn;
    public View facePileBottom;
    public View facePileBottomBg;
    public View facePileTop;
    public ViewGroup imageMessageContainer;
    public View importanceRing;
    public ArrayList messageContainers;
    public MessagingLinearLayout messagingLinearLayout;
    public int minHeightWithActions;

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final int getMinLayoutHeight() {
        View view = this.mActionsContainer;
        if (view == null || view.getVisibility() == 8) {
            return 0;
        }
        return this.minHeightWithActions;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final View getShelfTransformationTarget() {
        if (!this.conversationLayout.isImportantConversation()) {
            return this.mIcon;
        }
        CachingIconView cachingIconView = this.conversationIconView;
        if (cachingIconView == null) {
            cachingIconView = null;
        }
        if (cachingIconView.getVisibility() == 8) {
            return this.mIcon;
        }
        CachingIconView cachingIconView2 = this.conversationIconView;
        if (cachingIconView2 == null) {
            return null;
        }
        return cachingIconView2;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        this.messagingLinearLayout = this.conversationLayout.getMessagingLinearLayout();
        this.imageMessageContainer = this.conversationLayout.getImageMessageContainer();
        this.messageContainers = this.conversationLayout.getMessagingGroups();
        ConversationLayout conversationLayout = this.conversationLayout;
        this.conversationIconContainer = conversationLayout.requireViewById(R.id.conversation_icon_badge_bg);
        this.conversationIconView = conversationLayout.requireViewById(R.id.conversation_face_pile_top);
        conversationLayout.requireViewById(R.id.icon);
        this.conversationBadgeBg = conversationLayout.requireViewById(R.id.conversation_icon);
        this.expandBtn = conversationLayout.requireViewById(R.id.expandChallengeHandle);
        conversationLayout.findViewById(R.id.expand_button_a11y_container);
        this.importanceRing = conversationLayout.requireViewById(R.id.conversation_icon_badge);
        this.appName = conversationLayout.requireViewById(R.id.anyRtl);
        this.conversationTitleView = conversationLayout.requireViewById(R.id.title);
        this.facePileTop = conversationLayout.findViewById(R.id.conversation_face_pile_bottom);
        this.facePileBottom = conversationLayout.findViewById(R.id.controlScreen_title);
        this.facePileBottomBg = conversationLayout.findViewById(R.id.conversation_face_pile);
        super.onContentUpdated(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setAnimationsRunning(boolean z) {
        Sequence sequence;
        ArrayList arrayList = this.messageContainers;
        if (arrayList == null) {
            arrayList = null;
        }
        final int i = 0;
        TransformingSequence transformingSequence = new TransformingSequence(CollectionsKt.asSequence(arrayList), new Function1() { // from class: com.android.systemui.statusbar.notification.row.wrapper.NotificationConversationTemplateViewWrapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return ((MessagingGroup) obj).getMessageContainer();
                    case 1:
                        ViewGroup viewGroup = (ViewGroup) obj;
                        viewGroup.getClass();
                        return ConvenienceExtensionsKt.getChildren(viewGroup);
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
        ViewGroup viewGroup = this.imageMessageContainer;
        final int i2 = 1;
        if (viewGroup == null) {
            sequence = EmptySequence.INSTANCE;
        } else {
            SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 = new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(1);
            sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = viewGroup;
            VarHandle.storeStoreFence();
            sequence = sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1;
        }
        final int i3 = 2;
        for (AnimatedImageDrawable animatedImageDrawable : SequencesKt.toSet(SequencesKt.mapNotNull(SequencesKt.flatMap(SequencesKt.flatten(ArraysKt.asSequence(new Sequence[]{transformingSequence, sequence})), new Function1() { // from class: com.android.systemui.statusbar.notification.row.wrapper.NotificationConversationTemplateViewWrapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return ((MessagingGroup) obj).getMessageContainer();
                    case 1:
                        ViewGroup viewGroup2 = (ViewGroup) obj;
                        viewGroup2.getClass();
                        return ConvenienceExtensionsKt.getChildren(viewGroup2);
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
        }), new Function1() { // from class: com.android.systemui.statusbar.notification.row.wrapper.NotificationConversationTemplateViewWrapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return ((MessagingGroup) obj).getMessageContainer();
                    case 1:
                        ViewGroup viewGroup2 = (ViewGroup) obj;
                        viewGroup2.getClass();
                        return ConvenienceExtensionsKt.getChildren(viewGroup2);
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
        }))) {
            if (z) {
                animatedImageDrawable.start();
            } else if (!z) {
                animatedImageDrawable.stop();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setNotificationFaded(boolean z) {
        View view = this.expandBtn;
        if (view == null) {
            view = null;
        }
        NotificationFadeAware.setLayerTypeForFaded(view, z);
        View view2 = this.conversationIconContainer;
        NotificationFadeAware.setLayerTypeForFaded(view2 != null ? view2 : null, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setRemoteInputVisible(boolean z) {
        this.conversationLayout.showHistoricMessages(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper
    public final void updateTransformedTypes() {
        super.updateTransformedTypes();
        ViewTransformationHelper viewTransformationHelper = this.mTransformationHelper;
        View view = this.conversationTitleView;
        if (view == null) {
            view = null;
        }
        viewTransformationHelper.addTransformedView(view, 1);
        View[] viewArr = new View[2];
        MessagingLinearLayout messagingLinearLayout = this.messagingLinearLayout;
        if (messagingLinearLayout == null) {
            messagingLinearLayout = null;
        }
        viewArr[0] = messagingLinearLayout;
        View view2 = this.appName;
        if (view2 == null) {
            view2 = null;
        }
        viewArr[1] = view2;
        addTransformedViews(viewArr);
        ViewGroup viewGroup = this.imageMessageContainer;
        if (viewGroup != null) {
            viewTransformationHelper.mCustomTransformations.put(Integer.valueOf(viewGroup.getId()), new NotificationMessagingTemplateViewWrapper.AnonymousClass1());
        }
        View[] viewArr2 = new View[7];
        CachingIconView cachingIconView = this.conversationIconView;
        if (cachingIconView == null) {
            cachingIconView = null;
        }
        viewArr2[0] = cachingIconView;
        View view3 = this.conversationBadgeBg;
        if (view3 == null) {
            view3 = null;
        }
        viewArr2[1] = view3;
        View view4 = this.expandBtn;
        if (view4 == null) {
            view4 = null;
        }
        viewArr2[2] = view4;
        View view5 = this.importanceRing;
        viewArr2[3] = view5 != null ? view5 : null;
        viewArr2[4] = this.facePileTop;
        viewArr2[5] = this.facePileBottom;
        viewArr2[6] = this.facePileBottomBg;
        addViewsTransformingToSimilar(viewArr2);
    }
}
