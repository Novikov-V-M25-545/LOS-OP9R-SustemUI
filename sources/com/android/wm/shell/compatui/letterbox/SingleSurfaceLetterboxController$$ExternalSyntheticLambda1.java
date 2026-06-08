package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SingleSurfaceLetterboxController$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SingleSurfaceLetterboxController f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ LetterboxKey f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SingleSurfaceLetterboxController singleSurfaceLetterboxController = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        SurfaceControl surfaceControl = this.f$2;
        LetterboxKey letterboxKey = this.f$3;
        Integer num = (Integer) obj;
        num.getClass();
        ((Map) obj2).put(num, LetterboxSurfaceBuilder.createSurface$default(singleSurfaceLetterboxController.letterboxBuilder, transaction, surfaceControl, "ShellLetterboxSurface-" + letterboxKey, "LetterboxController-createLetterboxSurface"));
        return Unit.INSTANCE;
    }
}
