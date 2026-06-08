package com.android.systemui.keyguard;

import android.app.IWallpaperManager;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.TraceNameSupplier;
import android.util.DisplayMetrics;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardLifecyclesDispatcher {
    public final KeyguardLifecycleHandler mHandler;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeyguardLifecycleHandler extends Handler {
        public ScreenLifecycle mScreenLifecycle;
        public WakefulnessLifecycle mWakefulnessLifecycle;

        public final String getTraceName(Message message) {
            String str;
            if ((message.getCallback() instanceof TraceNameSupplier) || message.getCallback() != null) {
                return super.getTraceName(message);
            }
            switch (message.what) {
                case 0:
                    str = "SCREEN_TURNING_ON";
                    break;
                case 1:
                    str = "SCREEN_TURNED_ON";
                    break;
                case 2:
                    str = "SCREEN_TURNING_OFF";
                    break;
                case 3:
                    str = "SCREEN_TURNED_OFF";
                    break;
                case 4:
                    str = "STARTED_WAKING_UP";
                    break;
                case 5:
                    str = "FINISHED_WAKING_UP";
                    break;
                case 6:
                    str = "STARTED_GOING_TO_SLEEP";
                    break;
                case 7:
                    str = "FINISHED_GOING_TO_SLEEP";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
            return "KeyguardLifecycleHandler#".concat(str);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ScreenLifecycle screenLifecycle = this.mScreenLifecycle;
            WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
            switch (message.what) {
                case 0:
                    screenLifecycle.mScreenState = 1;
                    TrackTracer.instantForGroup(1, "screen", "screenState");
                    final int i = 1;
                    screenLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.ScreenLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ScreenLifecycle.Observer observer = (ScreenLifecycle.Observer) obj;
                            switch (i) {
                                case 0:
                                    observer.onScreenTurnedOn();
                                    break;
                                case 1:
                                    observer.onScreenTurningOn();
                                    break;
                                case 2:
                                    observer.onScreenTurningOff();
                                    break;
                                default:
                                    observer.onScreenTurnedOff();
                                    break;
                            }
                        }
                    });
                    return;
                case 1:
                    screenLifecycle.mScreenState = 2;
                    TrackTracer.instantForGroup(2, "screen", "screenState");
                    final int i2 = 0;
                    screenLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.ScreenLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ScreenLifecycle.Observer observer = (ScreenLifecycle.Observer) obj;
                            switch (i2) {
                                case 0:
                                    observer.onScreenTurnedOn();
                                    break;
                                case 1:
                                    observer.onScreenTurningOn();
                                    break;
                                case 2:
                                    observer.onScreenTurningOff();
                                    break;
                                default:
                                    observer.onScreenTurnedOff();
                                    break;
                            }
                        }
                    });
                    return;
                case 2:
                    screenLifecycle.mScreenState = 3;
                    TrackTracer.instantForGroup(3, "screen", "screenState");
                    final int i3 = 2;
                    screenLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.ScreenLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ScreenLifecycle.Observer observer = (ScreenLifecycle.Observer) obj;
                            switch (i3) {
                                case 0:
                                    observer.onScreenTurnedOn();
                                    break;
                                case 1:
                                    observer.onScreenTurningOn();
                                    break;
                                case 2:
                                    observer.onScreenTurningOff();
                                    break;
                                default:
                                    observer.onScreenTurnedOff();
                                    break;
                            }
                        }
                    });
                    return;
                case 3:
                    screenLifecycle.mScreenState = 0;
                    TrackTracer.instantForGroup(0, "screen", "screenState");
                    final int i4 = 3;
                    screenLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.ScreenLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ScreenLifecycle.Observer observer = (ScreenLifecycle.Observer) obj;
                            switch (i4) {
                                case 0:
                                    observer.onScreenTurnedOn();
                                    break;
                                case 1:
                                    observer.onScreenTurningOn();
                                    break;
                                case 2:
                                    observer.onScreenTurningOff();
                                    break;
                                default:
                                    observer.onScreenTurnedOff();
                                    break;
                            }
                        }
                    });
                    return;
                case 4:
                    int i5 = message.arg1;
                    if (wakefulnessLifecycle.mWakefulness == 1) {
                        return;
                    }
                    wakefulnessLifecycle.mWakefulness = 1;
                    TrackTracer.instantForGroup(1, "screen", "wakefulness");
                    wakefulnessLifecycle.mLastWakeReason = i5;
                    ((SystemClockImpl) wakefulnessLifecycle.mSystemClock).getClass();
                    SystemClock.uptimeMillis();
                    wakefulnessLifecycle.mLastWakeOriginLocation = null;
                    if (wakefulnessLifecycle.mLastWakeReason != 1) {
                        DisplayMetrics displayMetrics = wakefulnessLifecycle.mDisplayMetrics;
                        wakefulnessLifecycle.mLastWakeOriginLocation = new Point(displayMetrics.widthPixels / 2, displayMetrics.heightPixels);
                    } else {
                        wakefulnessLifecycle.mLastWakeOriginLocation = wakefulnessLifecycle.getPowerButtonOrigin();
                    }
                    IWallpaperManager iWallpaperManager = wakefulnessLifecycle.mWallpaperManagerService;
                    if (iWallpaperManager != null) {
                        try {
                            Point point = wakefulnessLifecycle.mLastWakeOriginLocation;
                            iWallpaperManager.notifyWakingUp(point.x, point.y, new Bundle());
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    final int i6 = 0;
                    wakefulnessLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.WakefulnessLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WakefulnessLifecycle.Observer observer = (WakefulnessLifecycle.Observer) obj;
                            switch (i6) {
                                case 0:
                                    observer.onStartedWakingUp();
                                    break;
                                case 1:
                                    observer.onFinishedWakingUp();
                                    break;
                                case 2:
                                    observer.onPostFinishedWakingUp();
                                    break;
                                case 3:
                                    observer.onFinishedGoingToSleep();
                                    break;
                                default:
                                    observer.onStartedGoingToSleep();
                                    break;
                            }
                        }
                    });
                    return;
                case 5:
                    if (wakefulnessLifecycle.mWakefulness == 2) {
                        return;
                    }
                    wakefulnessLifecycle.mWakefulness = 2;
                    TrackTracer.instantForGroup(2, "screen", "wakefulness");
                    final int i7 = 1;
                    wakefulnessLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.WakefulnessLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WakefulnessLifecycle.Observer observer = (WakefulnessLifecycle.Observer) obj;
                            switch (i7) {
                                case 0:
                                    observer.onStartedWakingUp();
                                    break;
                                case 1:
                                    observer.onFinishedWakingUp();
                                    break;
                                case 2:
                                    observer.onPostFinishedWakingUp();
                                    break;
                                case 3:
                                    observer.onFinishedGoingToSleep();
                                    break;
                                default:
                                    observer.onStartedGoingToSleep();
                                    break;
                            }
                        }
                    });
                    final int i8 = 2;
                    wakefulnessLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.WakefulnessLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WakefulnessLifecycle.Observer observer = (WakefulnessLifecycle.Observer) obj;
                            switch (i8) {
                                case 0:
                                    observer.onStartedWakingUp();
                                    break;
                                case 1:
                                    observer.onFinishedWakingUp();
                                    break;
                                case 2:
                                    observer.onPostFinishedWakingUp();
                                    break;
                                case 3:
                                    observer.onFinishedGoingToSleep();
                                    break;
                                default:
                                    observer.onStartedGoingToSleep();
                                    break;
                            }
                        }
                    });
                    return;
                case 6:
                    int i9 = message.arg1;
                    if (wakefulnessLifecycle.mWakefulness == 3) {
                        return;
                    }
                    wakefulnessLifecycle.mWakefulness = 3;
                    TrackTracer.instantForGroup(3, "screen", "wakefulness");
                    wakefulnessLifecycle.mLastSleepReason = i9;
                    wakefulnessLifecycle.mLastSleepOriginLocation = null;
                    if (i9 != 4) {
                        DisplayMetrics displayMetrics2 = wakefulnessLifecycle.mDisplayMetrics;
                        wakefulnessLifecycle.mLastSleepOriginLocation = new Point(displayMetrics2.widthPixels / 2, displayMetrics2.heightPixels);
                    } else {
                        wakefulnessLifecycle.mLastSleepOriginLocation = wakefulnessLifecycle.getPowerButtonOrigin();
                    }
                    IWallpaperManager iWallpaperManager2 = wakefulnessLifecycle.mWallpaperManagerService;
                    if (iWallpaperManager2 != null) {
                        try {
                            Point point2 = wakefulnessLifecycle.mLastSleepOriginLocation;
                            iWallpaperManager2.notifyGoingToSleep(point2.x, point2.y, new Bundle());
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                        break;
                    }
                    final int i10 = 4;
                    wakefulnessLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.WakefulnessLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WakefulnessLifecycle.Observer observer = (WakefulnessLifecycle.Observer) obj;
                            switch (i10) {
                                case 0:
                                    observer.onStartedWakingUp();
                                    break;
                                case 1:
                                    observer.onFinishedWakingUp();
                                    break;
                                case 2:
                                    observer.onPostFinishedWakingUp();
                                    break;
                                case 3:
                                    observer.onFinishedGoingToSleep();
                                    break;
                                default:
                                    observer.onStartedGoingToSleep();
                                    break;
                            }
                        }
                    });
                    return;
                case 7:
                    if (wakefulnessLifecycle.mWakefulness == 0) {
                        return;
                    }
                    wakefulnessLifecycle.mWakefulness = 0;
                    TrackTracer.instantForGroup(0, "screen", "wakefulness");
                    final int i11 = 3;
                    wakefulnessLifecycle.dispatch(new Consumer() { // from class: com.android.systemui.keyguard.WakefulnessLifecycle$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WakefulnessLifecycle.Observer observer = (WakefulnessLifecycle.Observer) obj;
                            switch (i11) {
                                case 0:
                                    observer.onStartedWakingUp();
                                    break;
                                case 1:
                                    observer.onFinishedWakingUp();
                                    break;
                                case 2:
                                    observer.onPostFinishedWakingUp();
                                    break;
                                case 3:
                                    observer.onFinishedGoingToSleep();
                                    break;
                                default:
                                    observer.onStartedGoingToSleep();
                                    break;
                            }
                        }
                    });
                    return;
                default:
                    throw new IllegalArgumentException("Unknown message: " + message);
            }
        }
    }

    public KeyguardLifecyclesDispatcher(Looper looper, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle) {
        KeyguardLifecycleHandler keyguardLifecycleHandler = new KeyguardLifecycleHandler(looper);
        keyguardLifecycleHandler.mScreenLifecycle = screenLifecycle;
        keyguardLifecycleHandler.mWakefulnessLifecycle = wakefulnessLifecycle;
        VarHandle.storeStoreFence();
        this.mHandler = keyguardLifecycleHandler;
    }
}
