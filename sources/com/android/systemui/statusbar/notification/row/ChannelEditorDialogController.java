package com.android.systemui.statusbar.notification.row;

import android.app.Dialog;
import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.notification.row.ChannelEditorDialog;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.DistinctIterator;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$sortedWith$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorDialogController {
    public Drawable appIcon;
    public String appName;
    public Boolean appNotificationsCurrentlyEnabled;
    public Integer appUid;
    public NotificationChannel channel;
    public ChannelEditorDialog dialog;
    public final ChannelEditorDialog.Builder dialogBuilder;
    public final INotificationManager noMan;
    public OnChannelEditorDialogFinishedListener onFinishListener;
    public NotificationInfo.OnSettingsClickListener onSettingsClickListener;
    public String packageName;
    public boolean prepared;
    public final ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public final List channelList = new ArrayList();
    public final Map edits = new LinkedHashMap();
    public boolean appNotificationsEnabled = true;
    public final HashMap groupNameLookup = new HashMap();
    public final List channelGroupList = new ArrayList();
    public final int wmFlags = -2130444288;

    public ChannelEditorDialogController(ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, INotificationManager iNotificationManager, ChannelEditorDialog.Builder builder) {
        this.shadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        this.noMan = iNotificationManager;
        this.dialogBuilder = builder;
    }

    public final void apply() {
        for (Map.Entry entry : this.edits.entrySet()) {
            NotificationChannel notificationChannel = (NotificationChannel) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (notificationChannel.getImportance() != iIntValue) {
                try {
                    notificationChannel.setImportance(iIntValue);
                    INotificationManager iNotificationManager = this.noMan;
                    String str = this.packageName;
                    str.getClass();
                    Integer num = this.appUid;
                    num.getClass();
                    iNotificationManager.updateNotificationChannelForPackage(str, num.intValue(), notificationChannel);
                } catch (Exception e) {
                    Log.e("ChannelDialogController", "Unable to update notification importance", e);
                }
            }
        }
        if (Boolean.valueOf(this.appNotificationsEnabled).equals(this.appNotificationsCurrentlyEnabled)) {
            return;
        }
        boolean z = this.appNotificationsEnabled;
        try {
            INotificationManager iNotificationManager2 = this.noMan;
            String str2 = this.packageName;
            str2.getClass();
            Integer num2 = this.appUid;
            num2.getClass();
            iNotificationManager2.setNotificationsEnabledForPackage(str2, num2.intValue(), z);
        } catch (Exception e2) {
            Log.e("ChannelDialogController", "Error calling NoMan", e2);
        }
    }

    public final void done() {
        this.appIcon = null;
        this.appUid = null;
        this.packageName = null;
        this.appName = null;
        this.appNotificationsCurrentlyEnabled = null;
        this.edits.clear();
        this.channelList.clear();
        this.groupNameLookup.clear();
        ChannelEditorDialog channelEditorDialog = this.dialog;
        (channelEditorDialog != null ? channelEditorDialog : null).dismiss();
    }

    public final void launchSettings(View view) {
        NotificationInfo.OnSettingsClickListener onSettingsClickListener = this.onSettingsClickListener;
        if (onSettingsClickListener != null) {
            NotificationChannel notificationChannel = this.channel;
            Integer num = this.appUid;
            num.getClass();
            onSettingsClickListener.onClick(notificationChannel, num.intValue());
        }
    }

    public final void prepareDialogForApp(String str, String str2, int i, NotificationChannel notificationChannel, Drawable drawable, NotificationInfo.OnSettingsClickListener onSettingsClickListener) {
        boolean zAreNotificationsEnabledForPackage;
        List list;
        this.appName = str;
        this.packageName = str2;
        this.appUid = Integer.valueOf(i);
        this.appIcon = drawable;
        int i2 = 0;
        try {
            INotificationManager iNotificationManager = this.noMan;
            String str3 = this.packageName;
            str3.getClass();
            Integer num = this.appUid;
            num.getClass();
            zAreNotificationsEnabledForPackage = iNotificationManager.areNotificationsEnabledForPackage(str3, num.intValue());
        } catch (Exception e) {
            Log.e("ChannelDialogController", "Error calling NoMan", e);
            zAreNotificationsEnabledForPackage = false;
        }
        this.appNotificationsEnabled = zAreNotificationsEnabledForPackage;
        this.onSettingsClickListener = onSettingsClickListener;
        this.channel = notificationChannel;
        this.appNotificationsCurrentlyEnabled = Boolean.valueOf(zAreNotificationsEnabledForPackage);
        this.channelGroupList.clear();
        List list2 = this.channelGroupList;
        try {
            INotificationManager iNotificationManager2 = this.noMan;
            String str4 = this.packageName;
            str4.getClass();
            Integer num2 = this.appUid;
            num2.getClass();
            list = iNotificationManager2.getRecentBlockedNotificationChannelGroupsForPackage(str4, num2.intValue()).getList();
            if (list == null) {
                list = null;
            }
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
        } catch (Exception e2) {
            Log.e("ChannelDialogController", "Error fetching channel groups", e2);
            list = EmptyList.INSTANCE;
        }
        list2.addAll(list);
        for (NotificationChannelGroup notificationChannelGroup : this.channelGroupList) {
            if (notificationChannelGroup.getId() != null) {
                this.groupNameLookup.put(notificationChannelGroup.getId(), notificationChannelGroup.getName());
            }
        }
        this.channelList.clear();
        NotificationChannel notificationChannel2 = this.channel;
        notificationChannel2.getClass();
        if (!"miscellaneous".equals(notificationChannel2.getId())) {
            List list3 = this.channelList;
            NotificationChannel notificationChannel3 = this.channel;
            notificationChannel3.getClass();
            list3.add(0, notificationChannel3);
            List list4 = this.channelList;
            SequencesKt___SequencesKt$sortedWith$1 sequencesKt___SequencesKt$sortedWith$1SortedWith = SequencesKt.sortedWith(SequencesKt.flatMap(CollectionsKt.asSequence(this.channelGroupList), new ChannelEditorDialogController$$ExternalSyntheticLambda1(i2)), new ChannelEditorDialogController$getDisplayableChannels$$inlined$compareBy$1());
            ChannelEditorDialogController$$ExternalSyntheticLambda0 channelEditorDialogController$$ExternalSyntheticLambda0 = new ChannelEditorDialogController$$ExternalSyntheticLambda0();
            channelEditorDialogController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            FilteringSequence filteringSequenceFilterNot = SequencesKt.filterNot(sequencesKt___SequencesKt$sortedWith$1SortedWith, channelEditorDialogController$$ExternalSyntheticLambda0);
            SaverKt$$ExternalSyntheticLambda1 saverKt$$ExternalSyntheticLambda1 = new SaverKt$$ExternalSyntheticLambda1();
            Iterator it = filteringSequenceFilterNot.iterator();
            DistinctIterator distinctIterator = new DistinctIterator();
            distinctIterator.source = it;
            distinctIterator.keySelector = saverKt$$ExternalSyntheticLambda1;
            distinctIterator.observed = new HashSet();
            VarHandle.storeStoreFence();
            while (distinctIterator.hasNext()) {
                list4.add(distinctIterator.next());
            }
        }
        Context context = this.shadeDialogContextInteractor.getContext();
        ChannelEditorDialog.Builder builder = this.dialogBuilder;
        builder.context = context;
        Context context2 = builder.context;
        if (context2 == null) {
            context2 = null;
        }
        ChannelEditorDialog channelEditorDialog = new ChannelEditorDialog(context2, R.style.Theme_SystemUI_Dialog);
        this.dialog = channelEditorDialog;
        Window window = channelEditorDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        ChannelEditorDialog channelEditorDialog2 = this.dialog;
        if (channelEditorDialog2 == null) {
            channelEditorDialog2 = null;
        }
        channelEditorDialog2.setTitle(" ");
        ChannelEditorDialog channelEditorDialog3 = this.dialog;
        Dialog dialog = channelEditorDialog3 != null ? channelEditorDialog3 : null;
        dialog.setContentView(R.layout.notif_half_shelf);
        dialog.setCanceledOnTouchOutside(true);
        ChannelEditorDialogController$initDialog$1$1 channelEditorDialogController$initDialog$1$1 = new ChannelEditorDialogController$initDialog$1$1();
        channelEditorDialogController$initDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(channelEditorDialogController$initDialog$1$1);
        ChannelEditorListView channelEditorListView = (ChannelEditorListView) dialog.findViewById(R.id.half_shelf_container);
        if (channelEditorListView != null) {
            channelEditorListView.controller = this;
            channelEditorListView.appIcon = this.appIcon;
            channelEditorListView.appName = this.appName;
            channelEditorListView.channels = this.channelList;
            channelEditorListView.updateRows();
        }
        ChannelEditorDialogController$initDialog$1$3 channelEditorDialogController$initDialog$1$3 = new ChannelEditorDialogController$initDialog$1$3();
        channelEditorDialogController$initDialog$1$3.$listView = channelEditorListView;
        channelEditorDialogController$initDialog$1$3.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnShowListener(channelEditorDialogController$initDialog$1$3);
        TextView textView = (TextView) dialog.findViewById(R.id.done_button);
        if (textView != null) {
            ChannelEditorDialogController$initDialog$1$4 channelEditorDialogController$initDialog$1$4 = new ChannelEditorDialogController$initDialog$1$4(0);
            channelEditorDialogController$initDialog$1$4.this$0 = this;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(channelEditorDialogController$initDialog$1$4);
        }
        TextView textView2 = (TextView) dialog.findViewById(R.id.see_more_button);
        if (textView2 != null) {
            ChannelEditorDialogController$initDialog$1$4 channelEditorDialogController$initDialog$1$42 = new ChannelEditorDialogController$initDialog$1$4(1);
            channelEditorDialogController$initDialog$1$42.this$0 = this;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(channelEditorDialogController$initDialog$1$42);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
            window2.addFlags(this.wmFlags);
            window2.setType(2017);
            window2.setWindowAnimations(android.R.style.Animation.InputMethod);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.format = -3;
            attributes.setTitle("ChannelEditorDialogController");
            attributes.gravity = 81;
            attributes.setFitInsetsTypes(window2.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
            attributes.width = -1;
            attributes.height = -2;
            window2.setAttributes(attributes);
        }
        this.prepared = true;
    }

    public static /* synthetic */ void getChannelList$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    public static /* synthetic */ void getGroupNameLookup$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
