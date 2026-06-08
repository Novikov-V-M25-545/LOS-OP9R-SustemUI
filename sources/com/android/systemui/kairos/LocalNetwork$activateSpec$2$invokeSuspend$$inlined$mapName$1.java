package com.android.systemui.kairos;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData $this_mapName;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return TextUndoManager$$ExternalSyntheticOutline0.m((String) ((FullNameTag) this.$this_mapName).name.getValue(), "-specEndSignal");
            default:
                return TextUndoManager$$ExternalSyntheticOutline0.m((String) ((FullNameTag) this.$this_mapName).name.getValue(), "-applySpec");
        }
    }
}
