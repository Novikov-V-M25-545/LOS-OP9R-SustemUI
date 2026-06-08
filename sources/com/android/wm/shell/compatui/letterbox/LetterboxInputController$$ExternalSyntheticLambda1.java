package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.RemoteException;
import android.view.IWindowSession;
import android.view.SurfaceControl;
import android.window.InputTransferToken;
import com.android.wm.shell.compatui.letterbox.LetterboxInputDetector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LetterboxInputController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ Rect f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceControl.Transaction transaction = this.f$0;
        Rect rect = this.f$1;
        Rect rect2 = this.f$2;
        LetterboxInputItems letterboxInputItems = (LetterboxInputItems) obj;
        LetterboxInputDetector letterboxInputDetector = letterboxInputItems.inputDetector;
        Region region = new Region(rect);
        LetterboxInputDetector.InputDetectorState inputDetectorState = letterboxInputDetector.state;
        if (inputDetectorState != null && inputDetectorState != null) {
            try {
                transaction.setWindowCrop(inputDetectorState.inputSurface, region.getBounds().width(), region.getBounds().height());
                IWindowSession iWindowSession = inputDetectorState.windowSession;
                LetterboxInputDetector.EventReceiver eventReceiver = inputDetectorState.receiver;
                iWindowSession.updateInputChannel(eventReceiver != null ? eventReceiver.getToken() : null, (InputTransferToken) null, inputDetectorState.displayId, inputDetectorState.inputSurface, 8, 536870912, 4, region);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer().getClass();
            }
        }
        letterboxInputItems.gestureListener.activityBounds.set(rect2);
        return Unit.INSTANCE;
    }
}
