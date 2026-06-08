package androidx.compose.ui.text.platform.style;

import androidx.compose.ui.geometry.Size;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShaderBrushSpan$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShaderBrushSpan f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShaderBrushSpan shaderBrushSpan = this.f$0;
        if (((Size) shaderBrushSpan.size$delegate.getValue()).packedValue == 9205357640488583168L || Size.m403isEmptyimpl(((Size) shaderBrushSpan.size$delegate.getValue()).packedValue)) {
            return null;
        }
        return shaderBrushSpan.shaderBrush.mo432createShaderuvyYCjk(((Size) shaderBrushSpan.size$delegate.getValue()).packedValue);
    }
}
