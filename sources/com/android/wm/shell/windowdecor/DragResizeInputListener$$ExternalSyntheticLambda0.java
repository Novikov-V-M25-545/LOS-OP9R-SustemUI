package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.Trace;
import android.view.Choreographer;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.SurfaceControl;
import android.view.ViewConfiguration;
import android.window.InputTransferToken;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger;
import com.android.wm.shell.windowdecor.DragResizeInputListener;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragResizeInputListener$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragResizeInputListener f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DragResizeInputListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder iBinder;
        Supplier supplier;
        Supplier supplier2;
        InputChannel inputChannelGrantInputChannel;
        InputChannel inputChannel;
        SurfaceControl surfaceControl;
        switch (this.$r8$classId) {
            case 0:
                DragResizeInputListener dragResizeInputListener = this.f$0;
                ShellExecutor shellExecutor = (ShellExecutor) this.f$1;
                int i = dragResizeInputListener.mDisplayId;
                IWindowSession iWindowSession = dragResizeInputListener.mWindowSession;
                SurfaceControl surfaceControl2 = dragResizeInputListener.mDecorationSurface;
                IBinder iBinder2 = dragResizeInputListener.mClientToken;
                IBinder iBinder3 = dragResizeInputListener.mSinkClientToken;
                Supplier supplier3 = dragResizeInputListener.mSurfaceControlBuilderSupplier;
                Supplier supplier4 = dragResizeInputListener.mSurfaceControlTransactionSupplier;
                Trace.beginSection("DragResizeInputListener#setUpInputChannels");
                InputTransferToken inputTransferToken = new InputTransferToken();
                InputChannel inputChannelGrantInputChannel2 = null;
                try {
                    iBinder = iBinder3;
                    supplier = supplier3;
                    supplier2 = supplier4;
                } catch (RemoteException e) {
                    e = e;
                    iBinder = iBinder3;
                    supplier = supplier3;
                    supplier2 = supplier4;
                }
                try {
                    inputChannelGrantInputChannel = iWindowSession.grantInputChannel(i, surfaceControl2, iBinder2, (InputTransferToken) null, 8, 536870912, 4, 2, (IBinder) null, inputTransferToken, "DragResizeInputListener of " + surfaceControl2);
                } catch (RemoteException e2) {
                    e = e2;
                    e.rethrowFromSystemServer();
                    inputChannelGrantInputChannel = null;
                }
                SurfaceControl surfaceControlBuild = ((SurfaceControl.Builder) supplier.get()).setName("TaskInputSink of " + surfaceControl2).setContainerLayer().setParent(surfaceControl2).setCallsite("DragResizeInputListener.setUpInputChannels").build();
                ((SurfaceControl.Transaction) supplier2.get()).setLayer(surfaceControlBuild, -2).show(surfaceControlBuild).apply();
                try {
                    surfaceControl = surfaceControlBuild;
                    inputChannel = inputChannelGrantInputChannel;
                    try {
                        inputChannelGrantInputChannel2 = iWindowSession.grantInputChannel(i, surfaceControl, iBinder, (InputTransferToken) null, 8, 0, 1, 2022, (IBinder) null, inputTransferToken, "TaskInputSink of " + surfaceControl2);
                    } catch (RemoteException e3) {
                        e = e3;
                        e.rethrowFromSystemServer();
                    }
                } catch (RemoteException e4) {
                    e = e4;
                    inputChannel = inputChannelGrantInputChannel;
                    surfaceControl = surfaceControlBuild;
                }
                InputChannel inputChannel2 = inputChannelGrantInputChannel2;
                Trace.endSection();
                DragResizeInputListener.InputSetUpResult inputSetUpResult = new DragResizeInputListener.InputSetUpResult();
                inputSetUpResult.mInputSinkSurface = surfaceControl;
                inputSetUpResult.mInputChannel = inputChannel;
                inputSetUpResult.mSinkInputChannel = inputChannel2;
                VarHandle.storeStoreFence();
                DragResizeInputListener$$ExternalSyntheticLambda0 dragResizeInputListener$$ExternalSyntheticLambda0 = new DragResizeInputListener$$ExternalSyntheticLambda0(1);
                dragResizeInputListener$$ExternalSyntheticLambda0.f$0 = dragResizeInputListener;
                dragResizeInputListener$$ExternalSyntheticLambda0.f$1 = inputSetUpResult;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(dragResizeInputListener$$ExternalSyntheticLambda0);
                break;
            default:
                DragResizeInputListener dragResizeInputListener2 = this.f$0;
                DragResizeInputListener.InputSetUpResult inputSetUpResult2 = (DragResizeInputListener.InputSetUpResult) this.f$1;
                if (!dragResizeInputListener2.mClosed) {
                    dragResizeInputListener2.mInputSinkSurface = inputSetUpResult2.mInputSinkSurface;
                    dragResizeInputListener2.mSinkInputChannel = inputSetUpResult2.mSinkInputChannel;
                    Trace.beginSection("DragResizeInputListener#ctor-initReceiver");
                    DragResizeInputListener.DefaultTaskResizeInputEventReceiverFactory defaultTaskResizeInputEventReceiverFactory = dragResizeInputListener2.mEventReceiverFactory;
                    Context context = dragResizeInputListener2.mContext;
                    InputChannel inputChannel3 = inputSetUpResult2.mInputChannel;
                    TaskPositioner taskPositioner = dragResizeInputListener2.mDragPositioningCallback;
                    Handler handler = dragResizeInputListener2.mHandler;
                    Choreographer choreographer = dragResizeInputListener2.mChoreographer;
                    DragResizeInputListener$$ExternalSyntheticLambda3 dragResizeInputListener$$ExternalSyntheticLambda3 = new DragResizeInputListener$$ExternalSyntheticLambda3();
                    dragResizeInputListener$$ExternalSyntheticLambda3.f$0 = dragResizeInputListener2;
                    VarHandle.storeStoreFence();
                    DragResizeInputListener$$ExternalSyntheticLambda4 dragResizeInputListener$$ExternalSyntheticLambda4 = new DragResizeInputListener$$ExternalSyntheticLambda4();
                    dragResizeInputListener$$ExternalSyntheticLambda4.f$0 = dragResizeInputListener2;
                    VarHandle.storeStoreFence();
                    defaultTaskResizeInputEventReceiverFactory.getClass();
                    DragResizeInputListener.TaskResizeInputEventReceiver taskResizeInputEventReceiver = new DragResizeInputListener.TaskResizeInputEventReceiver(inputChannel3, handler.getLooper());
                    taskResizeInputEventReceiver.mTmpRect = new Rect();
                    taskResizeInputEventReceiver.mLastCursorType = 1000;
                    taskResizeInputEventReceiver.mDragPointerId = -1;
                    DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
                    taskResizeInputEventReceiver.mContext = context;
                    taskResizeInputEventReceiver.mInputManager = (InputManager) context.getSystemService(InputManager.class);
                    taskResizeInputEventReceiver.mCallback = taskPositioner;
                    taskResizeInputEventReceiver.mChoreographer = choreographer;
                    DragResizeInputListener$$ExternalSyntheticLambda1 dragResizeInputListener$$ExternalSyntheticLambda1 = new DragResizeInputListener$$ExternalSyntheticLambda1(1);
                    dragResizeInputListener$$ExternalSyntheticLambda1.f$0 = taskResizeInputEventReceiver;
                    VarHandle.storeStoreFence();
                    taskResizeInputEventReceiver.mConsumeBatchEventRunnable = dragResizeInputListener$$ExternalSyntheticLambda1;
                    DragDetector dragDetector = new DragDetector(taskResizeInputEventReceiver, 0L, ViewConfiguration.get(context).getScaledTouchSlop());
                    taskResizeInputEventReceiver.mDragDetector = dragDetector;
                    taskResizeInputEventReceiver.mDisplayLayoutSizeSupplier = dragResizeInputListener$$ExternalSyntheticLambda3;
                    taskResizeInputEventReceiver.mTouchRegionConsumer = dragResizeInputListener$$ExternalSyntheticLambda4;
                    VarHandle.storeStoreFence();
                    dragResizeInputListener2.mInputEventReceiver = taskResizeInputEventReceiver;
                    dragDetector.mTouchSlop = ViewConfiguration.get(dragResizeInputListener2.mContext).getScaledTouchSlop();
                    Iterator it = dragResizeInputListener2.mOnInitializedCallbacks.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    dragResizeInputListener2.mOnInitializedCallbacks.clear();
                    Trace.endSection();
                } else {
                    ((SurfaceControl.Transaction) dragResizeInputListener2.mSurfaceControlTransactionSupplier.get()).remove(inputSetUpResult2.mInputSinkSurface).apply();
                }
                break;
        }
    }
}
