package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import com.android.systemui.common.ui.compose.IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Painter f$0;
    public /* synthetic */ IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0 f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Painter painter = this.f$0;
        IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0 iconKt$sam$androidx_compose_ui_graphics_ColorProducer$0 = this.f$1;
        String str = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        IconKt.Icon(painter, iconKt$sam$androidx_compose_ui_graphics_ColorProducer$0, str, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
