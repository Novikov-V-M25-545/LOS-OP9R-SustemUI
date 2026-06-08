package com.google.android.msdl.domain;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.data.repository.MSDLRepositoryImpl;
import com.google.android.msdl.data.repository.MSDLRepositoryImpl$Companion$HAPTIC_DATA$1;
import com.google.android.msdl.domain.InteractionProperties;
import com.google.android.msdl.domain.MSDLPlayer;
import com.google.android.msdl.logging.MSDLEvent;
import com.google.android.msdl.logging.MSDLHistoryLogger;
import com.google.android.msdl.logging.MSDLHistoryLoggerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MSDLPlayerImpl implements MSDLPlayer {
    public static final List REQUIRED_PRIMITIVES = Arrays.asList(3, 2, 7, 1, 8);
    public Executor executor;
    public MSDLHistoryLoggerImpl historyLogger;
    public MSDLRepositoryImpl repository;
    public Map useHapticFallbackForToken;
    public Vibrator vibrator;

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public final List getHistory() {
        MSDLHistoryLoggerImpl mSDLHistoryLoggerImpl = this.historyLogger;
        mSDLHistoryLoggerImpl.getClass();
        ArrayList arrayList = new ArrayList();
        int i = mSDLHistoryLoggerImpl.maxHistorySize;
        for (int i2 = 0; i2 < i; i2++) {
            MSDLEvent mSDLEvent = mSDLHistoryLoggerImpl.history[(mSDLHistoryLoggerImpl.head + i2) % i];
            if (mSDLEvent != null) {
                arrayList.add(mSDLEvent);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public final void playToken(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
        VibrationAttributes vibrationAttributesBuild;
        MSDLPlayer.Companion.getClass();
        if (MSDLPlayer.Companion.SYSTEM_FEEDBACK_LEVEL.compareTo(mSDLToken.getMinimumFeedbackLevel()) < 0) {
            return;
        }
        MSDLRepositoryImpl$Companion$HAPTIC_DATA$1 mSDLRepositoryImpl$Companion$HAPTIC_DATA$1 = (MSDLRepositoryImpl$Companion$HAPTIC_DATA$1) MSDLRepositoryImpl.HAPTIC_DATA.get(mSDLToken.getHapticToken());
        if (mSDLRepositoryImpl$Companion$HAPTIC_DATA$1 == null) {
            return;
        }
        HapticComposition hapticComposition = mSDLRepositoryImpl$Companion$HAPTIC_DATA$1.get();
        VibrationEffect vibrationEffectComposeIntoVibrationEffect$default = Intrinsics.areEqual(this.useHapticFallbackForToken.get(mSDLToken), Boolean.TRUE) ? hapticComposition.fallbackEffect : interactionProperties instanceof InteractionProperties.DynamicVibrationScale ? MSDLPlayerImplKt.composeIntoVibrationEffect$default(hapticComposition, Float.valueOf(((InteractionProperties.DynamicVibrationScale) interactionProperties).scale), 2) : MSDLPlayerImplKt.composeIntoVibrationEffect$default(hapticComposition, null, 3);
        if (vibrationEffectComposeIntoVibrationEffect$default == null || !this.vibrator.hasVibrator()) {
            return;
        }
        if ((interactionProperties != null ? interactionProperties.getVibrationAttributes() : null) != null) {
            vibrationAttributesBuild = interactionProperties.getVibrationAttributes();
        } else {
            vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(18).build();
            vibrationAttributesBuild.getClass();
        }
        Executor executor = this.executor;
        MSDLPlayerImpl$playData$1 mSDLPlayerImpl$playData$1 = new MSDLPlayerImpl$playData$1();
        mSDLPlayerImpl$playData$1.this$0 = this;
        mSDLPlayerImpl$playData$1.$effect = vibrationEffectComposeIntoVibrationEffect$default;
        mSDLPlayerImpl$playData$1.$attributes = vibrationAttributesBuild;
        VarHandle.storeStoreFence();
        executor.execute(mSDLPlayerImpl$playData$1);
        MSDLHistoryLoggerImpl mSDLHistoryLoggerImpl = this.historyLogger;
        String strName = mSDLToken.name();
        String string = interactionProperties != null ? interactionProperties.toString() : null;
        MSDLHistoryLogger.Companion.getClass();
        String str = MSDLHistoryLogger.Companion.DATE_FORMAT.format(Long.valueOf(System.currentTimeMillis()));
        MSDLEvent mSDLEvent = new MSDLEvent();
        mSDLEvent.tokenName = strName;
        mSDLEvent.properties = string;
        mSDLEvent.timeStamp = str;
        VarHandle.storeStoreFence();
        MSDLEvent[] mSDLEventArr = mSDLHistoryLoggerImpl.history;
        int i = mSDLHistoryLoggerImpl.head;
        mSDLEventArr[i] = mSDLEvent;
        mSDLHistoryLoggerImpl.head = (i + 1) % mSDLHistoryLoggerImpl.maxHistorySize;
    }

    public final String toString() {
        return StringsKt__IndentKt.trimIndent("\n            Default MSDL player implementation.\n            Vibrator: " + this.vibrator + "\n            Repository: " + this.repository + "\n        ");
    }
}
