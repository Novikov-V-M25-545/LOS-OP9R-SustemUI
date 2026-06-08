package com.android.systemui.scene.data.repository;

import com.android.systemui.scene.data.model.DualShadeEducationImpressionModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DualShadeEducationRepository$activateFor$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ DualShadeEducationRepository f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        DualShadeEducationRepository dualShadeEducationRepository = this.f$1;
        Map map = (Map) obj;
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            String str = (String) map.get("ever_shown_notifications_shade");
            dualShadeEducationRepository.getClass();
            dualShadeEducationRepository.impressions$delegate.setValue(new DualShadeEducationImpressionModel(Intrinsics.areEqual(str, "true"), Intrinsics.areEqual((String) map.get("ever_shown_quick_settings_shade"), "true"), Intrinsics.areEqual((String) map.get("ever_shown_notifications_tooltip"), "true"), Intrinsics.areEqual((String) map.get("ever_shown_quick_settings_tooltip"), "true")));
        }
        return Unit.INSTANCE;
    }
}
