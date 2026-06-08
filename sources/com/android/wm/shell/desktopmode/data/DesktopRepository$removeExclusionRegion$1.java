package com.android.wm.shell.desktopmode.data;

import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$removeExclusionRegion$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopRepository this$0;

    public /* synthetic */ DesktopRepository$removeExclusionRegion$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DesktopRepository desktopRepository = this.this$0;
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = desktopRepository.desktopGestureExclusionListener;
                if (edgeBackGestureHandler$$ExternalSyntheticLambda2 != null) {
                    edgeBackGestureHandler$$ExternalSyntheticLambda2.accept(DesktopRepository.access$calculateDesktopExclusionRegion(desktopRepository));
                }
                break;
            case 1:
                DesktopRepository desktopRepository2 = this.this$0;
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda22 = desktopRepository2.desktopGestureExclusionListener;
                if (edgeBackGestureHandler$$ExternalSyntheticLambda22 != null) {
                    edgeBackGestureHandler$$ExternalSyntheticLambda22.accept(DesktopRepository.access$calculateDesktopExclusionRegion(desktopRepository2));
                }
                break;
            default:
                DesktopRepository desktopRepository3 = this.this$0;
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda23 = desktopRepository3.desktopGestureExclusionListener;
                if (edgeBackGestureHandler$$ExternalSyntheticLambda23 != null) {
                    edgeBackGestureHandler$$ExternalSyntheticLambda23.accept(DesktopRepository.access$calculateDesktopExclusionRegion(desktopRepository3));
                }
                break;
        }
    }
}
