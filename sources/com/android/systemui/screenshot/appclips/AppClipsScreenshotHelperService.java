package com.android.systemui.screenshot.appclips;

import android.app.Service;
import android.content.Intent;
import android.graphics.ParcelableColorSpace;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AppClipsScreenshotHelperService extends Service {
    public final Optional mOptionalBubbles;

    public AppClipsScreenshotHelperService(Optional optional) {
        this.mOptionalBubbles = optional;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new AnonymousClass1();
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.appclips.AppClipsScreenshotHelperService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends Binder implements IAppClipsScreenshotHelperService {
        public static final /* synthetic */ int $r8$clinit = 0;

        public AnonymousClass1() {
            attachInterface(this, "com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService");
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            int i3 = parcel.readInt();
            parcel.enforceNoDataAvail();
            ScreenshotHardwareBufferInternal screenshotHardwareBufferInternalTakeScreenshot = takeScreenshot(i3);
            parcel2.writeNoException();
            parcel2.writeTypedObject(screenshotHardwareBufferInternalTakeScreenshot, 1);
            return true;
        }

        @Override // com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService
        public final ScreenshotHardwareBufferInternal takeScreenshot(int i) {
            if (AppClipsScreenshotHelperService.this.mOptionalBubbles.isEmpty()) {
                return null;
            }
            BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) ((Bubbles) AppClipsScreenshotHelperService.this.mOptionalBubbles.get());
            bubblesImpl.getClass();
            ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListenerCreateSyncCaptureListener = ScreenCaptureInternal.createSyncCaptureListener();
            ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda0 bubbleController$BubblesImpl$$ExternalSyntheticLambda0 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda0();
            bubbleController$BubblesImpl$$ExternalSyntheticLambda0.f$0 = bubblesImpl;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda0.f$1 = i;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda0.f$2 = synchronousScreenCaptureListenerCreateSyncCaptureListener;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda0);
            ScreenCaptureInternal.ScreenshotHardwareBuffer buffer = synchronousScreenCaptureListenerCreateSyncCaptureListener.getBuffer();
            if (buffer == null) {
                return null;
            }
            ScreenshotHardwareBufferInternal screenshotHardwareBufferInternal = new ScreenshotHardwareBufferInternal();
            screenshotHardwareBufferInternal.mHardwareBuffer = buffer.getHardwareBuffer();
            screenshotHardwareBufferInternal.mParcelableColorSpace = new ParcelableColorSpace(buffer.getColorSpace());
            return screenshotHardwareBufferInternal;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
