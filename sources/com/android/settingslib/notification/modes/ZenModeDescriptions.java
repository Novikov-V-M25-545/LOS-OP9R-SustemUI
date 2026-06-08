package com.android.settingslib.notification.modes;

import android.content.Context;
import android.service.notification.ZenModeConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZenModeDescriptions {
    public final Context mContext;

    public ZenModeDescriptions(Context context) {
        this.mContext = context;
    }

    public final String getTriggerDescription(ZenMode zenMode) {
        if (zenMode.isManualDnd() && zenMode.isActive()) {
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(zenMode.mRule.getConditionId());
            if (jTryParseCountdownConditionId > 0) {
                return this.mContext.getString(17042236, ZenModeConfig.getFormattedTime(this.mContext, jTryParseCountdownConditionId, ZenModeConfig.isToday(jTryParseCountdownConditionId), this.mContext.getUserId()));
            }
        }
        String triggerDescription = zenMode.mRule.getTriggerDescription();
        if (triggerDescription == null || triggerDescription.isEmpty()) {
            return null;
        }
        return triggerDescription;
    }
}
