package com.android.settingslib.fuelgauge;

import android.content.Intent;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryStatus {
    public int chargingStatus;
    public int health;
    public Optional incompatibleCharger;
    public int level;
    public int maxChargingWattage;
    public int plugged;
    public boolean present;
    public int status;

    public BatteryStatus(Intent intent, boolean z) {
        Optional optionalOf = Optional.of(Boolean.valueOf(z));
        this.status = intent.getIntExtra("status", 1);
        this.plugged = intent.getIntExtra("plugged", 0);
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", 0);
        this.level = intExtra2 == 0 ? -1 : Math.round((intExtra / intExtra2) * 100.0f);
        this.health = intent.getIntExtra("health", 1);
        this.chargingStatus = intent.getIntExtra("android.os.extra.CHARGING_STATUS", 1);
        this.present = intent.getBooleanExtra("present", true);
        this.incompatibleCharger = optionalOf;
        int intExtra3 = intent.getIntExtra("max_charging_current", -1);
        int intExtra4 = intent.getIntExtra("max_charging_voltage", -1);
        this.maxChargingWattage = intExtra3 > 0 ? (int) Math.round(((double) intExtra3) * 0.001d * ((double) (intExtra4 <= 0 ? 5000000 : intExtra4)) * 0.001d) : -1;
    }

    public final boolean isPluggedIn() {
        int i = this.plugged;
        return i == 1 || i == 2 || i == 4 || i == 8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryStatus{status=");
        sb.append(this.status);
        sb.append(",level=");
        sb.append(this.level);
        sb.append(",plugged=");
        sb.append(this.plugged);
        sb.append(",chargingStatus=");
        sb.append(this.chargingStatus);
        sb.append(",maxChargingWattage=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.maxChargingWattage, "}");
    }
}
