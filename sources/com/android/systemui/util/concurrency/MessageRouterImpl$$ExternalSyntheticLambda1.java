package com.android.systemui.util.concurrency;

import android.util.Log;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda8;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MessageRouterImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ MessageRouterImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MessageRouterImpl messageRouterImpl = this.f$0;
        int i = this.f$1;
        synchronized (messageRouterImpl.mSimpleMessageListenerMap) {
            try {
                if (messageRouterImpl.mSimpleMessageListenerMap.containsKey(Integer.valueOf(i))) {
                    Iterator it = ((List) messageRouterImpl.mSimpleMessageListenerMap.get(Integer.valueOf(i))).iterator();
                    while (it.hasNext()) {
                        CentralSurfacesImpl centralSurfacesImpl = ((CentralSurfacesImpl$$ExternalSyntheticLambda8) it.next()).f$0;
                        Log.w("CentralSurfaces", "Launch transition: Timeout!");
                        ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).mKeyguardBypassController.launchingAffordance = false;
                        centralSurfacesImpl.releaseGestureWakeLock();
                        centralSurfacesImpl.mShadeSurface.resetViews(false);
                    }
                }
            } finally {
            }
        }
        synchronized (messageRouterImpl.mIdMessageCancelers) {
            try {
                if (messageRouterImpl.mIdMessageCancelers.containsKey(Integer.valueOf(i)) && !((List) messageRouterImpl.mIdMessageCancelers.get(Integer.valueOf(i))).isEmpty()) {
                    ((List) messageRouterImpl.mIdMessageCancelers.get(Integer.valueOf(i))).remove(0);
                    if (((List) messageRouterImpl.mIdMessageCancelers.get(Integer.valueOf(i))).isEmpty()) {
                        messageRouterImpl.mIdMessageCancelers.remove(Integer.valueOf(i));
                    }
                }
            } finally {
            }
        }
    }
}
