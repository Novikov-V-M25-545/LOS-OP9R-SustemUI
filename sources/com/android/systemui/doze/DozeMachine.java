package com.android.systemui.doze;

import android.hardware.display.AmbientDisplayConfiguration;
import android.util.Log;
import com.android.internal.util.Preconditions;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.util.Assert;
import com.android.systemui.util.wakelock.WakeLock;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeMachine {
    public static final boolean DEBUG = DozeService.DEBUG;
    public AmbientDisplayConfiguration mAmbientDisplayConfig;
    public DockManager mDockManager;
    public DozeServiceHost mDozeHost;
    public DozeLog mDozeLog;
    public Service mDozeService;
    public Optional mMinModeManager;
    public Part[] mParts;
    public int mPulseReason;
    public ArrayList mQueuedRequests;
    public State mState;
    public UserTracker mUserTracker;
    public WakeLock mWakeLock;
    public boolean mWakeLockHeldForCurrentState;
    public WakefulnessLifecycle mWakefulnessLifecycle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Service {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Delegate implements Service {
            public final Service mDelegate;

            public Delegate(Service service) {
                this.mDelegate = service;
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public final void finish() {
                this.mDelegate.finish();
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public final void requestWakeUp(int i) {
                this.mDelegate.requestWakeUp(i);
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public void setDozeScreenBrightness(float f) {
                this.mDelegate.setDozeScreenBrightness(f);
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public void setDozeScreenState(int i) {
                this.mDelegate.setDozeScreenState(i);
            }
        }

        void finish();

        void requestWakeUp(int i);

        void setDozeScreenBrightness(float f);

        void setDozeScreenState(int i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOZE;
        public static final State DOZE_AOD;
        public static final State DOZE_AOD_DOCKED;
        public static final State DOZE_AOD_MINMODE;
        public static final State DOZE_AOD_PAUSED;
        public static final State DOZE_AOD_PAUSING;
        public static final State DOZE_PULSE_DONE;
        public static final State DOZE_PULSING;
        public static final State DOZE_PULSING_AUTH_UI;
        public static final State DOZE_PULSING_BRIGHT;
        public static final State DOZE_PULSING_WITHOUT_UI;
        public static final State DOZE_REQUEST_PULSE;
        public static final State DOZE_SUSPEND_TRIGGERS;
        public static final State FINISH;
        public static final State INITIALIZED;
        public static final State UNINITIALIZED;

        static {
            State state = new State("UNINITIALIZED", 0);
            UNINITIALIZED = state;
            State state2 = new State("INITIALIZED", 1);
            INITIALIZED = state2;
            State state3 = new State("DOZE", 2);
            DOZE = state3;
            State state4 = new State("DOZE_SUSPEND_TRIGGERS", 3);
            DOZE_SUSPEND_TRIGGERS = state4;
            State state5 = new State("DOZE_AOD", 4);
            DOZE_AOD = state5;
            State state6 = new State("DOZE_REQUEST_PULSE", 5);
            DOZE_REQUEST_PULSE = state6;
            State state7 = new State("DOZE_PULSING", 6);
            DOZE_PULSING = state7;
            State state8 = new State("DOZE_PULSING_BRIGHT", 7);
            DOZE_PULSING_BRIGHT = state8;
            State state9 = new State("DOZE_PULSING_WITHOUT_UI", 8);
            DOZE_PULSING_WITHOUT_UI = state9;
            State state10 = new State("DOZE_PULSING_AUTH_UI", 9);
            DOZE_PULSING_AUTH_UI = state10;
            State state11 = new State("DOZE_PULSE_DONE", 10);
            DOZE_PULSE_DONE = state11;
            State state12 = new State("FINISH", 11);
            FINISH = state12;
            State state13 = new State("DOZE_AOD_PAUSED", 12);
            DOZE_AOD_PAUSED = state13;
            State state14 = new State("DOZE_AOD_PAUSING", 13);
            DOZE_AOD_PAUSING = state14;
            State state15 = new State("DOZE_AOD_DOCKED", 14);
            DOZE_AOD_DOCKED = state15;
            State state16 = new State("DOZE_AOD_MINMODE", 15);
            DOZE_AOD_MINMODE = state16;
            $VALUES = new State[]{state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isAlwaysOn() {
            return this == DOZE_AOD || this == DOZE_AOD_DOCKED || this == DOZE_AOD_MINMODE;
        }
    }

    public final State getState() {
        Assert.isMainThread();
        if (this.mQueuedRequests.isEmpty()) {
            return this.mState;
        }
        Log.w("DozeMachine", "Returning null for DozeMachine.getState because there were pending transitions: " + this.mQueuedRequests);
        return null;
    }

    public final void requestState(State state) {
        Preconditions.checkArgument(state != State.DOZE_REQUEST_PULSE);
        requestState(state, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r17, int r18) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeMachine.transitionTo(com.android.systemui.doze.DozeMachine$State, int):void");
    }

    public final void requestState(State state, int i) {
        WakeLock wakeLock = this.mWakeLock;
        Assert.isMainThread();
        if (DEBUG) {
            Log.i("DozeMachine", "request: current=" + this.mState + " req=" + state, new Throwable("here"));
        }
        boolean zIsEmpty = this.mQueuedRequests.isEmpty();
        this.mQueuedRequests.add(state);
        if (zIsEmpty) {
            wakeLock.acquire("DozeMachine#requestState");
            for (int i2 = 0; i2 < this.mQueuedRequests.size(); i2++) {
                transitionTo((State) this.mQueuedRequests.get(i2), i);
            }
            this.mQueuedRequests.clear();
            wakeLock.release("DozeMachine#requestState");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Part {
        void transitionTo(State state, State state2);

        default void destroy() {
        }

        default void dump(PrintWriter printWriter) {
        }

        default void onScreenState(int i) {
        }

        default void setDozeMachine(DozeMachine dozeMachine) {
        }
    }
}
