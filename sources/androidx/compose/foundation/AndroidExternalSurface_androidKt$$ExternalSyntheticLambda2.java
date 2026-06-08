package androidx.compose.foundation;

import android.view.SurfaceView;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidExternalSurface_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$1;
        SurfaceView surfaceView = (SurfaceView) obj;
        if (IntSize.m762equalsimpl0(0L, 0L)) {
            surfaceView.getHolder().setSizeFromLayout();
        } else {
            surfaceView.getHolder().setFixedSize((int) 0, (int) 0);
        }
        surfaceView.getHolder().setFormat(z ? -1 : -3);
        surfaceView.setZOrderOnTop(false);
        surfaceView.setSecure(false);
        return Unit.INSTANCE;
    }
}
