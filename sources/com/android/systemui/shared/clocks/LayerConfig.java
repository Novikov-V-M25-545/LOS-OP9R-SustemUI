package com.android.systemui.shared.clocks;

import com.android.systemui.customization.clocks.DigitalTimeFormatter;
import com.android.systemui.customization.clocks.DigitalTimespec;
import com.android.systemui.customization.clocks.FontTextStyle;
import com.android.systemui.customization.clocks.view.DigitalAlignment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LayerConfig {
    public final DigitalAlignment alignment;
    public final FontTextStyle aodStyle;
    public final FontTextStyle style;
    public final DigitalTimeFormatter timeFormatter;
    public final DigitalTimespec timespec;

    public LayerConfig(FontTextStyle fontTextStyle, FontTextStyle fontTextStyle2, DigitalAlignment digitalAlignment, DigitalTimespec digitalTimespec, DigitalTimeFormatter digitalTimeFormatter) {
        this.style = fontTextStyle;
        this.aodStyle = fontTextStyle2;
        this.alignment = digitalAlignment;
        this.timespec = digitalTimespec;
        this.timeFormatter = digitalTimeFormatter;
    }

    public static LayerConfig copy$default(LayerConfig layerConfig, DigitalTimespec digitalTimespec, DigitalTimeFormatter digitalTimeFormatter, int i) {
        FontTextStyle fontTextStyle = layerConfig.style;
        FontTextStyle fontTextStyle2 = layerConfig.aodStyle;
        DigitalAlignment digitalAlignment = layerConfig.alignment;
        if ((i & 8) != 0) {
            digitalTimespec = layerConfig.timespec;
        }
        layerConfig.getClass();
        return new LayerConfig(fontTextStyle, fontTextStyle2, digitalAlignment, digitalTimespec, digitalTimeFormatter);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayerConfig)) {
            return false;
        }
        LayerConfig layerConfig = (LayerConfig) obj;
        return Intrinsics.areEqual(this.style, layerConfig.style) && Intrinsics.areEqual(this.aodStyle, layerConfig.aodStyle) && Intrinsics.areEqual(this.alignment, layerConfig.alignment) && this.timespec == layerConfig.timespec && Intrinsics.areEqual(this.timeFormatter, layerConfig.timeFormatter);
    }

    public final int hashCode() {
        int iHashCode = (this.timespec.hashCode() + ((this.alignment.hashCode() + ((this.aodStyle.hashCode() + (this.style.hashCode() * 31)) * 31)) * 31)) * 31;
        DigitalTimeFormatter digitalTimeFormatter = this.timeFormatter;
        return iHashCode + (digitalTimeFormatter == null ? 0 : digitalTimeFormatter.hashCode());
    }

    public final String toString() {
        return "LayerConfig(style=" + this.style + ", aodStyle=" + this.aodStyle + ", alignment=" + this.alignment + ", timespec=" + this.timespec + ", timeFormatter=" + this.timeFormatter + ")";
    }
}
