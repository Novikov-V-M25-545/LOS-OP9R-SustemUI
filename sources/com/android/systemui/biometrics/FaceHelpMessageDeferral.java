package com.android.systemui.biometrics;

import com.android.keyguard.logging.BiometricMessageDeferralLogger;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticLambda1;
import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDeferral implements Dumpable {
    public Map acquiredInfoToHelpString;
    public Set acquiredInfoToIgnore;
    public FaceHelpMessageDebouncer faceHelpMessageDebouncer;
    public BiometricMessageDeferralLogger logBuffer;
    public Set messagesToDefer;
    public Lazy systemClock;
    public float threshold;
    public int totalFrames;
    public long windowToAnalyzeLastNFrames;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("messagesToDefer=" + this.messagesToDefer);
        printWriter.println("totalFrames=" + this.totalFrames);
        printWriter.println("threshold=" + this.threshold);
        printWriter.println("windowToAnalyzeLastNFrames(ms)=" + this.windowToAnalyzeLastNFrames);
    }

    public final CharSequence getDeferredMessage() {
        FaceHelpMessageDebouncer faceHelpMessageDebouncer = this.faceHelpMessageDebouncer;
        ((SystemClockImpl) ((SystemClock) this.systemClock.get())).getClass();
        HelpFaceAuthenticationStatus messageToShow = faceHelpMessageDebouncer.getMessageToShow(android.os.SystemClock.elapsedRealtime());
        return (CharSequence) this.acquiredInfoToHelpString.get(messageToShow != null ? Integer.valueOf(messageToShow.msgId) : null);
    }

    public final void processFrame(int i) {
        Lazy lazy = this.systemClock;
        FaceHelpMessageDebouncer faceHelpMessageDebouncer = this.faceHelpMessageDebouncer;
        BiometricMessageDeferralLogger biometricMessageDeferralLogger = this.logBuffer;
        if (this.messagesToDefer.isEmpty()) {
            return;
        }
        if (this.acquiredInfoToIgnore.contains(Integer.valueOf(i))) {
            LogBuffer logBuffer = biometricMessageDeferralLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain(biometricMessageDeferralLogger.tag, LogLevel.DEBUG, new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(1), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            return;
        }
        this.totalFrames++;
        ((SystemClockImpl) ((SystemClock) lazy.get())).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = new HelpFaceAuthenticationStatus(i, jElapsedRealtime, null);
        if (this.totalFrames == 1) {
            faceHelpMessageDebouncer.startNewFaceAuthSession(jElapsedRealtime);
        }
        faceHelpMessageDebouncer.helpFaceAuthStatuses.add(helpFaceAuthenticationStatus);
        Objects.toString(helpFaceAuthenticationStatus);
        int i2 = this.totalFrames;
        ((SystemClockImpl) ((SystemClock) lazy.get())).getClass();
        HelpFaceAuthenticationStatus messageToShow = faceHelpMessageDebouncer.getMessageToShow(android.os.SystemClock.elapsedRealtime());
        String strValueOf = String.valueOf(messageToShow != null ? Integer.valueOf(messageToShow.msgId) : null);
        LogBuffer logBuffer2 = biometricMessageDeferralLogger.logBuffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain(biometricMessageDeferralLogger.tag, LogLevel.DEBUG, new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = i2;
        logMessageImpl.str1 = strValueOf;
        logBuffer2.commit(logMessageObtain2);
    }

    public final void reset$1() {
        this.totalFrames = 0;
        this.acquiredInfoToHelpString.clear();
        BiometricMessageDeferralLogger biometricMessageDeferralLogger = this.logBuffer;
        biometricMessageDeferralLogger.logBuffer.log(biometricMessageDeferralLogger.tag, LogLevel.DEBUG, "reset", null);
    }

    public final void updateMessage(int i, String str) {
        if (this.messagesToDefer.contains(Integer.valueOf(i)) && !Objects.equals(this.acquiredInfoToHelpString.get(Integer.valueOf(i)), str)) {
            BiometricMessageDeferralLogger biometricMessageDeferralLogger = this.logBuffer;
            LogBuffer logBuffer = biometricMessageDeferralLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain(biometricMessageDeferralLogger.tag, LogLevel.DEBUG, new BiometricMessageDeferralLogger$$ExternalSyntheticLambda1(2), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.str1 = str;
            logBuffer.commit(logMessageObtain);
            this.acquiredInfoToHelpString.put(Integer.valueOf(i), str);
        }
    }
}
