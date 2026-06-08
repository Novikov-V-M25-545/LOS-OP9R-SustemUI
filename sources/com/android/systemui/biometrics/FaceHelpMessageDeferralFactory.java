package com.android.systemui.biometrics;

import android.content.res.Resources;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDeferralFactory {
    public final DumpManager dumpManager;
    public final LogBuffer logBuffer;
    public final Resources resources;
    public final Lazy systemClock;

    public FaceHelpMessageDeferralFactory(Resources resources, LogBuffer logBuffer, DumpManager dumpManager, Lazy lazy) {
        this.resources = resources;
        this.logBuffer = logBuffer;
        this.dumpManager = dumpManager;
        this.systemClock = lazy;
    }

    public final FaceHelpMessageDeferral create() {
        String string = UUID.randomUUID().toString();
        Resources resources = this.resources;
        String strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m("FaceHelpMessageDeferral[", string, "]");
        BiometricMessageDeferralLogger biometricMessageDeferralLogger = new BiometricMessageDeferralLogger();
        biometricMessageDeferralLogger.logBuffer = this.logBuffer;
        biometricMessageDeferralLogger.tag = strM;
        VarHandle.storeStoreFence();
        int[] intArray = resources.getIntArray(R.array.config_face_help_msgs_defer_until_timeout);
        HashSet hashSet = new HashSet(MapsKt__MapsJVMKt.mapCapacity(intArray.length));
        ArraysKt.toCollection(intArray, hashSet);
        int[] intArray2 = resources.getIntArray(R.array.config_face_help_msgs_ignore);
        HashSet hashSet2 = new HashSet(MapsKt__MapsJVMKt.mapCapacity(intArray2.length));
        ArraysKt.toCollection(intArray2, hashSet2);
        float f = resources.getFloat(R.dimen.config_face_help_msgs_defer_until_timeout_threshold);
        long integer = resources.getInteger(R.integer.config_face_help_msgs_defer_analyze_timeframe);
        FaceHelpMessageDeferral faceHelpMessageDeferral = new FaceHelpMessageDeferral();
        faceHelpMessageDeferral.messagesToDefer = hashSet;
        faceHelpMessageDeferral.acquiredInfoToIgnore = hashSet2;
        faceHelpMessageDeferral.threshold = f;
        faceHelpMessageDeferral.windowToAnalyzeLastNFrames = integer;
        faceHelpMessageDeferral.logBuffer = biometricMessageDeferralLogger;
        faceHelpMessageDeferral.systemClock = this.systemClock;
        faceHelpMessageDeferral.faceHelpMessageDebouncer = new FaceHelpMessageDebouncer(f, 0, integer, 0L);
        new HashMap();
        faceHelpMessageDeferral.acquiredInfoToHelpString = new HashMap();
        this.dumpManager.registerNormalDumpable(FaceHelpMessageDeferral.class.getName() + "[" + string + "]", faceHelpMessageDeferral);
        return faceHelpMessageDeferral;
    }
}
