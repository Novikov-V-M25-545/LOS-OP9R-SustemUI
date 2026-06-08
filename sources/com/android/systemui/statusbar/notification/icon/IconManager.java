package com.android.systemui.statusbar.notification.icon;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.NotificationContentDescription;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconManager {
    public final CoroutineScope applicationCoroutineScope;
    public final CoroutineContext bgCoroutineContext;
    public final IconManager$entryListener$1 entryListener;
    public final IconBuilder iconBuilder;
    public final LauncherApps launcherApps;
    public final CoroutineContext mainCoroutineContext;
    public final CommonNotifCollection notifCollection;
    public final IconManager$sensitivityListener$1 sensitivityListener;
    public final Context shadeContext;
    public final Set onIconUpdateRequiredListeners = new LinkedHashSet();
    public Set unimportantConversationKeys = EmptySet.INSTANCE;
    public final ConcurrentHashMap launcherPeopleAvatarIconJobs = new ConcurrentHashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StatusBarIcon.Type.values().length];
            try {
                iArr[StatusBarIcon.Type.PeopleAvatar.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IconManager(CommonNotifCollection commonNotifCollection, LauncherApps launcherApps, IconBuilder iconBuilder, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Context context) {
        this.notifCollection = commonNotifCollection;
        this.launcherApps = launcherApps;
        this.iconBuilder = iconBuilder;
        this.applicationCoroutineScope = coroutineScope;
        this.bgCoroutineContext = coroutineContext;
        this.mainCoroutineContext = coroutineContext2;
        this.shadeContext = context;
        IconManager$entryListener$1 iconManager$entryListener$1 = new IconManager$entryListener$1();
        iconManager$entryListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.entryListener = iconManager$entryListener$1;
        IconManager$sensitivityListener$1 iconManager$sensitivityListener$1 = new IconManager$sensitivityListener$1();
        iconManager$sensitivityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sensitivityListener = iconManager$sensitivityListener$1;
    }

    public static Pair getIconDescriptors(Context context, BundleEntry bundleEntry) throws InflationException {
        IconPack iconPack = bundleEntry.icons;
        BundleRepository bundleRepository = bundleEntry.bundleRepository;
        StatusBarIcon statusBarIcon = iconPack.mSmallIconDescriptor;
        if (statusBarIcon == null) {
            Pair pair = new Pair(Icon.createWithResource(context, bundleRepository.bundleIcon), StatusBarIcon.Type.ResourceIcon);
            Icon icon = (Icon) pair.component1();
            StatusBarIcon.Type type = (StatusBarIcon.Type) pair.component2();
            if (icon == null) {
                throw new InflationException(SubMenuBuilder$$ExternalSyntheticOutline0.m(bundleRepository.bundleType, "No icon for bundle "));
            }
            StatusBarIcon statusBarIcon2 = new StatusBarIcon(context.getUser(), context.getPackageName(), icon, 0, 0, context.getString(bundleRepository.titleText), type);
            bundleEntry.icons.mSmallIconDescriptor = statusBarIcon2;
            statusBarIcon = statusBarIcon2;
        }
        return new Pair(statusBarIcon, statusBarIcon);
    }

    public final void createIcons(NotificationEntry notificationEntry) {
        StatusBarIconView statusBarIconViewCreateIconView;
        IconBuilder iconBuilder = this.iconBuilder;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "IconManager.createIcons");
        }
        try {
            StatusBarIconView statusBarIconViewCreateIconView2 = IconBuilder.createIconView(notificationEntry, iconBuilder.context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            statusBarIconViewCreateIconView2.setScaleType(scaleType);
            if (StatusBarConnectedDisplays.FLAG.isTrue()) {
                statusBarIconViewCreateIconView = null;
            } else {
                statusBarIconViewCreateIconView = IconBuilder.createIconView(notificationEntry, iconBuilder.context);
                statusBarIconViewCreateIconView.setScaleType(scaleType);
            }
            StatusBarIconView statusBarIconView = statusBarIconViewCreateIconView;
            StatusBarIconView statusBarIconViewCreateIconView3 = ShadeWindowGoesAround.FLAG.isTrue() ? IconBuilder.createIconView(notificationEntry, this.shadeContext) : IconBuilder.createIconView(notificationEntry, iconBuilder.context);
            statusBarIconViewCreateIconView3.setScaleType(scaleType);
            statusBarIconViewCreateIconView3.setVisibility(4);
            StatusBarIconView statusBarIconViewCreateIconView4 = IconBuilder.createIconView(notificationEntry, iconBuilder.context);
            statusBarIconViewCreateIconView4.setScaleType(scaleType);
            statusBarIconViewCreateIconView4.mIncreasedSize = true;
            statusBarIconViewCreateIconView4.maybeUpdateIconScaleDimens();
            Pair iconDescriptors = getIconDescriptors(notificationEntry);
            StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
            StatusBarIcon statusBarIcon2 = (StatusBarIcon) iconDescriptors.component2();
            try {
                setIcon(notificationEntry, statusBarIcon, statusBarIconViewCreateIconView2);
                Bundle bundle = notificationEntry.mSbn.getNotification().extras;
                if (bundle != null && bundle.getBoolean("android.hideStatusBarNotification")) {
                    Log.i("IconManager", "EXTRA_HIDE_STATUS_BAR_NOTIFICATION set, hiding the icon.");
                    statusBarIconViewCreateIconView2.setVisibility(8);
                }
                if (statusBarIconView != null) {
                    setIcon(notificationEntry, statusBarIcon, statusBarIconView);
                }
                setIcon(notificationEntry, statusBarIcon2, statusBarIconViewCreateIconView3);
                setIcon(notificationEntry, statusBarIcon2, statusBarIconViewCreateIconView4);
                notificationEntry.mIcons = new IconPack(true, statusBarIconViewCreateIconView2, statusBarIconView, statusBarIconViewCreateIconView3, statusBarIconViewCreateIconView4, notificationEntry.mIcons);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } catch (InflationException e) {
                notificationEntry.mIcons = new IconPack(false, null, null, null, null, notificationEntry.mIcons);
                throw e;
            }
        } finally {
        }
    }

    public final StatusBarIcon getIconDescriptor(NotificationEntry notificationEntry, boolean z) throws InflationException {
        Pair pair;
        boolean z2 = !z && isImportantConversation(notificationEntry);
        IconPack iconPack = notificationEntry.mIcons;
        String str = notificationEntry.key;
        StatusBarIcon statusBarIcon = iconPack.mPeopleAvatarDescriptor;
        StatusBarIcon statusBarIcon2 = iconPack.mSmallIconDescriptor;
        Icon smallIcon = null;
        if (!z2 || statusBarIcon == null) {
            statusBarIcon = statusBarIcon2 == null ? null : statusBarIcon2;
        }
        if (statusBarIcon != null) {
            return statusBarIcon;
        }
        Notification notification = notificationEntry.mSbn.getNotification();
        if (z2) {
            Job job = (Job) this.launcherPeopleAvatarIconJobs.get(str);
            if (job != null) {
                job.cancel(null);
            }
            ConcurrentHashMap concurrentHashMap = this.launcherPeopleAvatarIconJobs;
            Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.applicationCoroutineScope, null, null, null, new IconManager$createPeopleAvatar$1(notificationEntry, this, null), 7);
            IconManager$$ExternalSyntheticLambda0 iconManager$$ExternalSyntheticLambda0 = new IconManager$$ExternalSyntheticLambda0();
            iconManager$$ExternalSyntheticLambda0.f$0 = this;
            iconManager$$ExternalSyntheticLambda0.f$1 = notificationEntry;
            VarHandle.storeStoreFence();
            jobLaunchTraced$default.invokeOnCompletion(iconManager$$ExternalSyntheticLambda0);
            concurrentHashMap.put(str, jobLaunchTraced$default);
            Bundle bundle = notificationEntry.mSbn.getNotification().extras;
            List<Notification.MessagingStyle.Message> messagesFromBundleArray = Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages"));
            Person person = (Person) bundle.getParcelable("android.messagingUser");
            int size = messagesFromBundleArray.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    Notification.MessagingStyle.Message message = messagesFromBundleArray.get(size);
                    Person senderPerson = message.getSenderPerson();
                    if (senderPerson != null && senderPerson != person) {
                        Person senderPerson2 = message.getSenderPerson();
                        senderPerson2.getClass();
                        smallIcon = senderPerson2.getIcon();
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
            if (smallIcon == null) {
                smallIcon = notificationEntry.mSbn.getNotification().getLargeIcon();
            }
            if (smallIcon == null) {
                smallIcon = notificationEntry.mSbn.getNotification().getSmallIcon();
            }
            if (smallIcon == null) {
                throw new InflationException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("No icon in notification from ", notificationEntry.mSbn.getPackageName()));
            }
            pair = new Pair(smallIcon, StatusBarIcon.Type.PeopleAvatar);
        } else {
            pair = new Pair(notification.getSmallIcon(), StatusBarIcon.Type.NotifSmallIcon);
        }
        Icon icon = (Icon) pair.component1();
        StatusBarIcon.Type type = (StatusBarIcon.Type) pair.component2();
        if (icon == null) {
            throw new InflationException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("No icon in notification from ", notificationEntry.mSbn.getPackageName()));
        }
        StatusBarIcon statusBarIcon3 = toStatusBarIcon(icon, notificationEntry, type);
        StatusBarIcon.Type type2 = statusBarIcon3.type;
        if ((type2 != null ? WhenMappings.$EnumSwitchMapping$0[type2.ordinal()] : -1) == 1) {
            notificationEntry.mIcons.mPeopleAvatarDescriptor = statusBarIcon3;
            return statusBarIcon3;
        }
        notificationEntry.mIcons.mSmallIconDescriptor = statusBarIcon3;
        return statusBarIcon3;
    }

    public final boolean isImportantConversation(NotificationEntry notificationEntry) {
        return notificationEntry.mRanking.getChannel() != null && notificationEntry.mRanking.getChannel().isImportantConversation() && notificationEntry.mSbn.getNotification().isStyle(Notification.MessagingStyle.class) && !this.unimportantConversationKeys.contains(notificationEntry.key);
    }

    public final void recalculateForImportantConversationChange() {
        for (NotificationEntry notificationEntry : ((NotifPipeline) this.notifCollection).getAllNotifs()) {
            notificationEntry.getClass();
            boolean zIsImportantConversation = isImportantConversation(notificationEntry);
            IconPack iconPack = notificationEntry.mIcons;
            if (iconPack.mAreIconsAvailable && zIsImportantConversation != iconPack.mIsImportantConversation) {
                try {
                    updateIcons(notificationEntry, false);
                } catch (InflationException e) {
                    Log.e("IconManager", "Unable to update icon", e);
                }
            }
            notificationEntry.mIcons.mIsImportantConversation = zIsImportantConversation;
        }
    }

    public final void setIcon(NotificationEntry notificationEntry, StatusBarIcon statusBarIcon, StatusBarIconView statusBarIconView) throws InflationException {
        IconPack iconPack = notificationEntry.mIcons;
        boolean z = (!isImportantConversation(notificationEntry) || statusBarIcon.icon.equals(notificationEntry.mSbn.getNotification().getSmallIcon()) || ((statusBarIconView == iconPack.mShelfIcon || statusBarIconView == iconPack.mAodIcon) && ((Boolean) notificationEntry.mSensitive.getValue()).booleanValue())) ? false : true;
        if (statusBarIconView.mShowsConversation != z) {
            statusBarIconView.mShowsConversation = z;
            statusBarIconView.updateIconColor();
        }
        statusBarIconView.setTag(R.id.icon_is_pre_L, Boolean.valueOf(notificationEntry.targetSdk < 21));
        if (statusBarIconView.set(statusBarIcon)) {
            return;
        }
        throw new InflationException("Couldn't create icon " + statusBarIcon);
    }

    public final StatusBarIcon toStatusBarIcon(Icon icon, NotificationEntry notificationEntry, StatusBarIcon.Type type) {
        Notification notification = notificationEntry.mSbn.getNotification();
        return new StatusBarIcon(notificationEntry.mSbn.getUser(), notificationEntry.mSbn.getPackageName(), icon, notification.iconLevel, notification.number, NotificationContentDescription.contentDescForNotification(this.iconBuilder.context, notification), type);
    }

    public final void updateIcons(NotificationEntry notificationEntry, boolean z) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "IconManager.updateIcons");
        }
        try {
            IconPack iconPack = notificationEntry.mIcons;
            if (iconPack.mAreIconsAvailable) {
                if (!z) {
                    iconPack.mSmallIconDescriptor = null;
                    iconPack.mPeopleAvatarDescriptor = null;
                }
                if (StatusBarConnectedDisplays.FLAG.isTrue()) {
                    Iterator it = this.onIconUpdateRequiredListeners.iterator();
                    while (it.hasNext()) {
                        ((ConnectedDisplaysStatusBarNotificationIconViewStore$iconUpdateRequiredListener$1) it.next()).onIconUpdateRequired(notificationEntry);
                    }
                }
                Pair iconDescriptors = getIconDescriptors(notificationEntry);
                StatusBarIcon statusBarIcon = (StatusBarIcon) iconDescriptors.component1();
                StatusBarIcon statusBarIcon2 = (StatusBarIcon) iconDescriptors.component2();
                Notification notification = notificationEntry.mSbn.getNotification();
                CharSequence charSequenceContentDescForNotification = notification != null ? NotificationContentDescription.contentDescForNotification(this.iconBuilder.context, notification) : null;
                StatusBarIconView statusBarIconView = notificationEntry.mIcons.mStatusBarIcon;
                if (statusBarIconView != null) {
                    statusBarIconView.setNotification(notificationEntry.mSbn, charSequenceContentDescForNotification);
                    setIcon(notificationEntry, statusBarIcon, statusBarIconView);
                }
                StatusBarIconView statusBarIconView2 = notificationEntry.mIcons.mStatusBarChipIcon;
                if (statusBarIconView2 != null) {
                    statusBarIconView2.setNotification(notificationEntry.mSbn, charSequenceContentDescForNotification);
                    setIcon(notificationEntry, statusBarIcon, statusBarIconView2);
                }
                StatusBarIconView statusBarIconView3 = notificationEntry.mIcons.mShelfIcon;
                if (statusBarIconView3 != null) {
                    statusBarIconView3.setNotification(notificationEntry.mSbn, charSequenceContentDescForNotification);
                    setIcon(notificationEntry, statusBarIcon2, statusBarIconView3);
                }
                StatusBarIconView statusBarIconView4 = notificationEntry.mIcons.mAodIcon;
                if (statusBarIconView4 != null) {
                    statusBarIconView4.setNotification(notificationEntry.mSbn, charSequenceContentDescForNotification);
                    setIcon(notificationEntry, statusBarIcon2, statusBarIconView4);
                }
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static void setIcon(StatusBarIcon statusBarIcon, StatusBarIconView statusBarIconView) throws InflationException {
        if (statusBarIconView.mShowsConversation) {
            statusBarIconView.mShowsConversation = false;
            statusBarIconView.updateIconColor();
        }
        statusBarIconView.setTag(R.id.icon_is_pre_L, Boolean.FALSE);
        if (statusBarIconView.set(statusBarIcon)) {
            return;
        }
        throw new InflationException("Couldn't create icon " + statusBarIcon);
    }

    public final Pair getIconDescriptors(NotificationEntry notificationEntry) throws InflationException {
        StatusBarIcon iconDescriptor = getIconDescriptor(notificationEntry, false);
        return new Pair(iconDescriptor, ((Boolean) notificationEntry.mSensitive.getValue()).booleanValue() ? getIconDescriptor(notificationEntry, true) : iconDescriptor);
    }
}
