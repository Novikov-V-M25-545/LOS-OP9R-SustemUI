package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextContextMenuHelperApi28$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextContextMenuHelperApi28 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Icon) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Icon) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            default:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Drawable) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}
