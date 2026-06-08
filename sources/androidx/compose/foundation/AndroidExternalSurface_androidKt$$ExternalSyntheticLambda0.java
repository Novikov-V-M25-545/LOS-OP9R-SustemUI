package androidx.compose.foundation;

import android.content.Context;
import android.view.SurfaceView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidExternalSurface_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ AndroidExternalSurfaceState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        AndroidExternalSurfaceState androidExternalSurfaceState = this.f$1;
        SurfaceView surfaceView = new SurfaceView((Context) obj);
        function1.invoke(androidExternalSurfaceState);
        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
        return surfaceView;
    }
}
