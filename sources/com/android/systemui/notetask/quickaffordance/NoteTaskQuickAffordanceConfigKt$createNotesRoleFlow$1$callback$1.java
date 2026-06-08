package com.android.systemui.notetask.quickaffordance;

import android.app.role.OnRoleHoldersChangedListener;
import android.os.UserHandle;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.notetask.NoteTaskInfoResolver;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskQuickAffordanceConfigKt$createNotesRoleFlow$1$callback$1 implements OnRoleHoldersChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ NoteTaskController $noteTaskController;
    public /* synthetic */ NoteTaskInfoResolver $noteTaskInfoResolver;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        if (str.hashCode() == 723656309 && str.equals("android.app.role.NOTES")) {
            ProducerScope producerScope = this.$$this$callbackFlow;
            NoteTaskInfoResolver noteTaskInfoResolver = this.$noteTaskInfoResolver;
            NoteTaskController noteTaskController = this.$noteTaskController;
            NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QUICK_AFFORDANCE;
            UserHandle userForHandlingNotesTaking = noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint);
            String str2 = NoteTaskInfoResolver.TAG;
            ChannelsKt.trySendBlocking(producerScope, Boolean.valueOf(noteTaskInfoResolver.resolveInfo(noteTaskEntryPoint, false, userForHandlingNotesTaking) != null));
        }
    }
}
