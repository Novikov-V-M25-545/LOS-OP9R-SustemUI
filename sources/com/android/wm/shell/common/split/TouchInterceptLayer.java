package com.android.wm.shell.common.split;

import android.app.TaskInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.view.DragEvent;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManagerGlobal;
import android.window.InputTransferToken;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchInterceptLayer {
    public IBinder clientToken;
    public View.OnDragListener dragListener;
    public AnonymousClass1 inputEventReceiver;
    public SurfaceControl layerLeash;
    public final String name;
    public View.OnTouchListener touchListener;

    public TouchInterceptLayer(String str) {
        this.name = str;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.android.wm.shell.common.split.TouchInterceptLayer$inflate$1] */
    public final void inflate(TaskInfo taskInfo, SurfaceControl surfaceControl) {
        this.clientToken = new Binder();
        SurfaceControl.Builder containerLayer = new SurfaceControl.Builder().setContainerLayer();
        String str = this.name;
        SurfaceControl surfaceControlBuild = containerLayer.setName(str).setCallsite(str.concat(" [TouchInterceptLayer.inflate]")).setParent(surfaceControl).build();
        this.layerLeash = surfaceControlBuild;
        this.inputEventReceiver = new InputEventReceiver(WindowManagerGlobal.getWindowSession().grantInputChannel(taskInfo.displayId, surfaceControlBuild, this.clientToken, (InputTransferToken) null, 8, 536870912, 0, 2038, (IBinder) null, new InputTransferToken(), str), Looper.myLooper()) { // from class: com.android.wm.shell.common.split.TouchInterceptLayer.inflate.1
            public final void onDragEvent(boolean z, float f, float f2, int i) {
                DragEvent dragEventObtain = DragEvent.obtain(z ? 6 : 5, f, f2, 0.0f, 0.0f, i, 0, null, null, null, null, null, false);
                View.OnDragListener onDragListener = TouchInterceptLayer.this.dragListener;
                if (onDragListener != null) {
                    onDragListener.onDrag(null, dragEventObtain);
                }
            }

            public final void onInputEvent(InputEvent inputEvent) {
                View.OnTouchListener onTouchListener;
                if ((inputEvent instanceof MotionEvent) && (onTouchListener = TouchInterceptLayer.this.touchListener) != null) {
                    onTouchListener.onTouch(null, (MotionEvent) inputEvent);
                }
                super.onInputEvent(inputEvent);
            }
        };
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setLayer(surfaceControlBuild, Integer.MAX_VALUE);
        transaction.setCrop(surfaceControlBuild, null);
        transaction.show(surfaceControlBuild);
        transaction.apply();
    }

    public final void release() {
        AnonymousClass1 anonymousClass1 = this.inputEventReceiver;
        if (anonymousClass1 != null) {
            anonymousClass1.dispose();
        }
        this.inputEventReceiver = null;
        if (this.layerLeash != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            SurfaceControl surfaceControl = this.layerLeash;
            surfaceControl.getClass();
            transaction.remove(surfaceControl);
            transaction.apply();
            this.layerLeash = null;
        }
        if (this.clientToken != null) {
            WindowManagerGlobal.getWindowSession().remove(this.clientToken);
            this.clientToken = null;
        }
        this.touchListener = null;
        this.dragListener = null;
    }
}
