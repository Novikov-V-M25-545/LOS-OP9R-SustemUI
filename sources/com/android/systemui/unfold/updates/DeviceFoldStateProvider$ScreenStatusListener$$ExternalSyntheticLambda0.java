package com.android.systemui.unfold.updates;

import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.unfold.updates.hinge.HingeAngleProvider;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceFoldStateProvider f$0;

    public /* synthetic */ DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DeviceFoldStateProvider deviceFoldStateProvider = this.f$0;
        switch (i) {
            case 0:
                if (!deviceFoldStateProvider.isFolded && !deviceFoldStateProvider.isUnfoldHandled) {
                    Iterator it = deviceFoldStateProvider.outputListeners.iterator();
                    while (it.hasNext()) {
                        ((FoldStateProvider.FoldUpdatesListener) it.next()).onUnfoldedScreenAvailable();
                    }
                    deviceFoldStateProvider.isUnfoldHandled = true;
                }
                break;
            case 1:
                deviceFoldStateProvider.isScreenOn = false;
                HingeAngleProvider hingeAngleProvider = deviceFoldStateProvider.hingeAngleProvider;
                deviceFoldStateProvider.assertInProgressThread$2();
                if (!deviceFoldStateProvider.isScreenOn || deviceFoldStateProvider.isFolded) {
                    hingeAngleProvider.stop();
                } else {
                    hingeAngleProvider.start();
                }
                break;
            default:
                deviceFoldStateProvider.isScreenOn = true;
                HingeAngleProvider hingeAngleProvider2 = deviceFoldStateProvider.hingeAngleProvider;
                deviceFoldStateProvider.assertInProgressThread$2();
                if (!deviceFoldStateProvider.isScreenOn || deviceFoldStateProvider.isFolded) {
                    hingeAngleProvider2.stop();
                } else {
                    hingeAngleProvider2.start();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
