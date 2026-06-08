package com.android.wm.shell.compatui.letterbox;

import android.os.Handler;
import android.view.SurfaceControl;
import com.android.wm.shell.compatui.letterbox.LetterboxInputDetector;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LetterboxInputController$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SurfaceControl.Transaction f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceControl.Transaction transaction = this.f$0;
        LetterboxInputDetector letterboxInputDetector = ((LetterboxInputItems) obj).inputDetector;
        LetterboxInputDetector.InputDetectorState inputDetectorState = letterboxInputDetector.state;
        if (inputDetectorState != null) {
            inputDetectorState.getClass();
            Handler handler = inputDetectorState.handler;
            LetterboxInputDetector$InputDetectorState$stop$1 letterboxInputDetector$InputDetectorState$stop$1 = new LetterboxInputDetector$InputDetectorState$stop$1();
            letterboxInputDetector$InputDetectorState$stop$1.$tmp0 = inputDetectorState;
            VarHandle.storeStoreFence();
            handler.post(letterboxInputDetector$InputDetectorState$stop$1);
            SurfaceControl surfaceControl = inputDetectorState.inputSurface;
            if (surfaceControl != null) {
                transaction.remove(surfaceControl);
            }
            letterboxInputDetector.state = null;
        }
        return Unit.INSTANCE;
    }
}
