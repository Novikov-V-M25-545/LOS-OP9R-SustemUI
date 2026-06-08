package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Size;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShaderBrush extends Brush {
    public long createdSize = 9205357640488583168L;
    public TransformShader internalTransformShader;

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo430applyToPq9zytI(float f, long j, AndroidPaint androidPaint) {
        TransformShader transformShader = this.internalTransformShader;
        if (transformShader == null || !Size.m399equalsimpl0(this.createdSize, j)) {
            if (Size.m403isEmptyimpl(j)) {
                this.internalTransformShader = null;
                this.createdSize = 9205357640488583168L;
                transformShader = null;
            } else {
                transformShader = this.internalTransformShader;
                if (transformShader == null) {
                    transformShader = new TransformShader();
                    this.internalTransformShader = transformShader;
                }
                transformShader.shader = mo432createShaderuvyYCjk(j);
                this.internalTransformShader = transformShader;
                this.createdSize = j;
            }
        }
        long jColor = ColorKt.Color(androidPaint.internalPaint.getColor());
        long j2 = Color.Black;
        if (!ULong.m2651equalsimpl0(jColor, j2)) {
            androidPaint.m420setColor8_81llA(j2);
        }
        if (!Intrinsics.areEqual(androidPaint.internalShader, transformShader != null ? transformShader.shader : null)) {
            androidPaint.setShader(transformShader != null ? transformShader.shader : null);
        }
        if (androidPaint.internalPaint.getAlpha() / 255.0f == f) {
            return;
        }
        androidPaint.setAlpha(f);
    }

    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public abstract Shader mo432createShaderuvyYCjk(long j);
}
