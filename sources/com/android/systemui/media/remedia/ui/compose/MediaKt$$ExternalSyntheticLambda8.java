package com.android.systemui.media.remedia.ui.compose;

import com.android.systemui.media.remedia.ui.viewmodel.MediaCardGutsViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSettingsButtonViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((MediaCardGutsViewModel) obj).settingsButton.onClick.invoke();
                return Unit.INSTANCE;
            case 1:
                return Integer.valueOf(((List) ((MediaViewModel) obj).cards$delegate.getValue()).size());
            default:
                ((MediaSettingsButtonViewModel) obj).onClick.invoke();
                return Unit.INSTANCE;
        }
    }
}
