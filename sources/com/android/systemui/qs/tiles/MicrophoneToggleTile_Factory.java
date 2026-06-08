package com.android.systemui.qs.tiles;

import android.os.Handler;
import android.os.Looper;
import android.safetycenter.SafetyCenterManager;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MicrophoneToggleTile_Factory implements Provider {
    public static MicrophoneToggleTile newInstance(Handler handler, Looper looper, SafetyCenterManager safetyCenterManager, MetricsLogger metricsLogger, ActivityStarter activityStarter, FalsingManager falsingManager, StatusBarStateController statusBarStateController, QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, QSLogger qSLogger, IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController) {
        return new MicrophoneToggleTile(handler, looper, safetyCenterManager, metricsLogger, activityStarter, falsingManager, statusBarStateController, qSHostAdapter, qsEventLoggerImpl, qSLogger, individualSensorPrivacyController, keyguardStateController);
    }
}
