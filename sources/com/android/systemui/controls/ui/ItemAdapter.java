package com.android.systemui.controls.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ItemAdapter extends ArrayAdapter {
    public LayoutInflater layoutInflater;
    public int resource;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewHolder {
        public ImageView iconView;
        public TextView titleView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Object item = getItem(i);
        item.getClass();
        SelectionItem selectionItem = (SelectionItem) item;
        if (view == null) {
            view = this.layoutInflater.inflate(this.resource, viewGroup, false);
        }
        Object tag = view.getTag();
        ViewHolder viewHolder = tag instanceof ViewHolder ? (ViewHolder) tag : null;
        if (viewHolder == null) {
            viewHolder = new ViewHolder();
            viewHolder.titleView = (TextView) view.requireViewById(R.id.controls_spinner_item);
            viewHolder.iconView = (ImageView) view.requireViewById(R.id.app_icon);
            VarHandle.storeStoreFence();
            view.setTag(viewHolder);
        }
        viewHolder.titleView.setText(selectionItem.getTitle());
        viewHolder.iconView.setImageDrawable(selectionItem.icon);
        return view;
    }
}
