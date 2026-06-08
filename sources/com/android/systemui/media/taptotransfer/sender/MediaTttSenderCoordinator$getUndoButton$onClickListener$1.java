package com.android.systemui.media.taptotransfer.sender;

import android.media.MediaRoute2Info;
import android.util.Log;
import android.view.View;
import com.android.internal.logging.InstanceId;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttSenderCoordinator$getUndoButton$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ int $newState;
    public /* synthetic */ MediaRoute2Info $routeInfo;
    public /* synthetic */ MediaTttSenderUiEvents $uiEvent;
    public /* synthetic */ IUndoMediaTransferCallback $undoCallback;
    public /* synthetic */ MediaTttSenderCoordinator this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaTttSenderUiEventLogger mediaTttSenderUiEventLogger = this.this$0.uiEventLogger;
        MediaTttSenderUiEvents mediaTttSenderUiEvents = this.$uiEvent;
        InstanceId instanceId = this.$instanceId;
        mediaTttSenderUiEventLogger.getClass();
        if (mediaTttSenderUiEvents == MediaTttSenderUiEvents.MEDIA_TTT_SENDER_UNDO_TRANSFER_TO_RECEIVER_CLICKED || mediaTttSenderUiEvents == MediaTttSenderUiEvents.MEDIA_TTT_SENDER_UNDO_TRANSFER_TO_THIS_DEVICE_CLICKED) {
            mediaTttSenderUiEventLogger.logger.log(mediaTttSenderUiEvents, instanceId);
        } else {
            String simpleName = Reflection.getOrCreateKotlinClass(MediaTttSenderUiEventLogger.class).getSimpleName();
            simpleName.getClass();
            Log.w(simpleName, "Must pass an undo-specific UiEvent.");
        }
        this.$undoCallback.onUndoTriggered();
        MediaTttSenderCoordinator.access$updateMediaTapToTransferSenderDisplay(this.this$0, this.$newState, this.$routeInfo, null);
    }
}
