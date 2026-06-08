package com.android.systemui.screenshot.appclips;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListPopupWindow;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda9 implements AdapterView.OnItemClickListener {
    public /* synthetic */ AppClipsActivity f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ ListPopupWindow f$2;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        AppClipsActivity appClipsActivity = this.f$0;
        List list = this.f$1;
        ListPopupWindow listPopupWindow = this.f$2;
        appClipsActivity.mViewModel.mSelectedBacklinksLiveData.setValue((InternalBacklinksData) list.get(i));
        listPopupWindow.dismiss();
    }
}
