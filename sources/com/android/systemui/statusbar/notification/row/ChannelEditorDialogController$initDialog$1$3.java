package com.android.systemui.statusbar.notification.row;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.NotificationChannel;
import android.content.DialogInterface;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChannelEditorDialogController$initDialog$1$3 implements DialogInterface.OnShowListener {
    public /* synthetic */ ChannelEditorListView $listView;
    public /* synthetic */ ChannelEditorDialogController this$0;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        ChannelEditorListView channelEditorListView = this.$listView;
        if (channelEditorListView != null) {
            NotificationChannel notificationChannel = this.this$0.channel;
            notificationChannel.getClass();
            Assert.isMainThread();
            for (ChannelRow channelRow : channelEditorListView.channelRows) {
                if (Intrinsics.areEqual(channelRow.channel, notificationChannel)) {
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(channelRow.highlightColor));
                    valueAnimatorOfObject.setDuration(200L);
                    ChannelRow$playHighlight$1 channelRow$playHighlight$1 = new ChannelRow$playHighlight$1();
                    channelRow$playHighlight$1.this$0 = channelRow;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfObject.addUpdateListener(channelRow$playHighlight$1);
                    valueAnimatorOfObject.setRepeatMode(2);
                    valueAnimatorOfObject.setRepeatCount(5);
                    valueAnimatorOfObject.start();
                }
            }
        }
    }
}
