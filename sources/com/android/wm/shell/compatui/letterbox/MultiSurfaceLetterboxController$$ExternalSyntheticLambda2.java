package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiSurfaceLetterboxController f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MultiSurfaceLetterboxController multiSurfaceLetterboxController = this.f$0;
                SurfaceControl.Transaction transaction = this.f$1;
                SurfaceControl surfaceControl = (SurfaceControl) this.f$2;
                LetterboxKey letterboxKey = (LetterboxKey) this.f$3;
                return LetterboxSurfaceBuilder.createSurface$default(multiSurfaceLetterboxController.letterboxBuilder, transaction, surfaceControl, "ShellLetterboxSurface-" + letterboxKey + "-" + ((String) obj), "MultiSurfaceLetterboxController#createLetterboxSurface");
            default:
                MultiSurfaceLetterboxController multiSurfaceLetterboxController2 = this.f$0;
                SurfaceControl.Transaction transaction2 = this.f$1;
                Rect rect = (Rect) this.f$2;
                Rect rect2 = (Rect) this.f$3;
                LetterboxSurfaces letterboxSurfaces = (LetterboxSurfaces) obj;
                multiSurfaceLetterboxController2.getClass();
                SurfaceControl surfaceControl2 = letterboxSurfaces.leftSurface;
                if (surfaceControl2 != null) {
                    Rect rect3 = new Rect(rect.left, rect.top, rect2.left, rect.bottom);
                    transaction2.setPosition(surfaceControl2, rect3.left, rect3.top).setWindowCrop(surfaceControl2, rect3.width(), rect3.height()).setVisibility(surfaceControl2, !rect3.isEmpty());
                }
                SurfaceControl surfaceControl3 = letterboxSurfaces.rightSurface;
                if (surfaceControl3 != null) {
                    Rect rect4 = new Rect(rect2.right, rect.top, rect.right, rect.bottom);
                    transaction2.setPosition(surfaceControl3, rect4.left, rect4.top).setWindowCrop(surfaceControl3, rect4.width(), rect4.height()).setVisibility(surfaceControl3, !rect4.isEmpty());
                }
                SurfaceControl surfaceControl4 = letterboxSurfaces.topSurface;
                if (surfaceControl4 != null) {
                    Rect rect5 = new Rect(rect.left, rect.top, rect.right, rect2.top);
                    transaction2.setPosition(surfaceControl4, rect5.left, rect5.top).setWindowCrop(surfaceControl4, rect5.width(), rect5.height()).setVisibility(surfaceControl4, !rect5.isEmpty());
                }
                SurfaceControl surfaceControl5 = letterboxSurfaces.bottomSurface;
                if (surfaceControl5 != null) {
                    Rect rect6 = new Rect(rect.left, rect2.bottom, rect.right, rect.bottom);
                    transaction2.setPosition(surfaceControl5, rect6.left, rect6.top).setWindowCrop(surfaceControl5, rect6.width(), rect6.height()).setVisibility(surfaceControl5, !rect6.isEmpty());
                }
                return Unit.INSTANCE;
        }
    }
}
