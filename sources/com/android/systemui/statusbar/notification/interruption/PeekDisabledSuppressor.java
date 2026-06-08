package com.android.systemui.statusbar.notification.interruption;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekDisabledSuppressor extends VisualInterruptionCondition {
    public GlobalSettings globalSettings;
    public HeadsUpManager headsUpManager;
    public boolean isEnabled;
    public VisualInterruptionDecisionLogger logger;
    public Handler mainHandler;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.isEnabled;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionSuppressor
    public final void start() {
        final Handler handler = this.mainHandler;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.interruption.PeekDisabledSuppressor$start$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                PeekDisabledSuppressor peekDisabledSuppressor = this.this$0;
                boolean z2 = peekDisabledSuppressor.isEnabled;
                peekDisabledSuppressor.isEnabled = peekDisabledSuppressor.globalSettings.getInt(0, "heads_up_notifications_enabled") != 0;
                PeekDisabledSuppressor peekDisabledSuppressor2 = this.this$0;
                VisualInterruptionDecisionLogger visualInterruptionDecisionLogger = peekDisabledSuppressor2.logger;
                boolean z3 = peekDisabledSuppressor2.isEnabled;
                LogBuffer logBuffer = visualInterruptionDecisionLogger.buffer;
                LogLevel logLevel = LogLevel.INFO;
                LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", logLevel, new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(0), null);
                ((LogMessageImpl) logMessageObtain).bool1 = z3;
                logBuffer.commit(logMessageObtain);
                if (z2) {
                    PeekDisabledSuppressor peekDisabledSuppressor3 = this.this$0;
                    if (peekDisabledSuppressor3.isEnabled) {
                        return;
                    }
                    LogBuffer logBuffer2 = peekDisabledSuppressor3.logger.buffer;
                    logBuffer2.commit(logBuffer2.obtain("VisualInterruptionDecisionProvider", logLevel, new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(2), null));
                    ((HeadsUpManagerImpl) this.this$0.headsUpManager).releaseAllImmediately();
                }
            }
        };
        GlobalSettings globalSettings = this.globalSettings;
        ((GlobalSettingsImpl) globalSettings).getClass();
        globalSettings.registerContentObserverAsync(Settings.Global.getUriFor("heads_up_notifications_enabled"), true, contentObserver);
        contentObserver.onChange(true);
    }
}
