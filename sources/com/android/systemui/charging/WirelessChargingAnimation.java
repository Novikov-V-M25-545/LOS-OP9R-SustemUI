package com.android.systemui.charging;

import android.os.Message;
import android.util.Log;
import android.util.Slog;
import android.view.WindowManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.topui.TopUiControllerImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WirelessChargingAnimation {
    public static final boolean DEBUG = Log.isLoggable("WirelessChargingView", 3);
    public static WirelessChargingView mPreviousWirelessChargingView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WirelessChargingView {
        public CentralSurfacesImpl.AnonymousClass4 mCallback;
        public AnonymousClass1 mHandler;
        public WirelessChargingLayout mNextView;
        public WindowManager.LayoutParams mParams;
        public UiEventLogger mUiEventLogger;
        public WirelessChargingLayout mView;
        public WindowManager mWM;
        public WindowManagerProvider mWindowManagerProvider;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class WirelessChargingRippleEvent implements UiEventLogger.UiEventEnum {
            public static final /* synthetic */ WirelessChargingRippleEvent[] $VALUES;
            public static final WirelessChargingRippleEvent WIRELESS_RIPPLE_PLAYED;
            private int mInt;

            /* JADX INFO: Fake field, exist only in values array */
            WirelessChargingRippleEvent EF0;

            static {
                WirelessChargingRippleEvent wirelessChargingRippleEvent = new WirelessChargingRippleEvent("WIRELESS_RIPPLE_PLAYED", 0);
                wirelessChargingRippleEvent.mInt = 830;
                VarHandle.storeStoreFence();
                WIRELESS_RIPPLE_PLAYED = wirelessChargingRippleEvent;
                $VALUES = new WirelessChargingRippleEvent[]{wirelessChargingRippleEvent};
            }

            public static WirelessChargingRippleEvent valueOf(String str) {
                return (WirelessChargingRippleEvent) Enum.valueOf(WirelessChargingRippleEvent.class, str);
            }

            public static WirelessChargingRippleEvent[] values() {
                return (WirelessChargingRippleEvent[]) $VALUES.clone();
            }

            public final int getId() {
                return this.mInt;
            }
        }

        public final void handleHide() {
            boolean z = WirelessChargingAnimation.DEBUG;
            if (z) {
                Slog.d("WirelessChargingView", "HANDLE HIDE: " + this + " mView=" + this.mView);
            }
            WirelessChargingLayout wirelessChargingLayout = this.mView;
            if (wirelessChargingLayout != null) {
                if (wirelessChargingLayout.getParent() != null) {
                    if (z) {
                        Slog.d("WirelessChargingView", "REMOVE! " + this.mView + " in " + this);
                    }
                    CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = this.mCallback;
                    if (anonymousClass4 != null) {
                        ((TopUiControllerImpl) anonymousClass4.this$0.mTopUiController).setRequestTopUi("CentralSurfaces", false);
                    }
                    this.mWM.removeViewImmediate(this.mView);
                }
                this.mView = null;
            }
        }

        public final void hide(long j) {
            AnonymousClass1 anonymousClass1 = this.mHandler;
            anonymousClass1.removeMessages(1);
            if (WirelessChargingAnimation.DEBUG) {
                Slog.d("WirelessChargingView", "HIDE: " + this);
            }
            anonymousClass1.sendMessageDelayed(Message.obtain(anonymousClass1, 1), j);
        }
    }
}
