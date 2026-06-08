package com.android.systemui.dreams;

import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayService f$0;

    public /* synthetic */ DreamOverlayService$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        DreamOverlayService dreamOverlayService = this.f$0;
        switch (i) {
            case 0:
                boolean z = DreamOverlayService.DEBUG;
                dreamOverlayService.mCommunalAvailable = ((Boolean) obj).booleanValue();
                if (dreamOverlayService.mStarted && !dreamOverlayService.mCommunalSettingsInteractor.repository.getV2FlagEnabled()) {
                    dreamOverlayService.redirectWake(dreamOverlayService.mCommunalAvailable);
                    break;
                }
                break;
            case 1:
                boolean z2 = DreamOverlayService.DEBUG;
                dreamOverlayService.getClass();
                DreamOverlayService$$ExternalSyntheticLambda9 dreamOverlayService$$ExternalSyntheticLambda9 = new DreamOverlayService$$ExternalSyntheticLambda9(0);
                dreamOverlayService$$ExternalSyntheticLambda9.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda9.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute(dreamOverlayService$$ExternalSyntheticLambda9, "bouncer showing changed");
                break;
            case 2:
                boolean z3 = DreamOverlayService.DEBUG;
                dreamOverlayService.getClass();
                DreamOverlayService$$ExternalSyntheticLambda8 dreamOverlayService$$ExternalSyntheticLambda8 = new DreamOverlayService$$ExternalSyntheticLambda8(0);
                dreamOverlayService$$ExternalSyntheticLambda8.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda8.f$1 = (Set) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute(dreamOverlayService$$ExternalSyntheticLambda8, "overlays changed");
                break;
            default:
                boolean z4 = DreamOverlayService.DEBUG;
                dreamOverlayService.getClass();
                DreamOverlayService$$ExternalSyntheticLambda9 dreamOverlayService$$ExternalSyntheticLambda92 = new DreamOverlayService$$ExternalSyntheticLambda9(1);
                dreamOverlayService$$ExternalSyntheticLambda92.f$0 = dreamOverlayService;
                dreamOverlayService$$ExternalSyntheticLambda92.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                dreamOverlayService.dreamScopedExecute(dreamOverlayService$$ExternalSyntheticLambda92, "update biometric prompt showing");
                break;
        }
    }
}
