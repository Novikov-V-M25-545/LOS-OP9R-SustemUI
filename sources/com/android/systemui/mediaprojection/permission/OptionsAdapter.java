package com.android.systemui.mediaprojection.permission;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OptionsAdapter extends ArrayAdapter {
    public List options;

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.screen_share_dialog_spinner_item_text, viewGroup, false);
        TextView textView = (TextView) viewInflate.requireViewById(android.R.id.text1);
        TextView textView2 = (TextView) viewInflate.requireViewById(android.R.id.text2);
        textView.setText((CharSequence) getItem(i));
        textView2.setText(((ScreenShareOption) this.options.get(i)).spinnerDisabledText);
        if (isEnabled(i)) {
            textView2.setVisibility(8);
            textView.setEnabled(true);
            return viewInflate;
        }
        textView2.setVisibility(0);
        textView2.setEnabled(false);
        textView2.setTextColor(getContext().getColorStateList(R.color.menu_item_text));
        textView2.setText(R.string.media_projection_entry_app_permission_dialog_single_app_not_supported);
        textView.setEnabled(false);
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((ScreenShareOption) this.options.get(i)).spinnerDisabledText == null;
    }
}
