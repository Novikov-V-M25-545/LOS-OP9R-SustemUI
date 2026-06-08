package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SnapSpec;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaOutputComponent$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((AnimatedContentTransitionScopeImpl) obj).getTargetState() instanceof DeviceIconViewModel.IsPlaying ? AnimatedContentKt.togetherWith(EnterExitTransitionKt.m8scaleInL8ZKhE$default(AnimationSpecKt.tween$default(400, 700, null, 4), 0.9f, 0L, 4).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(400, 700, null, 4), 2)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.snap$default(), 2)) : AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(new SnapSpec(900), 2), EnterExitTransitionKt.m9scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(400, 500, null, 4), 0.9f, 0L, 4).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 500, null, 4), 2)));
            case 1:
                DeviceIconViewModel deviceIconViewModel = (DeviceIconViewModel) obj;
                return Integer.valueOf(Objects.hash(deviceIconViewModel.getIcon(), deviceIconViewModel.getIconColor()));
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 3:
                return ((DeviceIconViewModel) obj).getBackgroundColor();
            default:
                return ((AnimatedContentTransitionScopeImpl) obj).getTargetState() instanceof DeviceIconViewModel.IsPlaying ? AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(new SnapSpec(700), 2), EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(400, 300, null, 4), new MediaOutputComponent$$ExternalSyntheticLambda7(2)).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 300, null, 4), 2))) : AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(400, 900, null, 4), new MediaOutputComponent$$ExternalSyntheticLambda7(2)).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(400, 900, null, 4), 2)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(400, 500, null, 4), 2));
        }
    }
}
