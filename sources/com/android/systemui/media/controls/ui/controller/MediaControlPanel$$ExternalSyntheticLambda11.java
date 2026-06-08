package com.android.systemui.media.controls.ui.controller;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ TextView f$1;
    public /* synthetic */ MediaData f$2;
    public /* synthetic */ TextView f$3;
    public /* synthetic */ ConstraintSet f$4;
    public /* synthetic */ ConstraintSet f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaControlPanel mediaControlPanel = this.f$0;
        TextView textView = this.f$1;
        MediaData mediaData = this.f$2;
        TextView textView2 = this.f$3;
        ConstraintSet constraintSet = this.f$4;
        ConstraintSet constraintSet2 = this.f$5;
        textView.setText(mediaData.song);
        textView2.setText(mediaData.artist);
        boolean z = mediaData.isExplicit;
        MediaControlPanel.setVisibleAndAlpha(constraintSet, R.id.media_explicit_indicator, z);
        MediaControlPanel.setVisibleAndAlpha(constraintSet2, R.id.media_explicit_indicator, z);
        mediaControlPanel.mMediaViewController.refreshState();
        return Unit.INSTANCE;
    }
}
