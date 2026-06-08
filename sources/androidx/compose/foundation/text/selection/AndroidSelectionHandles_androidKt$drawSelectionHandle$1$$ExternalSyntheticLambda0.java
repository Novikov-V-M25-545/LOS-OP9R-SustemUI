package androidx.compose.foundation.text.selection;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        Function0 function0 = this.f$1;
        boolean z = this.f$2;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        AndroidImageBitmap androidImageBitmapCreateHandleImage = AndroidSelectionHandles_androidKt.createHandleImage(cacheDrawScope, Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo347getSizeNHjbRc() >> 32)) / 2.0f);
        BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
        blendModeColorFilter.color = j;
        blendModeColorFilter.blendMode = 5;
        VarHandle.storeStoreFence();
        AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1 androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1 = new AndroidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1();
        androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1.f$0 = function0;
        androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1.f$1 = z;
        androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1.f$2 = androidImageBitmapCreateHandleImage;
        androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1.f$3 = blendModeColorFilter;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(androidSelectionHandles_androidKt$drawSelectionHandle$1$$ExternalSyntheticLambda1);
    }
}
