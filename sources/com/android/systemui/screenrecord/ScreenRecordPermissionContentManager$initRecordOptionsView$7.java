package com.android.systemui.screenrecord;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Switch;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordPermissionContentManager$initRecordOptionsView$7 implements AdapterView.OnItemClickListener {
    public /* synthetic */ ScreenRecordPermissionContentManager this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Switch r0 = this.this$0.audioSwitch;
        if (r0 == null) {
            r0 = null;
        }
        r0.setChecked(true);
    }
}
