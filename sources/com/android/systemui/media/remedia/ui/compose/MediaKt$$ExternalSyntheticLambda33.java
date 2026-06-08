package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda33 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                MediaKt.DeviceChip((MediaDeviceChipViewModel) this.f$0, (DeviceChipStyle) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                MediaKt.SeekBarThumb((MutableInteractionSource) this.f$0, (SliderColors) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 2:
                ((Integer) obj2).getClass();
                MediaKt.Card((MediaViewModel$cards$2$1$1) this.f$0, (MediaPresentationStyle) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                MediaKt.CardBackground((Icon) this.f$0, (MediaKt$rememberAnimatedColorScheme$1$1) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
