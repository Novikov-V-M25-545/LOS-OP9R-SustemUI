package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.scene.shared.model.Overlays;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayService dreamOverlayService = (DreamOverlayService) this.f$0;
                Set set = (Set) this.f$1;
                boolean z = DreamOverlayService.DEBUG;
                boolean zContains = set.contains(Overlays.Bouncer);
                if (dreamOverlayService.mBouncerShowing != zContains) {
                    dreamOverlayService.mBouncerShowing = zContains;
                    dreamOverlayService.updateLifecycleStateLocked();
                    dreamOverlayService.updateGestureBlockingLocked();
                    break;
                }
                break;
            default:
                DreamOverlayService.AnonymousClass2 anonymousClass2 = (DreamOverlayService.AnonymousClass2) this.f$0;
                Boolean bool = (Boolean) this.f$1;
                if (anonymousClass2.this$0.mCommunalVisible != bool.booleanValue()) {
                    anonymousClass2.this$0.mCommunalVisible = bool.booleanValue();
                    anonymousClass2.this$0.updateLifecycleStateLocked();
                    break;
                }
                break;
        }
    }
}
