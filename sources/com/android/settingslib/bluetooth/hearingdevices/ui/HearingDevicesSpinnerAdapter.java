package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesSpinnerAdapter extends ArrayAdapter {
    public final Context mContext;
    public int mSelectedPosition;

    public HearingDevicesSpinnerAdapter(Context context) {
        super(context, R.layout.hearing_devices_spinner_view, R.id.hearing_devices_spinner_text);
        setDropDownViewResource(R.layout.hearing_devices_spinner_dropdown_view);
        this.mContext = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        View dropDownView = super.getDropDownView(i, view, viewGroup);
        boolean z = i == this.mSelectedPosition;
        dropDownView.setBackgroundResource(z ? R.drawable.hearing_devices_spinner_selected_background : R.drawable.hearing_devices_spinner_unselected_background);
        View viewFindViewById = dropDownView.findViewById(R.id.hearing_devices_spinner_check_icon);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        TextView textView = (TextView) dropDownView.findViewById(R.id.hearing_devices_spinner_text);
        if (textView != null) {
            textView.setTextColor(this.mContext.getColor(z ? android.R.color.materialColorOnSecondaryContainer : android.R.color.materialColorOnTertiaryFixed));
        }
        return dropDownView;
    }

    public final void setSelected(int i) {
        this.mSelectedPosition = i;
        notifyDataSetChanged();
    }
}
