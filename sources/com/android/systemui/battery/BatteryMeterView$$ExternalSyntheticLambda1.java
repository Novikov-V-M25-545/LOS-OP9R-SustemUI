package com.android.systemui.battery;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BatteryMeterView$$ExternalSyntheticLambda1 implements BatteryController.EstimateFetchCompletion {
    public /* synthetic */ BatteryMeterView f$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.EstimateFetchCompletion
    public final void onBatteryRemainingEstimateRetrieved(String str) {
        BatteryMeterView batteryMeterView = this.f$0;
        if (batteryMeterView.mBatteryPercentView == null) {
            TextView textView = (TextView) LayoutInflater.from(batteryMeterView.getContext()).inflate(R.layout.battery_percentage_view, (ViewGroup) null);
            batteryMeterView.mBatteryPercentView = textView;
            int i = batteryMeterView.mPercentageStyleId;
            if (i != 0) {
                textView.setTextAppearance(i);
            }
            float fontMetricsInt = batteryMeterView.mBatteryPercentView.getPaint().getFontMetricsInt(null);
            batteryMeterView.mBatteryPercentView.setLineHeight(0, fontMetricsInt);
            batteryMeterView.addView(batteryMeterView.mBatteryPercentView, new LinearLayout.LayoutParams(-2, (int) Math.ceil(fontMetricsInt)));
        }
        if (str == null || batteryMeterView.mShowPercentMode != 3) {
            batteryMeterView.mEstimateText = null;
            batteryMeterView.mBatteryPercentView.setText((CharSequence) null);
            batteryMeterView.updateContentDescription();
        } else {
            batteryMeterView.mEstimateText = str;
            batteryMeterView.mBatteryPercentView.setText(str);
            batteryMeterView.updateContentDescription();
        }
    }
}
