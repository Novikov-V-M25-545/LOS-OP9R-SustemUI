package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.settings.UserTracker;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1$callback$1 implements UserTracker.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        Object next;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((UserInfo) next).isManagedProfile()) {
                    break;
                }
            }
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(next);
    }
}
