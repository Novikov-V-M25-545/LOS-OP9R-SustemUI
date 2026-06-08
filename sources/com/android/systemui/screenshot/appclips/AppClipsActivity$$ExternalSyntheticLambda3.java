package com.android.systemui.screenshot.appclips;

import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda3 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ AppClipsActivity f$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.f$0.mBacklinksDataTextView.setVisibility(z ? 0 : 8);
    }
}
