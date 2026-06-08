package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.GestureDetector;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.SurfaceControl;
import android.view.WindowManagerGlobal;
import android.window.InputTransferToken;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.common.suppliers.WindowSessionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxInputDetector;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.compatui.letterbox.events.LetterboxState;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListener;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListenerFactory;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LetterboxInputController$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ LetterboxInputController f$0;
    public /* synthetic */ LetterboxKey f$1;
    public /* synthetic */ WindowContainerToken f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LetterboxInputController letterboxInputController = this.f$0;
        LetterboxKey letterboxKey = this.f$1;
        WindowContainerToken windowContainerToken = this.f$2;
        SurfaceControl.Transaction transaction = this.f$3;
        SurfaceControl surfaceControl = this.f$4;
        Integer num = (Integer) obj;
        num.getClass();
        Map map = (Map) obj2;
        ReachabilityGestureListenerFactory reachabilityGestureListenerFactory = letterboxInputController.listenerFactory;
        int i = letterboxKey.taskId;
        reachabilityGestureListenerFactory.getClass();
        Transitions transitions = reachabilityGestureListenerFactory.transitions;
        LetterboxAnimationHandler letterboxAnimationHandler = reachabilityGestureListenerFactory.animationHandler;
        WindowContainerTransactionSupplier windowContainerTransactionSupplier = reachabilityGestureListenerFactory.wctSupplier;
        LetterboxState letterboxState = reachabilityGestureListenerFactory.letterboxState;
        ReachabilityGestureListener reachabilityGestureListener = new ReachabilityGestureListener();
        reachabilityGestureListener.taskId = i;
        reachabilityGestureListener.token = windowContainerToken;
        reachabilityGestureListener.transitions = transitions;
        reachabilityGestureListener.animationHandler = letterboxAnimationHandler;
        reachabilityGestureListener.wctSupplier = windowContainerTransactionSupplier;
        reachabilityGestureListener.letterboxState = letterboxState;
        reachabilityGestureListener.activityBounds = new Rect();
        VarHandle.storeStoreFence();
        Context context = letterboxInputController.context;
        Handler handler = letterboxInputController.handler;
        LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder = letterboxInputController.inputSurfaceBuilder;
        WindowSessionSupplier windowSessionSupplier = letterboxInputController.windowSessionSupplier;
        LetterboxInputDetector letterboxInputDetector = new LetterboxInputDetector();
        letterboxInputDetector.letterboxListener = reachabilityGestureListener;
        VarHandle.storeStoreFence();
        if (letterboxInputDetector.state == null) {
            int i2 = letterboxKey.displayId;
            windowSessionSupplier.getClass();
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            LetterboxInputDetector.InputDetectorState inputDetectorState = new LetterboxInputDetector.InputDetectorState();
            inputDetectorState.handler = handler;
            inputDetectorState.displayId = i2;
            inputDetectorState.letterboxListener = reachabilityGestureListener;
            inputDetectorState.windowSession = windowSession;
            Binder binder = new Binder();
            inputDetectorState.inputToken = binder;
            VarHandle.storeStoreFence();
            InputTransferToken inputTransferToken = new InputTransferToken();
            try {
                letterboxInputSurfaceBuilder.surfaceBuilderSupplier.getClass();
                SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("ShellLetterboxInputSurface " + surfaceControl).setContainerLayer().setParent(surfaceControl).setCallsite("LetterboxInputDetector creation").build();
                transaction.setLayer(surfaceControlBuild, 1000).setTrustedOverlay(surfaceControlBuild, true).show(surfaceControlBuild);
                inputDetectorState.inputSurface = surfaceControlBuild;
                InputChannel inputChannelGrantInputChannel = windowSession.grantInputChannel(i2, surfaceControlBuild, binder, (InputTransferToken) null, 8, 536870912, 4, 2022, (IBinder) null, inputTransferToken, "LetterboxInputDetector of " + surfaceControl);
                inputChannelGrantInputChannel.getClass();
                LetterboxInputDetector.EventReceiver eventReceiver = new LetterboxInputDetector.EventReceiver(inputChannelGrantInputChannel, handler.getLooper());
                eventReceiver.eventDetector = new GestureDetector(context, reachabilityGestureListener, handler);
                VarHandle.storeStoreFence();
                inputDetectorState.receiver = eventReceiver;
                letterboxInputDetector.state = inputDetectorState;
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s not started for %s on %s", new Object[]{"LetterboxInputDetector", String.valueOf(surfaceControl), String.valueOf(letterboxKey)});
            }
        }
        LetterboxInputItems letterboxInputItems = new LetterboxInputItems();
        letterboxInputItems.inputDetector = letterboxInputDetector;
        letterboxInputItems.gestureListener = reachabilityGestureListener;
        VarHandle.storeStoreFence();
        map.put(num, letterboxInputItems);
        return Unit.INSTANCE;
    }
}
