package com.android.systemui.media.taptotransfer.sender;

import android.media.MediaRoute2Info;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import com.android.systemui.statusbar.CommandQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttSenderCoordinator$commandQueueCallbacks$1 implements CommandQueue.Callbacks {
    public /* synthetic */ MediaTttSenderCoordinator this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void updateMediaTapToTransferSenderDisplay(int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        MediaTttSenderCoordinator.access$updateMediaTapToTransferSenderDisplay(this.this$0, i, mediaRoute2Info, iUndoMediaTransferCallback);
    }
}
