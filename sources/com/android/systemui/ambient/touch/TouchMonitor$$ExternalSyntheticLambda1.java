package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.RemoteException;
import android.view.ISystemGestureExclusionListener;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchMonitor f$0;

    public /* synthetic */ TouchMonitor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.android.systemui.ambient.touch.TouchMonitor$2] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        final TouchMonitor touchMonitor = this.f$0;
        switch (i) {
            case 0:
                Logger logger = touchMonitor.mLogger;
                try {
                    if (touchMonitor.mGestureExclusionListener != null) {
                        logger.i("Unregistering system gesture exclusion listener");
                        touchMonitor.mWindowManagerService.unregisterSystemGestureExclusionListener(touchMonitor.mGestureExclusionListener, touchMonitor.mDisplayId);
                        touchMonitor.mGestureExclusionListener = null;
                    }
                } catch (RemoteException e) {
                    logger.e("unregisterSystemGestureExclusionListener: failed", e);
                    return;
                }
                break;
            case 1:
                touchMonitor.mActiveTouchSessions.forEach(new TouchMonitor$$ExternalSyntheticLambda6(0));
                touchMonitor.mActiveTouchSessions.clear();
                break;
            default:
                Logger logger2 = touchMonitor.mLogger;
                try {
                    touchMonitor.mGestureExclusionListener = new ISystemGestureExclusionListener.Stub() { // from class: com.android.systemui.ambient.touch.TouchMonitor.2
                        public final void onSystemGestureExclusionChanged(int i2, Region region, Region region2) {
                            Rect bounds = region.getBounds();
                            if (TouchMonitor.this.mExclusionRect.equals(bounds)) {
                                return;
                            }
                            TouchMonitor touchMonitor2 = TouchMonitor.this;
                            touchMonitor2.mExclusionRect = bounds;
                            Logger logger3 = touchMonitor2.mLogger;
                            int i3 = 2;
                            TouchMonitor$$ExternalSyntheticLambda2 touchMonitor$$ExternalSyntheticLambda2 = new TouchMonitor$$ExternalSyntheticLambda2(i3);
                            TouchMonitor$$ExternalSyntheticLambda3 touchMonitor$$ExternalSyntheticLambda3 = new TouchMonitor$$ExternalSyntheticLambda3(i3);
                            touchMonitor$$ExternalSyntheticLambda3.f$0 = bounds;
                            VarHandle.storeStoreFence();
                            logger3.i(touchMonitor$$ExternalSyntheticLambda2, touchMonitor$$ExternalSyntheticLambda3);
                        }
                    };
                    logger2.i("Registering system gesture exclusion listener");
                    touchMonitor.mWindowManagerService.registerSystemGestureExclusionListener(touchMonitor.mGestureExclusionListener, touchMonitor.mDisplayId);
                } catch (RemoteException e2) {
                    logger2.e("Failed to register gesture exclusion listener", e2);
                }
                break;
        }
    }
}
