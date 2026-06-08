package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.internal.widget.MessagingMessage;
import com.android.internal.widget.PeopleHelper;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ConversationAvatar;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.ConversationData;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.FacePile;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleIcon;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleLineViewInflater {
    public static final SingleLineViewInflater INSTANCE = new SingleLineViewInflater();
    public static final PeopleHelper peopleHelper = new PeopleHelper();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConversationTextData {
        public CharSequence conversationText;
        public CharSequence conversationTitle;
        public CharSequence senderName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationTextData)) {
                return false;
            }
            ConversationTextData conversationTextData = (ConversationTextData) obj;
            return Intrinsics.areEqual(this.conversationTitle, conversationTextData.conversationTitle) && Intrinsics.areEqual(this.conversationText, conversationTextData.conversationText) && Intrinsics.areEqual(this.senderName, conversationTextData.senderName);
        }

        public final int hashCode() {
            int iHashCode = this.conversationTitle.hashCode() * 31;
            CharSequence charSequence = this.conversationText;
            int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.senderName;
            return iHashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0);
        }

        public final String toString() {
            return "ConversationTextData(conversationTitle=" + ((Object) this.conversationTitle) + ", conversationText=" + ((Object) this.conversationText) + ", senderName=" + ((Object) this.senderName) + ")";
        }
    }

    private SingleLineViewInflater() {
    }

    public static Icon getDefaultAvatar(Notification.Builder builder, CharSequence charSequence, PeopleHelper.NameToPrefixMap nameToPrefixMap) {
        String prefix;
        int smallIconColor = builder.getSmallIconColor(false);
        String str = "";
        if (charSequence == null || charSequence.length() == 0) {
            return peopleHelper.createAvatarSymbol("", "", smallIconColor);
        }
        if (nameToPrefixMap != null && (prefix = nameToPrefixMap.getPrefix(charSequence)) != null) {
            str = prefix;
        }
        return peopleHelper.createAvatarSymbol(charSequence, str, smallIconColor);
    }

    public static HybridNotificationView inflateSingleLineView(boolean z, int i, NotificationEntry notificationEntry, Context context, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        String strLogKey = NotificationUtils.logKey(notificationEntry);
        LogBuffer logBuffer = notificationRowContentBinderLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationRowContentBinder", LogLevel.DEBUG, new NotificationRowContentBinderLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = strLogKey;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "inflating single-line content view");
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "SingleLineViewInflater#inflateSingleLineView");
        }
        try {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int i2 = HybridNotificationView.$r8$clinit;
            HybridNotificationView hybridNotificationView = (HybridNotificationView) layoutInflaterFrom.inflate(z ? R.layout.notification_2025_hybrid_conversation : R.layout.notification_2025_hybrid, (ViewGroup) null);
            if (hybridNotificationView == null) {
                Log.wtf("SingleLineViewInflater", "Single-line view inflation result is null for entry: " + NotificationUtils.logKey(notificationEntry));
            }
            return hybridNotificationView;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static final SingleLineViewModel inflateSingleLineViewModel(Notification notification, Notification.MessagingStyle messagingStyle, Notification.Builder builder, Context context, boolean z, CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence name;
        ConversationTextData conversationTextData;
        List list;
        int i;
        Notification.MessagingStyle.Message message;
        boolean z2;
        CharSequence charSequence3;
        ArrayList arrayList;
        CharSequence charSequence4;
        ConversationAvatar singleIcon;
        Icon defaultAvatar;
        CharSequence charSequence5;
        CharSequence charSequence6;
        peopleHelper.init(context);
        CharSequence charSequence7 = notification.extras.getCharSequence("android.title");
        if (charSequence7 == null) {
            charSequence7 = notification.extras.getCharSequence("android.title.big");
        }
        if (z) {
            charSequence2 = context.getString(R.string.redacted_otp_notification_single_line_text);
        } else {
            charSequence2 = notification.extras.getCharSequence("android.text");
            if (charSequence2 == null) {
                charSequence2 = notification.extras.getCharSequence("android.bigText");
            }
        }
        if (messagingStyle == null) {
            return (TextUtils.isEmpty(charSequence7) && TextUtils.isEmpty(charSequence2)) ? new SingleLineViewModel(context.getString(R.string.empty_notification_single_line_title), null, null) : new SingleLineViewModel(charSequence7, charSequence2, null);
        }
        boolean zIsGroupConversation = messagingStyle.isGroupConversation();
        INSTANCE.getClass();
        if (messagingStyle.getMessages().isEmpty()) {
            conversationTextData = null;
        } else {
            Notification.MessagingStyle.Message message2 = messagingStyle.getMessages().get(CollectionsKt__CollectionsKt.getLastIndex(messagingStyle.getMessages()));
            CharSequence text = message2.getText();
            if (text == null && MessagingMessage.hasImage(message2)) {
                text = !MessagingMessage.hasImage(message2) ? null : context.getResources().getString(android.R.string.data_usage_limit_body);
            }
            Person senderPerson = message2.getSenderPerson();
            if (senderPerson == null || (name = senderPerson.getName()) == null) {
                name = messagingStyle.getUser().getName();
            }
            String string = context.getResources().getString(android.R.string.data_usage_limit_snoozed_body, name != null ? name.toString() : null);
            CharSequence conversationTitle = messagingStyle.getConversationTitle();
            if (conversationTitle == null) {
                if (messagingStyle.isGroupConversation()) {
                    conversationTitle = context.getResources().getString(android.R.string.data_usage_mobile_limit_snoozed_title);
                    conversationTitle.getClass();
                } else {
                    conversationTitle = string == null ? context.getResources().getString(android.R.string.data_usage_mobile_limit_title) : string;
                }
            }
            conversationTextData = new ConversationTextData();
            conversationTextData.conversationTitle = conversationTitle;
            conversationTextData.conversationText = text;
            conversationTextData.senderName = string;
            VarHandle.storeStoreFence();
        }
        if (conversationTextData != null && (charSequence6 = conversationTextData.conversationTitle) != null && charSequence6.length() > 0) {
            charSequence7 = conversationTextData.conversationTitle;
        }
        if (!z && conversationTextData != null && (charSequence5 = conversationTextData.conversationText) != null && charSequence5.length() > 0) {
            charSequence2 = conversationTextData.conversationText;
        }
        Person user = messagingStyle.getUser();
        CharSequence name2 = user.getKey() == null ? user.getName() : user.getKey();
        Icon shortcutIcon = messagingStyle.getShortcutIcon();
        CharSequence conversationTitle2 = messagingStyle.getConversationTitle();
        List<Notification.MessagingStyle.Message> messages = messagingStyle.getMessages();
        List<Notification.MessagingStyle.Message> historicMessages = messagingStyle.getHistoricMessages();
        if (messages.isEmpty() && historicMessages.isEmpty()) {
            list = EmptyList.INSTANCE;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = historicMessages.size();
            int size2 = messages.size() + size;
            CharSequence charSequence8 = null;
            ArrayList arrayList3 = null;
            int i2 = 0;
            while (i2 < size2) {
                if (i2 < size) {
                    i = i2;
                    message = historicMessages.get(i2);
                } else {
                    i = i2;
                    message = messages.get(i - size);
                }
                Person senderPerson2 = message.getSenderPerson();
                if (senderPerson2 != null) {
                    CharSequence name3 = senderPerson2.getKey() == null ? senderPerson2.getName() : senderPerson2.getKey();
                    z2 = zIsGroupConversation;
                    charSequence3 = name3;
                } else {
                    z2 = zIsGroupConversation;
                    charSequence3 = null;
                }
                if (arrayList3 == null || !Intrinsics.areEqual(charSequence3, charSequence8)) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList2.add(arrayList4);
                    CharSequence charSequence9 = charSequence3;
                    arrayList = arrayList4;
                    charSequence8 = charSequence9;
                } else {
                    arrayList = arrayList3;
                }
                arrayList.add(message);
                i2 = i + 1;
                arrayList3 = arrayList;
                zIsGroupConversation = z2;
            }
            list = arrayList2;
        }
        boolean z3 = zIsGroupConversation;
        PeopleHelper.NameToPrefixMap nameToPrefixMapMapUniqueNamesToPrefixWithGroupList = peopleHelper.mapUniqueNamesToPrefixWithGroupList(list);
        if (!z3) {
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(messagingStyle.getMessages()); -1 < lastIndex; lastIndex--) {
                Person senderPerson3 = messagingStyle.getMessages().get(lastIndex).getSenderPerson();
                CharSequence name4 = senderPerson3 != null ? senderPerson3.getKey() == null ? senderPerson3.getName() : senderPerson3.getKey() : null;
                if ((senderPerson3 != null && !Intrinsics.areEqual(name4, name2)) || lastIndex == 0) {
                    if ((conversationTitle2 == null || conversationTitle2.length() == 0) && (senderPerson3 == null || (conversationTitle2 = senderPerson3.getName()) == null)) {
                        conversationTitle2 = "";
                    }
                    if (shortcutIcon == null) {
                        shortcutIcon = senderPerson3 != null ? senderPerson3.getIcon() : null;
                        if (shortcutIcon == null) {
                            shortcutIcon = getDefaultAvatar(builder, conversationTitle2, null);
                        }
                    }
                }
            }
        }
        if (shortcutIcon == null) {
            shortcutIcon = notification.getLargeIcon();
        }
        if (z3 && shortcutIcon == null) {
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(list);
            Icon defaultAvatar2 = null;
            CharSequence charSequence10 = null;
            while (true) {
                if (-1 >= lastIndex2) {
                    defaultAvatar = null;
                    break;
                }
                Person senderPerson4 = ((Notification.MessagingStyle.Message) ((List) list.get(lastIndex2)).get(0)).getSenderPerson();
                if (senderPerson4 == null) {
                    senderPerson4 = messagingStyle.getUser();
                }
                CharSequence name5 = senderPerson4.getKey() == null ? senderPerson4.getName() : senderPerson4.getKey();
                boolean zAreEqual = Intrinsics.areEqual(name5, name2);
                boolean zAreEqual2 = Intrinsics.areEqual(name5, charSequence10);
                if ((!zAreEqual && !zAreEqual2) || (lastIndex2 == 0 && charSequence10 == null)) {
                    if (defaultAvatar2 == null) {
                        defaultAvatar2 = senderPerson4.getIcon();
                        if (defaultAvatar2 == null) {
                            defaultAvatar2 = getDefaultAvatar(builder, senderPerson4.getName(), nameToPrefixMapMapUniqueNamesToPrefixWithGroupList);
                        }
                        charSequence10 = name5;
                    } else {
                        Icon icon = senderPerson4.getIcon();
                        defaultAvatar = icon == null ? getDefaultAvatar(builder, senderPerson4.getName(), nameToPrefixMapMapUniqueNamesToPrefixWithGroupList) : icon;
                    }
                }
                lastIndex2--;
            }
            charSequence4 = null;
            if (defaultAvatar2 == null) {
                defaultAvatar2 = getDefaultAvatar(builder, "", null);
            }
            if (defaultAvatar == null) {
                defaultAvatar = getDefaultAvatar(builder, "", null);
            }
            Drawable drawableLoadDrawable = defaultAvatar.loadDrawable(context);
            Drawable drawableLoadDrawable2 = defaultAvatar2.loadDrawable(context);
            int backgroundColor = builder.getBackgroundColor(false);
            FacePile facePile = new FacePile();
            facePile.topIconDrawable = drawableLoadDrawable;
            facePile.bottomIconDrawable = drawableLoadDrawable2;
            facePile.bottomBackgroundColor = backgroundColor;
            VarHandle.storeStoreFence();
            singleIcon = facePile;
        } else {
            charSequence4 = null;
            singleIcon = new SingleIcon(shortcutIcon != null ? shortcutIcon.loadDrawable(context) : null);
        }
        if (z3 && conversationTextData != null) {
            charSequence4 = conversationTextData.senderName;
        }
        return new SingleLineViewModel(charSequence7, charSequence2, new ConversationData(charSequence4, singleIcon, charSequence));
    }
}
