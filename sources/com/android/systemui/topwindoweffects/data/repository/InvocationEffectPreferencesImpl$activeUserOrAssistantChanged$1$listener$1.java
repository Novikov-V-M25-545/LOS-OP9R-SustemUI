package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.OnRoleHoldersChangedListener;
import android.app.role.RoleManager;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.user.data.model.SelectedUserModel;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1 implements OnRoleHoldersChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ RoleManager $roleManager;
    public /* synthetic */ InvocationEffectPreferencesImpl this$0;

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        if (str.hashCode() == 1634943122 && str.equals("android.app.role.ASSISTANT")) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            String str2 = (String) CollectionsKt.firstOrNull(this.$roleManager.getRoleHoldersAsUser("android.app.role.ASSISTANT", ((SelectedUserModel) this.this$0.userRepository.selectedUser.$$delegate_0.getValue()).userInfo.getUserHandle()));
            if (str2 == null) {
                str2 = "";
            }
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(str2);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("InvocationEffectPreferences", "Failed to send updated currentlyActiveAssistantName due to role change - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
        }
    }
}
