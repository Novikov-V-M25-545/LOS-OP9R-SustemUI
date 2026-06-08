package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda36 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceChipViewModel mediaDeviceChipViewModel = (MediaDeviceChipViewModel) this.f$0;
                mediaDeviceChipViewModel.onClick.invoke((Expandable) this.f$1);
                break;
            default:
                ((MediaNavigationViewModel.Showing) ((MediaNavigationViewModel) this.f$0)).onScrubFinished.invoke(Offset.m379boximpl(((MediaKt$Navigation$1$1$sliderDragDelta$1$1) this.f$1).value));
                break;
        }
        return Unit.INSTANCE;
    }
}
