package com.android.systemui.shade.data.repository;

import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeConfigRepository {
    public final ShadeConfigRepository$booleanConfigFlow$$inlined$map$1 isFullWidthShade;
    public final Resources resources;

    public ShadeConfigRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(((ConfigurationRepositoryImpl) configurationRepository).onConfigurationChange, new ShadeConfigRepository$booleanConfigFlow$$inlined$emitOnStart$1(2, null));
        ShadeConfigRepository$booleanConfigFlow$$inlined$map$1 shadeConfigRepository$booleanConfigFlow$$inlined$map$1 = new ShadeConfigRepository$booleanConfigFlow$$inlined$map$1();
        shadeConfigRepository$booleanConfigFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        shadeConfigRepository$booleanConfigFlow$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isFullWidthShade = shadeConfigRepository$booleanConfigFlow$$inlined$map$1;
    }
}
