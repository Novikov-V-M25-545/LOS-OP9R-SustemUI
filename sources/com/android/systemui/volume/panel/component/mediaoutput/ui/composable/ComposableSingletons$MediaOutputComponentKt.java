package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.ColorKt;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$MediaOutputComponentKt {
    public static final ComposableLambda lambda$1530310922;
    public static final ComposableLambda lambda$465697057;

    static {
        final int i = 0;
        lambda$465697057 = ComposableLambdaKt.composableLambdaInstance(465697057, false, new Function4() { // from class: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                DeviceIconViewModel deviceIconViewModel = (DeviceIconViewModel) obj2;
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj3;
                        ((Integer) obj4).getClass();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$465697057.<anonymous> (MediaOutputComponent.kt:179)");
                        }
                        SpacerKt.Spacer(SysuiTestTagKt.sysuiResTag(BackgroundKt.m32backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ColorKt.toColor(deviceIconViewModel.getBackgroundColor(), composer), RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(12))), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? "PlayingIconBackground" : "IdleIconBackground"), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj3;
                        ((Integer) obj4).getClass();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$1530310922.<anonymous> (MediaOutputComponent.kt:213)");
                        }
                        IconKt.m947IconFNF3uiM(deviceIconViewModel.getIcon(), SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxSize$default(PaddingKt.m124padding3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(12)), 0.0f, 1, null), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? "PlayingIcon" : "IdleIcon"), ColorKt.toColor(deviceIconViewModel.getIconColor(), composer2), composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        lambda$1530310922 = ComposableLambdaKt.composableLambdaInstance(1530310922, false, new Function4() { // from class: com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                DeviceIconViewModel deviceIconViewModel = (DeviceIconViewModel) obj2;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj3;
                        ((Integer) obj4).getClass();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$465697057.<anonymous> (MediaOutputComponent.kt:179)");
                        }
                        SpacerKt.Spacer(SysuiTestTagKt.sysuiResTag(BackgroundKt.m32backgroundbw27NRU(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), ColorKt.toColor(deviceIconViewModel.getBackgroundColor(), composer), RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(12))), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? "PlayingIconBackground" : "IdleIconBackground"), composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj3;
                        ((Integer) obj4).getClass();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.mediaoutput.ui.composable.ComposableSingletons$MediaOutputComponentKt.lambda$1530310922.<anonymous> (MediaOutputComponent.kt:213)");
                        }
                        IconKt.m947IconFNF3uiM(deviceIconViewModel.getIcon(), SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxSize$default(PaddingKt.m124padding3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(12)), 0.0f, 1, null), deviceIconViewModel instanceof DeviceIconViewModel.IsPlaying ? "PlayingIcon" : "IdleIcon"), ColorKt.toColor(deviceIconViewModel.getIconColor(), composer2), composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
