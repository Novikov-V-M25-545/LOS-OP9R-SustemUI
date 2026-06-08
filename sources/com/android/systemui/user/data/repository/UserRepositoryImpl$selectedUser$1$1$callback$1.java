package com.android.systemui.user.data.repository;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.data.model.SelectionStatus;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRepositoryImpl$selectedUser$1$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $currentSelectionStatus;
    public /* synthetic */ UserRepositoryImpl $this_run;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onBeforeUserSwitching() {
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(this.$currentSelectionStatus, this.$$this$conflatedCallbackFlow, this.$this_run, SelectionStatus.SELECTION_IN_PROGRESS);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        Ref$ObjectRef ref$ObjectRef = this.$currentSelectionStatus;
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(ref$ObjectRef, this.$$this$conflatedCallbackFlow, this.$this_run, (SelectionStatus) ref$ObjectRef.element);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        UserRepositoryImpl$selectedUser$1$1.invokeSuspend$send(this.$currentSelectionStatus, this.$$this$conflatedCallbackFlow, this.$this_run, SelectionStatus.SELECTION_COMPLETE);
    }
}
