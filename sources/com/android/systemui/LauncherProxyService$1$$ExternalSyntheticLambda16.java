package com.android.systemui;

import android.os.Handler;
import android.os.PowerManager;
import android.view.MotionEvent;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.shade.ShadeViewController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ MotionEvent f$1;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 3;
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
                MotionEvent motionEvent = this.f$1;
                if (motionEvent.getActionMasked() == 0) {
                    ((ShadeViewController) anonymousClass1.this$0.mShadeViewControllerLazy.get()).startExpandLatencyTracking();
                }
                Handler handler = anonymousClass1.this$0.mHandler;
                LauncherProxyService$1$$ExternalSyntheticLambda16 launcherProxyService$1$$ExternalSyntheticLambda16 = new LauncherProxyService$1$$ExternalSyntheticLambda16(i);
                launcherProxyService$1$$ExternalSyntheticLambda16.f$0 = anonymousClass1;
                launcherProxyService$1$$ExternalSyntheticLambda16.f$1 = motionEvent;
                VarHandle.storeStoreFence();
                handler.post(launcherProxyService$1$$ExternalSyntheticLambda16);
                break;
            case 1:
                ((ShadeViewController) this.f$0.this$0.mShadeViewControllerLazy.get()).handleExternalTouch(this.f$1);
                break;
            case 2:
                LauncherProxyService.AnonymousClass1 anonymousClass12 = this.f$0;
                MotionEvent motionEvent2 = this.f$1;
                Handler handler2 = anonymousClass12.this$0.mHandler;
                LauncherProxyService$1$$ExternalSyntheticLambda16 launcherProxyService$1$$ExternalSyntheticLambda162 = new LauncherProxyService$1$$ExternalSyntheticLambda16(4);
                launcherProxyService$1$$ExternalSyntheticLambda162.f$0 = anonymousClass12;
                launcherProxyService$1$$ExternalSyntheticLambda162.f$1 = motionEvent2;
                VarHandle.storeStoreFence();
                handler2.post(launcherProxyService$1$$ExternalSyntheticLambda162);
                break;
            case 3:
                LauncherProxyService.AnonymousClass1 anonymousClass13 = this.f$0;
                MotionEvent motionEvent3 = this.f$1;
                int actionMasked = motionEvent3.getActionMasked();
                if (actionMasked == 0) {
                    LauncherProxyService launcherProxyService = anonymousClass13.this$0;
                    launcherProxyService.mInputFocusTransferStarted = true;
                    launcherProxyService.mInputFocusTransferStartY = motionEvent3.getY();
                    anonymousClass13.this$0.mInputFocusTransferStartMillis = motionEvent3.getEventTime();
                    ((ShadeViewController) anonymousClass13.this$0.mShadeViewControllerLazy.get()).startInputFocusTransfer();
                }
                if (actionMasked == 1 || actionMasked == 3) {
                    anonymousClass13.this$0.mInputFocusTransferStarted = false;
                    float y = motionEvent3.getY() - anonymousClass13.this$0.mInputFocusTransferStartY;
                    long eventTime = motionEvent3.getEventTime();
                    LauncherProxyService launcherProxyService2 = anonymousClass13.this$0;
                    long j = launcherProxyService2.mInputFocusTransferStartMillis;
                    Lazy lazy = launcherProxyService2.mShadeViewControllerLazy;
                    float f = y / (eventTime - j);
                    if (actionMasked == 3) {
                        ((ShadeViewController) lazy.get()).cancelInputFocusTransfer();
                    } else {
                        ((ShadeViewController) lazy.get()).finishInputFocusTransfer(f);
                    }
                }
                motionEvent3.recycle();
                break;
            default:
                LauncherProxyService.AnonymousClass1 anonymousClass14 = this.f$0;
                MotionEvent motionEvent4 = this.f$1;
                ((PowerManager) anonymousClass14.this$0.mContext.getSystemService(PowerManager.class)).goToSleep(motionEvent4.getEventTime());
                motionEvent4.recycle();
                break;
        }
    }
}
