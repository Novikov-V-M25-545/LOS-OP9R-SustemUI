package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ AndroidPath f$0;
    public /* synthetic */ LinearGradient f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AndroidPath androidPath = this.f$0;
        LinearGradient linearGradient = this.f$1;
        DrawScope drawScope = (DrawScope) obj;
        androidPath.moveTo(0.0f, Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) * 0.6375f);
        androidPath.lineTo(0.0f, Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) * 0.3625f);
        androidPath.lineTo(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)), 0.0f);
        androidPath.lineTo(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)));
        androidPath.lineTo(0.0f, Float.intBitsToFloat((int) (4294967295L & drawScope.mo504getSizeNHjbRc())) * 0.6375f);
        DrawScope.m495drawPathGBMwjPU$default(drawScope, androidPath, linearGradient, 0.0f, null, 60);
        androidPath.internalPath.rewind();
        return Unit.INSTANCE;
    }
}
