package com.android.systemui.statusbar.notification.logging;

import android.app.Notification;
import android.app.Person;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.view.View;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMemoryMeter$$ExternalSyntheticLambda0 implements Function1 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iComputeIconUse;
        int i;
        List listPlus;
        int i2;
        Icon icon;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        NotificationMemoryMeter notificationMemoryMeter = NotificationMemoryMeter.INSTANCE;
        String packageName = notificationEntry.mSbn.getPackageName();
        int uid = notificationEntry.mSbn.getUid();
        NotificationMemoryMeter notificationMemoryMeter2 = NotificationMemoryMeter.INSTANCE;
        Notification notification = notificationEntry.mSbn.getNotification();
        HashSet hashSet = new HashSet();
        notificationMemoryMeter2.getClass();
        Bundle bundle = notification.extras;
        int iComputeIconUse2 = NotificationMemoryMeter.computeIconUse(notification.getSmallIcon(), hashSet);
        int iComputeIconUse3 = NotificationMemoryMeter.computeIconUse(notification.getLargeIcon(), hashSet);
        int iComputeParcelableUse = NotificationMemoryMeter.computeParcelableUse(bundle, "android.largeIcon.big", hashSet);
        int iComputeParcelableUse2 = NotificationMemoryMeter.computeParcelableUse(bundle, "android.pictureIcon", hashSet) + NotificationMemoryMeter.computeParcelableUse(bundle, "android.picture", hashSet);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null) {
            int size = parcelableArrayList.size();
            iComputeIconUse = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = parcelableArrayList.get(i3);
                i3++;
                iComputeIconUse += NotificationMemoryMeter.computeIconUse(((Person) obj2).getIcon(), hashSet);
            }
        } else {
            iComputeIconUse = 0;
        }
        int iComputeParcelableUse3 = NotificationMemoryMeter.computeParcelableUse(bundle, "android.callPerson", hashSet);
        int iComputeParcelableUse4 = NotificationMemoryMeter.computeParcelableUse(bundle, "android.verificationIcon", hashSet);
        Iterator<T> it = Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages")).iterator();
        int iComputeIconUse4 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Person senderPerson = ((Notification.MessagingStyle.Message) it.next()).getSenderPerson();
            if (senderPerson != null) {
                icon = senderPerson.getIcon();
            }
            iComputeIconUse4 += NotificationMemoryMeter.computeIconUse(icon, hashSet);
        }
        Iterator<T> it2 = Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages.historic")).iterator();
        int iComputeIconUse5 = 0;
        while (it2.hasNext()) {
            Person senderPerson2 = ((Notification.MessagingStyle.Message) it2.next()).getSenderPerson();
            if (senderPerson2 != null) {
                i2 = iComputeParcelableUse;
                icon = senderPerson2.getIcon();
            } else {
                i2 = iComputeParcelableUse;
                icon = null;
            }
            iComputeIconUse5 += NotificationMemoryMeter.computeIconUse(icon, hashSet);
            iComputeParcelableUse = i2;
        }
        int i4 = iComputeParcelableUse;
        Bundle bundle2 = bundle.getBundle("android.car.EXTENSIONS");
        int iComputeBundleSize = bundle2 != null ? NotificationMemoryMeter.computeBundleSize(bundle2) : 0;
        int iComputeParcelableUse5 = NotificationMemoryMeter.computeParcelableUse(bundle2, "large_icon", hashSet);
        Bundle bundle3 = bundle.getBundle("android.tv.EXTENSIONS");
        int iComputeBundleSize2 = bundle3 != null ? NotificationMemoryMeter.computeBundleSize(bundle3) : 0;
        Bundle bundle4 = bundle.getBundle("android.wearable.EXTENSIONS");
        int iComputeBundleSize3 = bundle4 != null ? NotificationMemoryMeter.computeBundleSize(bundle4) : 0;
        int iComputeParcelableUse6 = NotificationMemoryMeter.computeParcelableUse(bundle4, "background", hashSet);
        if (Intrinsics.areEqual(notification.getGroup(), "ranker_group")) {
            i = 8;
        } else {
            Class notificationStyle = notification.getNotificationStyle();
            String name = notificationStyle != null ? notificationStyle.getName() : null;
            i = name == null ? 0 : name.equals(Notification.BigTextStyle.class.getName()) ? 2 : name.equals(Notification.BigPictureStyle.class.getName()) ? 1 : name.equals(Notification.InboxStyle.class.getName()) ? 5 : name.equals(Notification.MediaStyle.class.getName()) ? 6 : name.equals(Notification.DecoratedCustomViewStyle.class.getName()) ? 4 : name.equals(Notification.MessagingStyle.class.getName()) ? 7 : name.equals(Notification.CallStyle.class.getName()) ? 3 : -1000;
        }
        boolean z = (notification.contentView == null && notification.bigContentView == null) ? false : true;
        int iComputeBundleSize4 = NotificationMemoryMeter.computeBundleSize(bundle);
        int i5 = iComputeBundleSize + iComputeParcelableUse5 + iComputeBundleSize2 + iComputeBundleSize3 + iComputeParcelableUse6;
        NotificationObjectUsage notificationObjectUsage = new NotificationObjectUsage();
        notificationObjectUsage.smallIcon = iComputeIconUse2;
        notificationObjectUsage.largeIcon = iComputeIconUse3;
        notificationObjectUsage.extras = iComputeBundleSize4;
        notificationObjectUsage.style = i;
        notificationObjectUsage.styleIcon = i4 + iComputeIconUse + iComputeParcelableUse3 + iComputeParcelableUse4 + iComputeIconUse4 + iComputeIconUse5;
        notificationObjectUsage.bigPicture = iComputeParcelableUse2;
        notificationObjectUsage.extender = i5;
        notificationObjectUsage.hasCustomView = z;
        VarHandle.storeStoreFence();
        ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
        if (expandableNotificationRow == null) {
            listPlus = EmptyList.INSTANCE;
        } else {
            ViewType viewType = ViewType.PRIVATE_EXPANDED_VIEW;
            View[] viewArr = new View[1];
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            viewArr[0] = notificationContentView != null ? notificationContentView.mExpandedChild : null;
            NotificationViewUsage viewUsage = NotificationMemoryViewWalker.getViewUsage(viewType, viewArr, new HashSet());
            ViewType viewType2 = ViewType.PRIVATE_CONTRACTED_VIEW;
            View[] viewArr2 = new View[1];
            NotificationContentView notificationContentView2 = expandableNotificationRow.mPrivateLayout;
            viewArr2[0] = notificationContentView2 != null ? notificationContentView2.mContractedChild : null;
            NotificationViewUsage viewUsage2 = NotificationMemoryViewWalker.getViewUsage(viewType2, viewArr2, new HashSet());
            ViewType viewType3 = ViewType.PRIVATE_HEADS_UP_VIEW;
            View[] viewArr3 = new View[1];
            NotificationContentView notificationContentView3 = expandableNotificationRow.mPrivateLayout;
            viewArr3[0] = notificationContentView3 != null ? notificationContentView3.mHeadsUpChild : null;
            NotificationViewUsage viewUsage3 = NotificationMemoryViewWalker.getViewUsage(viewType3, viewArr3, new HashSet());
            ViewType viewType4 = ViewType.PUBLIC_VIEW;
            View[] viewArr4 = new View[3];
            NotificationContentView notificationContentView4 = expandableNotificationRow.mPublicLayout;
            viewArr4[0] = notificationContentView4 != null ? notificationContentView4.mExpandedChild : null;
            viewArr4[1] = notificationContentView4 != null ? notificationContentView4.mContractedChild : null;
            viewArr4[2] = notificationContentView4 != null ? notificationContentView4.mHeadsUpChild : null;
            List listFilterNotNull = CollectionsKt.filterNotNull(Arrays.asList(viewUsage, viewUsage2, viewUsage3, NotificationMemoryViewWalker.getViewUsage(viewType4, viewArr4, new HashSet())));
            if (listFilterNotNull.isEmpty()) {
                listPlus = EmptyList.INSTANCE;
            } else {
                HashSet hashSet2 = new HashSet();
                ViewType viewType5 = ViewType.TOTAL;
                View[] viewArr5 = new View[6];
                NotificationContentView notificationContentView5 = expandableNotificationRow.mPrivateLayout;
                viewArr5[0] = notificationContentView5 != null ? notificationContentView5.mExpandedChild : null;
                viewArr5[1] = notificationContentView5 != null ? notificationContentView5.mContractedChild : null;
                viewArr5[2] = notificationContentView5 != null ? notificationContentView5.mHeadsUpChild : null;
                NotificationContentView notificationContentView6 = expandableNotificationRow.mPublicLayout;
                viewArr5[3] = notificationContentView6 != null ? notificationContentView6.mExpandedChild : null;
                viewArr5[4] = notificationContentView6 != null ? notificationContentView6.mContractedChild : null;
                viewArr5[5] = notificationContentView6 != null ? notificationContentView6.mHeadsUpChild : null;
                NotificationViewUsage viewUsage4 = NotificationMemoryViewWalker.getViewUsage(viewType5, viewArr5, hashSet2);
                listPlus = viewUsage4 == null ? listFilterNotNull : CollectionsKt.plus(listFilterNotNull, viewUsage4);
            }
        }
        packageName.getClass();
        String strLogKey = NotificationUtils.logKey(notificationEntry.mSbn.getKey());
        Notification notification2 = notificationEntry.mSbn.getNotification();
        NotificationMemoryUsage notificationMemoryUsage = new NotificationMemoryUsage();
        notificationMemoryUsage.packageName = packageName;
        notificationMemoryUsage.uid = uid;
        notificationMemoryUsage.notificationKey = strLogKey;
        notificationMemoryUsage.notification = notification2;
        notificationMemoryUsage.objectUsage = notificationObjectUsage;
        notificationMemoryUsage.viewUsage = listPlus;
        VarHandle.storeStoreFence();
        return notificationMemoryUsage;
    }
}
