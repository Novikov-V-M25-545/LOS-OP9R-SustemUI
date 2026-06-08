package com.android.systemui.shade;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeControllerImpl f$0;

    public /* synthetic */ ShadeControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ShadeControllerImpl shadeControllerImpl = this.f$0;
        switch (i) {
            case 0:
                shadeControllerImpl.animateCollapseShade(0, true, false, 1.0f);
                break;
            case 1:
                shadeControllerImpl.animateCollapseShade(0);
                break;
            case 2:
                shadeControllerImpl.runPostCollapseActions();
                break;
            case 3:
                shadeControllerImpl.collapseShadeInternal();
                break;
            default:
                shadeControllerImpl.animateExpandQs$1();
                break;
        }
    }
}
