package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.os.IBinder;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBarDisableFlagsInteractor implements CoreStartable {
    public CoroutineDispatcher backgroundDispatcher;
    public Context context;
    public DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 disableFlagsForUserId;
    public IBinder disableToken;
    public IStatusBarService statusBarService;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
