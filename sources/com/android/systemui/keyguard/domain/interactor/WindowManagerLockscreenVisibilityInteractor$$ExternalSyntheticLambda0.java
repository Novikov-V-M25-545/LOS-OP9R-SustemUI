package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return (StateFlow) ((DeviceEntryInteractor) ((Lazy) obj).get()).isDeviceEnteredDirectly$delegate.getValue();
            default:
                StateFlow stateFlow = (StateFlow) ((WindowManagerLockscreenVisibilityInteractor) obj).isDeviceEnteredDirectly$delegate.getValue();
                WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(1);
                windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1;
        }
    }
}
