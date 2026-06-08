package com.android.systemui.communal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalBackupRestoreStartable extends BroadcastReceiver implements CoreStartable {
    public final BroadcastDispatcher broadcastDispatcher;
    public final CommunalInteractor communalInteractor;
    public final Logger logger;
    public Map oldToNewWidgetIdMap = MapsKt.emptyMap();
    public final SecureSettings secureSettings;
    public boolean userSetupComplete;
    public final CommunalBackupRestoreStartable$userSetupObserver$1 userSetupObserver;

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.communal.CommunalBackupRestoreStartable$userSetupObserver$1] */
    public CommunalBackupRestoreStartable(BroadcastDispatcher broadcastDispatcher, CommunalInteractor communalInteractor, LogBuffer logBuffer, SecureSettings secureSettings, final Handler handler) {
        this.broadcastDispatcher = broadcastDispatcher;
        this.communalInteractor = communalInteractor;
        this.secureSettings = secureSettings;
        this.logger = new Logger(logBuffer, "CommunalBackupRestoreStartable");
        this.userSetupObserver = new ContentObserver(handler) { // from class: com.android.systemui.communal.CommunalBackupRestoreStartable$userSetupObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws Settings.SettingNotFoundException {
                this.maybeRestoreWidgets();
                CommunalBackupRestoreStartable communalBackupRestoreStartable = this;
                if (communalBackupRestoreStartable.userSetupComplete) {
                    communalBackupRestoreStartable.secureSettings.unregisterContentObserverSync(communalBackupRestoreStartable.userSetupObserver);
                }
            }
        };
    }

    public final void maybeRestoreWidgets() throws Settings.SettingNotFoundException {
        SecureSettings secureSettings = this.secureSettings;
        String stringForUser = ((SecureSettingsImpl) secureSettings).getStringForUser(secureSettings.getUserId(), "user_setup_complete");
        if (stringForUser == null) {
            throw new Settings.SettingNotFoundException("user_setup_complete");
        }
        try {
            boolean z = Integer.parseInt(stringForUser) > 0;
            if (this.userSetupComplete != z) {
                this.userSetupComplete = z;
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new CommunalBackupRestoreStartable$$ExternalSyntheticLambda0(1), null);
                logMessageObtain.setBool1(this.userSetupComplete);
                logger.getBuffer().commit(logMessageObtain);
            }
            if (!this.userSetupComplete || this.oldToNewWidgetIdMap.isEmpty()) {
                return;
            }
            Logger.i$default(this.logger, "Starting to restore widgets", null, 2, null);
            this.communalInteractor.widgetRepository.restoreWidgets(MapsKt.toMap(this.oldToNewWidgetIdMap));
            this.oldToNewWidgetIdMap = MapsKt.emptyMap();
        } catch (NumberFormatException unused) {
            throw new Settings.SettingNotFoundException("user_setup_complete");
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Settings.SettingNotFoundException {
        if (intent == null) {
            Logger.w$default(this.logger, "On app widget host restored, but intent is null", null, 2, null);
            return;
        }
        if (Intrinsics.areEqual(intent.getAction(), "android.appwidget.action.APPWIDGET_HOST_RESTORED") && intent.getIntExtra("hostId", 0) == 116) {
            int[] intArrayExtra = intent.getIntArrayExtra("appWidgetOldIds");
            int[] intArrayExtra2 = intent.getIntArrayExtra("appWidgetIds");
            if (intArrayExtra == null || intArrayExtra2 == null || intArrayExtra.length != intArrayExtra2.length) {
                Logger.w$default(this.logger, "On app widget host restored, but old to new ids mapping is invalid", null, 2, null);
                this.communalInteractor.widgetRepository.abortRestoreWidgets();
                return;
            }
            this.oldToNewWidgetIdMap = MapsKt.toMap(ArraysKt.zip(intArrayExtra, intArrayExtra2));
            Logger logger = this.logger;
            CommunalBackupRestoreStartable$$ExternalSyntheticLambda0 communalBackupRestoreStartable$$ExternalSyntheticLambda0 = new CommunalBackupRestoreStartable$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalBackupRestoreStartable$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(this.oldToNewWidgetIdMap.toString());
            logger.getBuffer().commit(logMessageObtain);
            maybeRestoreWidgets();
            if (this.userSetupComplete) {
                return;
            }
            SecureSettings secureSettings = this.secureSettings;
            SecureSettingsImpl secureSettingsImpl = (SecureSettingsImpl) secureSettings;
            secureSettingsImpl.registerContentObserverSync(secureSettingsImpl.getUriFor("user_setup_complete"), this.userSetupObserver);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this, new IntentFilter("android.appwidget.action.APPWIDGET_HOST_RESTORED"), null, null, 0, 60);
    }
}
