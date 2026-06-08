package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MultiSurfaceLetterboxController$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 multiSurfaceLetterboxController$$ExternalSyntheticLambda2 = this.f$0;
        Integer num = (Integer) obj;
        num.getClass();
        SurfaceControl surfaceControl = (SurfaceControl) multiSurfaceLetterboxController$$ExternalSyntheticLambda2.invoke("Left");
        SurfaceControl surfaceControl2 = (SurfaceControl) multiSurfaceLetterboxController$$ExternalSyntheticLambda2.invoke("Top");
        SurfaceControl surfaceControl3 = (SurfaceControl) multiSurfaceLetterboxController$$ExternalSyntheticLambda2.invoke("Right");
        SurfaceControl surfaceControl4 = (SurfaceControl) multiSurfaceLetterboxController$$ExternalSyntheticLambda2.invoke("Bottom");
        LetterboxSurfaces letterboxSurfaces = new LetterboxSurfaces();
        letterboxSurfaces.leftSurface = surfaceControl;
        letterboxSurfaces.topSurface = surfaceControl2;
        letterboxSurfaces.rightSurface = surfaceControl3;
        letterboxSurfaces.bottomSurface = surfaceControl4;
        ((Map) obj2).put(num, letterboxSurfaces);
        return Unit.INSTANCE;
    }
}
