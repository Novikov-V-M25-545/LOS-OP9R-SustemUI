package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.domain.interactor.SharedPreferencesInteractor;
import com.android.systemui.domain.interactor.SharedPreferencesInteractor$sharedPreferences$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsSharedPreferencesInteractor {
    public final ReadonlyStateFlow sharedPreferences;

    public NotificationsSharedPreferencesInteractor(SharedPreferencesInteractor sharedPreferencesInteractor, CoroutineScope coroutineScope) {
        Flow flow = sharedPreferencesInteractor.userInteractor.selectedUser;
        SharedPreferencesInteractor$sharedPreferences$$inlined$map$1 sharedPreferencesInteractor$sharedPreferences$$inlined$map$1 = new SharedPreferencesInteractor$sharedPreferences$$inlined$map$1();
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        sharedPreferencesInteractor$sharedPreferences$$inlined$map$1.this$0 = sharedPreferencesInteractor;
        VarHandle.storeStoreFence();
        this.sharedPreferences = FlowKt.stateIn(FlowKt.flowOn(sharedPreferencesInteractor$sharedPreferences$$inlined$map$1, sharedPreferencesInteractor.bgDispatcher), coroutineScope, SharingStarted.Companion.Eagerly, null);
    }
}
