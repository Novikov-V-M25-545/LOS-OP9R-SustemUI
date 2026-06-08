package com.android.systemui.statusbar.pipeline.shared.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectivityRepositoryImpl$forceHiddenSlots$1$callback$1 implements TunerService.Tunable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ ConnectivityInputLogger $logger;
    public /* synthetic */ ConnectivityRepositoryImpl this$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        Set setAccess$toSlotSet;
        List listSplit$default;
        ConnectivityRepositoryImpl connectivityRepositoryImpl = this.this$0;
        if (Intrinsics.areEqual(str, "icon_blacklist")) {
            LogBuffer logBuffer = this.$logger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", LogLevel.DEBUG, new ConnectivityInputLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = str2;
            logBuffer.commit(logMessageObtain);
            if (str2 == null || (listSplit$default = StringsKt.split$default(str2, new String[]{","}, 6)) == null || (setAccess$toSlotSet = ConnectivityRepositoryImpl.Companion.access$toSlotSet(listSplit$default, connectivityRepositoryImpl.connectivitySlots)) == null) {
                setAccess$toSlotSet = connectivityRepositoryImpl.defaultHiddenIcons;
            }
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(setAccess$toSlotSet);
        }
    }
}
