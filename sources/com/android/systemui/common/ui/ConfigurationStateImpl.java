package com.android.systemui.common.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationStateImpl implements ConfigurationState {
    public ConfigurationController configurationController;
    public Context context;
    public LayoutInflater layoutInflater;

    public final ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 getDimensionPixelSize(int i) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(this.configurationController), new ConfigurationStateImpl$getDimensionPixelSize$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 configurationStateImpl$getDimensionPixelSize$$inlined$map$1 = new ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1();
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.this$0 = this;
        configurationStateImpl$getDimensionPixelSize$$inlined$map$1.$id$inlined = i;
        VarHandle.storeStoreFence();
        return configurationStateImpl$getDimensionPixelSize$$inlined$map$1;
    }

    public final ConfigurationStateImpl$inflateLayout$$inlined$map$1 inflateLayout(int i, ViewGroup viewGroup) {
        ConfigurationController configurationController = this.configurationController;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowKt.merge(ConfigurationControllerExtKt.getOnThemeChanged(configurationController), ConfigurationControllerExtKt.getOnDensityOrFontScaleChanged(configurationController)), new ConfigurationStateImpl$inflateLayout$$inlined$emitOnStart$1(2, null));
        ConfigurationStateImpl$inflateLayout$$inlined$map$1 configurationStateImpl$inflateLayout$$inlined$map$1 = new ConfigurationStateImpl$inflateLayout$$inlined$map$1();
        configurationStateImpl$inflateLayout$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        configurationStateImpl$inflateLayout$$inlined$map$1.this$0 = this;
        configurationStateImpl$inflateLayout$$inlined$map$1.$id$inlined = i;
        configurationStateImpl$inflateLayout$$inlined$map$1.$root$inlined = viewGroup;
        VarHandle.storeStoreFence();
        return configurationStateImpl$inflateLayout$$inlined$map$1;
    }
}
