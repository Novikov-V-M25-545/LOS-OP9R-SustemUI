package com.android.systemui.keyguard;

import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticLambda10;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardIndicationRotateTextViewController extends ViewController implements Dumpable {
    public int mCurrIndicationType;
    public CharSequence mCurrMessage;
    public DelayableExecutor mExecutor;
    public Map mIndicationMessages;
    public List mIndicationQueue;
    public ColorStateList mInitialTextColorState;
    public boolean mIsDozing;
    public long mLastIndicationSwitch;
    public KeyguardLogger mLogger;
    public float mMaxAlpha;
    ShowNextIndication mShowNextIndicationRunnable;
    public StatusBarStateController mStatusBarStateController;
    public AnonymousClass1 mStatusBarStateListener;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardIndicationRotateTextViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.this$0;
            ((KeyguardIndicationTextView) keyguardIndicationRotateTextViewController.mView).setAlpha((1.0f - f) * keyguardIndicationRotateTextViewController.mMaxAlpha);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.this$0;
            if (z == keyguardIndicationRotateTextViewController.mIsDozing) {
                return;
            }
            keyguardIndicationRotateTextViewController.mIsDozing = z;
            if (z) {
                keyguardIndicationRotateTextViewController.showIndication(-1);
            } else if (keyguardIndicationRotateTextViewController.mIndicationQueue.size() > 0) {
                keyguardIndicationRotateTextViewController.showIndication(((Integer) keyguardIndicationRotateTextViewController.mIndicationQueue.get(0)).intValue());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowNextIndication {
        public ExecutorImpl.ExecutionToken mCancelDelayedRunnable;
        public KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 mShowIndicationRunnable;
        public /* synthetic */ KeyguardIndicationRotateTextViewController this$0;
    }

    public static String indicationTypeToString(int i) {
        switch (i) {
            case -1:
                return "none";
            case 0:
                return "owner_info";
            case 1:
                return "disclosure";
            case 2:
                return "logout";
            case 3:
                return "battery";
            case 4:
                return "alignment";
            case 5:
                return "transient";
            case 6:
                return "trust";
            case 7:
                return "persistent_unlock_message";
            case 8:
                return "user_locked";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
            default:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "unknown[", "]");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "reverse_charging";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "biometric_message";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "biometric_message_followup";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "adaptive_auth";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "watch_disconnected";
            case 16:
                return "secure_lock_device";
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "KeyguardIndicationRotatingTextViewController:", "    currentTextViewMessage=");
        sbM.append((Object) ((KeyguardIndicationTextView) this.mView).getText());
        printWriter.println(sbM.toString());
        printWriter.println("    currentStoredMessage=" + ((Object) ((KeyguardIndicationTextView) this.mView).mMessage));
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    dozing:"), this.mIsDozing, printWriter, "    queue:");
        sbM2.append(this.mIndicationQueue);
        printWriter.println(sbM2.toString());
        printWriter.println("    showNextIndicationRunnable:" + this.mShowNextIndicationRunnable);
        if (this.mIndicationMessages.keySet().size() > 0) {
            printWriter.println("    All messages:");
            for (Integer num : this.mIndicationMessages.keySet()) {
                StringBuilder sbM3 = MutableObjectList$$ExternalSyntheticOutline0.m(num.intValue(), "        type=", " ");
                sbM3.append(this.mIndicationMessages.get(num));
                printWriter.println(sbM3.toString());
            }
        }
    }

    public final void hideIndication(int i) {
        if (!this.mIndicationMessages.containsKey(Integer.valueOf(i)) || TextUtils.isEmpty(((KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i))).mMessage)) {
            return;
        }
        updateIndication(i, null, true);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mStatusBarStateController.addCallback(this.mStatusBarStateListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mStatusBarStateController.removeCallback(this.mStatusBarStateListener);
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
    }

    public final void scheduleShowNextIndication(long j) {
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
        ShowNextIndication showNextIndication2 = new ShowNextIndication();
        showNextIndication2.this$0 = this;
        KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0();
        keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0.f$0 = showNextIndication2;
        VarHandle.storeStoreFence();
        showNextIndication2.mShowIndicationRunnable = keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0;
        showNextIndication2.mCancelDelayedRunnable = this.mExecutor.executeDelayed(keyguardIndicationRotateTextViewController$ShowNextIndication$$ExternalSyntheticLambda0, j);
        VarHandle.storeStoreFence();
        this.mShowNextIndicationRunnable = showNextIndication2;
    }

    public final void showIndication(int i) {
        CharSequence charSequence;
        Long l;
        ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
        if (showNextIndication != null) {
            ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
            if (executionToken != null) {
                executionToken.run();
                showNextIndication.mCancelDelayedRunnable = null;
            }
            this.mShowNextIndicationRunnable = null;
        }
        CharSequence charSequence2 = this.mCurrMessage;
        int i2 = this.mCurrIndicationType;
        this.mCurrIndicationType = i;
        this.mCurrMessage = this.mIndicationMessages.get(Integer.valueOf(i)) != null ? ((KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i))).mMessage : null;
        List list = this.mIndicationQueue;
        KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(2);
        keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        ((ArrayList) list).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0);
        if (this.mCurrIndicationType != -1) {
            this.mIndicationQueue.add(Integer.valueOf(i));
        }
        this.mLastIndicationSwitch = SystemClock.uptimeMillis();
        if (!TextUtils.equals(charSequence2, this.mCurrMessage) || i2 != this.mCurrIndicationType) {
            KeyguardLogger keyguardLogger = this.mLogger;
            CharSequence charSequence3 = this.mCurrMessage;
            String string = charSequence3 != null ? charSequence3.toString() : null;
            LogBuffer logBuffer = keyguardLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            KeyguardLogger$$ExternalSyntheticLambda10 keyguardLogger$$ExternalSyntheticLambda10 = new KeyguardLogger$$ExternalSyntheticLambda10();
            keyguardLogger$$ExternalSyntheticLambda10.f$0 = keyguardLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", logLevel, keyguardLogger$$ExternalSyntheticLambda10, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.str1 = string;
            logBuffer.commit(logMessageObtain);
            KeyguardIndicationTextView keyguardIndicationTextView = (KeyguardIndicationTextView) this.mView;
            KeyguardIndication keyguardIndication = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
            if (keyguardIndication == null) {
                charSequence = null;
            } else {
                keyguardIndicationTextView.getClass();
                charSequence = keyguardIndication.mMessage;
            }
            keyguardIndicationTextView.switchIndication(charSequence, keyguardIndication, null);
        }
        if (this.mCurrIndicationType == -1 || ((ArrayList) this.mIndicationQueue).size() <= 1) {
            return;
        }
        KeyguardIndication keyguardIndication2 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
        scheduleShowNextIndication(Math.max((keyguardIndication2 == null || (l = keyguardIndication2.mMinVisibilityMillis) == null) ? 0L : l.longValue(), 3500L));
    }

    public final void updateIndication(int i, KeyguardIndication keyguardIndication, boolean z) {
        Long l;
        Long l2;
        if (i == 10) {
            return;
        }
        KeyguardIndication keyguardIndication2 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(this.mCurrIndicationType));
        long jLongValue = 0;
        long jLongValue2 = (keyguardIndication2 == null || (l2 = keyguardIndication2.mMinVisibilityMillis) == null) ? 0L : l2.longValue();
        boolean z2 = (keyguardIndication == null || TextUtils.isEmpty(keyguardIndication.mMessage)) ? false : true;
        if (z2) {
            if (!this.mIndicationQueue.contains(Integer.valueOf(i))) {
                this.mIndicationQueue.add(Integer.valueOf(i));
            }
            this.mIndicationMessages.put(Integer.valueOf(i), keyguardIndication);
        } else {
            this.mIndicationMessages.remove(Integer.valueOf(i));
            List list = this.mIndicationQueue;
            KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(0);
            keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            ((ArrayList) list).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0);
        }
        if (this.mIsDozing) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.mLastIndicationSwitch;
        boolean z3 = jUptimeMillis >= jLongValue2;
        if (!z2) {
            if (this.mCurrIndicationType == i && !z2 && z) {
                ShowNextIndication showNextIndication = this.mShowNextIndicationRunnable;
                if (showNextIndication == null) {
                    showIndication(-1);
                    return;
                }
                ExecutorImpl.ExecutionToken executionToken = showNextIndication.mCancelDelayedRunnable;
                if (executionToken != null) {
                    executionToken.run();
                    showNextIndication.mCancelDelayedRunnable = null;
                }
                showNextIndication.mShowIndicationRunnable.run();
                return;
            }
            return;
        }
        int i2 = this.mCurrIndicationType;
        if (i2 == -1 || i2 == i) {
            showIndication(i);
            return;
        }
        if (z) {
            if (z3) {
                showIndication(i);
                return;
            }
            List list2 = this.mIndicationQueue;
            KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0 keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02 = new KeyguardIndicationRotateTextViewController$$ExternalSyntheticLambda0(1);
            keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02.f$0 = i;
            VarHandle.storeStoreFence();
            ((ArrayList) list2).removeIf(keyguardIndicationRotateTextViewController$$ExternalSyntheticLambda02);
            this.mIndicationQueue.add(0, Integer.valueOf(i));
            scheduleShowNextIndication(jLongValue2 - jUptimeMillis);
            return;
        }
        if (this.mShowNextIndicationRunnable != null) {
            return;
        }
        KeyguardIndication keyguardIndication3 = (KeyguardIndication) this.mIndicationMessages.get(Integer.valueOf(i));
        if (keyguardIndication3 != null && (l = keyguardIndication3.mMinVisibilityMillis) != null) {
            jLongValue = l.longValue();
        }
        long jMax = Math.max(jLongValue, 3500L);
        if (jUptimeMillis >= jMax) {
            showIndication(i);
        } else {
            scheduleShowNextIndication(jMax - jUptimeMillis);
        }
    }
}
