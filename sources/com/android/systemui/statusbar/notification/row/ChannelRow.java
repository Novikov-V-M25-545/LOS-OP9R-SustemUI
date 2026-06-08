package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.Utils;
import com.android.wm.shell.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelRow extends LinearLayout {
    public NotificationChannel channel;
    public TextView channelDescription;
    public TextView channelName;
    public ChannelEditorDialogController controller;
    public final int highlightColor;

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public MaterialSwitch f59switch;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ChannelRow$onFinishInflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ ChannelRow this$0;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            int originalImportance;
            ChannelRow channelRow = this.this$0;
            NotificationChannel notificationChannel = channelRow.channel;
            if (notificationChannel != null) {
                ChannelEditorDialogController channelEditorDialogController = channelRow.controller;
                if (channelEditorDialogController == null) {
                    channelEditorDialogController = null;
                }
                if (z) {
                    originalImportance = notificationChannel.getOriginalImportance();
                    if (originalImportance < 2) {
                        originalImportance = 2;
                    }
                } else {
                    originalImportance = 0;
                }
                channelEditorDialogController.getClass();
                if (notificationChannel.getImportance() == originalImportance) {
                    channelEditorDialogController.edits.remove(notificationChannel);
                } else {
                    channelEditorDialogController.edits.put(notificationChannel, Integer.valueOf(originalImportance));
                }
                ChannelEditorDialog channelEditorDialog = channelEditorDialogController.dialog;
                ChannelEditorDialog channelEditorDialog2 = channelEditorDialog != null ? channelEditorDialog : null;
                boolean z2 = (channelEditorDialogController.edits.isEmpty() && Boolean.valueOf(channelEditorDialogController.appNotificationsEnabled).equals(channelEditorDialogController.appNotificationsCurrentlyEnabled)) ? false : true;
                TextView textView = (TextView) channelEditorDialog2.findViewById(R.id.done_button);
                if (textView != null) {
                    textView.setText(z2 ? R.string.inline_ok_button : R.string.inline_done_button);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ChannelRow$onFinishInflate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ChannelRow this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaterialSwitch materialSwitch = this.this$0.f59switch;
            if (materialSwitch == null) {
                materialSwitch = null;
            }
            materialSwitch.toggle();
        }
    }

    public ChannelRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.highlightColor = Utils.getColorAttrDefaultColor(android.R.attr.colorControlHighlight, 0, getContext());
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.channelName = (TextView) requireViewById(R.id.channel_name);
        this.channelDescription = (TextView) requireViewById(R.id.channel_description);
        MaterialSwitch materialSwitch = (MaterialSwitch) requireViewById(R.id.material_toggle);
        this.f59switch = materialSwitch;
        if (materialSwitch == null) {
            materialSwitch = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch.setOnCheckedChangeListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass2);
    }
}
