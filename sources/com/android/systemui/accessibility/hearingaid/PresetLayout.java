package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PresetLayout extends LinearLayout implements ExpandableControlUi {
    public final PresetLayout$onChangeListener$1 onChangeListener;
    public final HashBiMap sideToControlMap;

    public PresetLayout(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public final Map getControls() {
        return this.sideToControlMap;
    }

    public PresetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public PresetLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ PresetLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public PresetLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.sideToControlMap = HashBiMap.create();
        PresetLayout$onChangeListener$1 presetLayout$onChangeListener$1 = new PresetLayout$onChangeListener$1();
        presetLayout$onChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onChangeListener = presetLayout$onChangeListener$1;
    }
}
