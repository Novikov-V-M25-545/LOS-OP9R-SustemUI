package com.android.systemui.accessibility.hearingaid;

import android.media.AudioManager;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HearingAidAudioRoutingHelper;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesInputRoutingController {
    public AudioManager audioManager;
    public HearingAidAudioRoutingHelper audioRoutingHelper;
    public CoroutineDispatcher backgroundDispatcher;
    public ContextScope bgCoroutineScope;
    public CachedBluetoothDevice cachedDevice;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface InputRoutingControlAvailableCallback {
        void onResult(boolean z);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputRoutingValue {
        public static final /* synthetic */ InputRoutingValue[] $VALUES;

        static {
            InputRoutingValue[] inputRoutingValueArr = {new InputRoutingValue("HEARING_DEVICE", 0), new InputRoutingValue("BUILTIN_MIC", 1)};
            $VALUES = inputRoutingValueArr;
            EnumEntriesKt.enumEntries(inputRoutingValueArr);
        }

        public static InputRoutingValue valueOf(String str) {
            return (InputRoutingValue) Enum.valueOf(InputRoutingValue.class, str);
        }

        public static InputRoutingValue[] values() {
            return (InputRoutingValue[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$isInputRoutingControlAvailableInternal(com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController.access$isInputRoutingControlAvailableInternal(com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
