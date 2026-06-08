package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda56 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj2;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                float fAbs = Math.abs(((Number) function0.invoke()).floatValue());
                if (fAbs < 0.0f) {
                    fAbs = 0.0f;
                }
                if (fAbs > 1.0f) {
                    fAbs = 1.0f;
                }
                reusableGraphicsLayerScope.setAlpha(fAbs);
                reusableGraphicsLayerScope.setRotationZ(((Number) function0.invoke()).floatValue() * 90);
                return Unit.INSTANCE;
            case 1:
                return ((MediaViewModel$cards$2$1$1) ((List) ((MediaViewModel) obj2).cards$delegate.getValue()).get(((Integer) obj).intValue())).key;
            default:
                ((MediaCardGutsViewModel) obj2).onLongClick.invoke();
                return Unit.INSTANCE;
        }
    }
}
