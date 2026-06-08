package com.android.systemui.log.echo;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.settings.GlobalSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogcatEchoTrackerDebug implements LogcatEchoTracker {
    public final CoroutineScope applicationScope;
    public volatile Map bufferOverrides;
    public final CommandRegistry commandRegistry;
    public final GlobalSettings globalSettings;
    public final CoroutineDispatcher sequentialBgDispatcher;
    public final LogcatEchoSettingFormat settingFormat;
    public volatile Map tagOverrides;

    public LogcatEchoTrackerDebug(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, GlobalSettings globalSettings, CommandRegistry commandRegistry) {
        this.applicationScope = coroutineScope;
        this.globalSettings = globalSettings;
        this.commandRegistry = commandRegistry;
        CoroutineDispatcher.Key key = CoroutineDispatcher.Key;
        this.sequentialBgDispatcher = coroutineDispatcher.limitedParallelism(1);
        this.bufferOverrides = MapsKt.emptyMap();
        this.tagOverrides = MapsKt.emptyMap();
        this.settingFormat = new LogcatEchoSettingFormat();
    }

    @Override // com.android.systemui.log.LogcatEchoTracker
    public final boolean isBufferLoggable(LogLevel logLevel, String str) {
        LogLevel logLevel2 = (LogLevel) this.bufferOverrides.get(str);
        if (logLevel2 == null) {
            logLevel2 = LogcatEchoTrackerDebugKt.DEFAULT_LOG_LEVEL;
        }
        return logLevel.compareTo(logLevel2) >= 0;
    }

    @Override // com.android.systemui.log.LogcatEchoTracker
    public final boolean isTagLoggable(LogLevel logLevel, String str) {
        LogLevel logLevel2 = (LogLevel) this.tagOverrides.get(str);
        if (logLevel2 == null) {
            logLevel2 = LogcatEchoTrackerDebugKt.DEFAULT_LOG_LEVEL;
        }
        return logLevel.compareTo(logLevel2) >= 0;
    }

    public final List listEchoOverrides() {
        ArrayList arrayList = new ArrayList();
        Map map = this.bufferOverrides;
        Map map2 = this.tagOverrides;
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new LogcatEchoOverride(EchoOverrideType.BUFFER, (String) entry.getKey(), (LogLevel) entry.getValue()));
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            arrayList.add(new LogcatEchoOverride(EchoOverrideType.TAG, (String) entry2.getKey(), (LogLevel) entry2.getValue()));
        }
        return arrayList;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.sequentialBgDispatcher, null, new LogcatEchoTrackerDebug$loadEchoOverrides$1(this, null), 5);
        LogcatEchoTrackerDebug$$ExternalSyntheticLambda0 logcatEchoTrackerDebug$$ExternalSyntheticLambda0 = new LogcatEchoTrackerDebug$$ExternalSyntheticLambda0();
        logcatEchoTrackerDebug$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("echo", logcatEchoTrackerDebug$$ExternalSyntheticLambda0);
    }
}
