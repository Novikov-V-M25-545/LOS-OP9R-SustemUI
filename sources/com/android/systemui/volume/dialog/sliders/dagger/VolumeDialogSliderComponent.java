package com.android.systemui.volume.dialog.sliders.dagger;

import com.android.systemui.volume.dialog.sliders.ui.VolumeDialogOverscrollViewBinder;
import com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VolumeDialogSliderComponent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
    }

    VolumeDialogOverscrollViewBinder overscrollViewBinder();

    VolumeDialogSliderViewBinder sliderViewBinder();
}
