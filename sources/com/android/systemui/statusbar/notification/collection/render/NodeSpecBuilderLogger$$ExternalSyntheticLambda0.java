package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.notification.NotifPipelineFlags;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NodeSpecBuilderLogger$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotifPipelineFlags f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((FeatureFlagsClassicDebug) this.f$0.featureFlags).isEnabledInternal(Flags.NOTIFICATION_PIPELINE_DEVELOPER_LOGGING));
    }
}
