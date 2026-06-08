package com.android.systemui.haptics.qs;

import android.os.VibrationEffect;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.haptics.qs.QSLongPressEffect;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileViewImpl$initLongPressEffectCallback$1;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class QSLongPressEffect {
    public QSTileViewImpl$initLongPressEffectCallback$1 callback;
    public int[] durations;
    public int effectDuration;
    public QSLongPressEffect$createExpandableFromView$1 expandable;
    public FalsingManager falsingManager;
    public boolean hasPrimitives;
    public KeyguardStateController keyguardStateController;
    public LogBuffer logBuffer;
    public VibrationEffect longPressHint;
    public QSTile qsTile;
    public VibrationEffect snapEffect;
    public State state;
    public VibratorHelper vibratorHelper;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State CLICKED;
        public static final State IDLE;
        public static final State LONG_CLICKED;
        public static final State RUNNING_BACKWARDS_FROM_CANCEL;
        public static final State RUNNING_BACKWARDS_FROM_UP;
        public static final State RUNNING_FORWARD;
        public static final State TIMEOUT_WAIT;

        static {
            State state = new State("IDLE", 0);
            IDLE = state;
            State state2 = new State("TIMEOUT_WAIT", 1);
            TIMEOUT_WAIT = state2;
            State state3 = new State("RUNNING_FORWARD", 2);
            RUNNING_FORWARD = state3;
            State state4 = new State("RUNNING_BACKWARDS_FROM_UP", 3);
            RUNNING_BACKWARDS_FROM_UP = state4;
            State state5 = new State("RUNNING_BACKWARDS_FROM_CANCEL", 4);
            RUNNING_BACKWARDS_FROM_CANCEL = state5;
            State state6 = new State("CLICKED", 5);
            CLICKED = state6;
            State state7 = new State("LONG_CLICKED", 6);
            LONG_CLICKED = state7;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7};
            $VALUES = stateArr;
            EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public final DelegateTransitionAnimatorController createTransitionControllerDelegate(final ActivityTransitionAnimator.Controller controller) {
        return new DelegateTransitionAnimatorController(controller) { // from class: com.android.systemui.haptics.qs.QSLongPressEffect$createTransitionControllerDelegate$delegated$1
            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public final void onTransitionAnimationCancelled() {
                QSLongPressEffect qSLongPressEffect = this;
                if (qSLongPressEffect.state == QSLongPressEffect.State.LONG_CLICKED) {
                    qSLongPressEffect.setState(QSLongPressEffect.State.RUNNING_BACKWARDS_FROM_CANCEL);
                    QSTileViewImpl$initLongPressEffectCallback$1 qSTileViewImpl$initLongPressEffectCallback$1 = qSLongPressEffect.callback;
                    if (qSTileViewImpl$initLongPressEffectCallback$1 != null) {
                        qSTileViewImpl$initLongPressEffectCallback$1.onReverseAnimator(false);
                    }
                }
                this.delegate.onTransitionAnimationCancelled();
            }
        };
    }

    public final State getStateForClick() {
        QSTile.State state;
        QSTile.State state2;
        QSTile qSTile = this.qsTile;
        boolean z = (qSTile == null || (state2 = qSTile.getState()) == null || state2.state != 0) ? false : true;
        QSTile qSTile2 = this.qsTile;
        return (z || !((qSTile2 == null || (state = qSTile2.getState()) == null || !state.handlesLongClick) ? false : true) || ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) ? State.IDLE : State.CLICKED;
    }

    public final void logEvent(String str, State state, String str2) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLongPressEffect", LogLevel.DEBUG, new QSLongPressEffect$$ExternalSyntheticLambda0(), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = state.name();
        logBuffer.commit(logMessageObtain);
    }

    public final void setState(State state) {
        this.state = state;
    }

    public final void vibrate(VibrationEffect vibrationEffect) {
        VibratorHelper vibratorHelper = this.vibratorHelper;
        if (vibratorHelper == null || vibrationEffect == null) {
            return;
        }
        if (this.hasPrimitives) {
            vibratorHelper.vibrate(vibrationEffect);
        } else {
            vibratorHelper.vibrate(VibrationEffect.createPredefined(0));
        }
    }
}
