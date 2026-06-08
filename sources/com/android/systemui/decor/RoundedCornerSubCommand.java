package com.android.systemui.decor;

import android.graphics.Path;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParam;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.commandline.Type;
import com.android.systemui.statusbar.commandline.ValueParser;
import com.android.systemui.statusbar.commandline.ValueParserKt$parseInt$1;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedCornerSubCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final SingleArgParam height$delegate;
    public final SingleArgParam pathData$delegate;
    public final SingleArgParamOptional viewportHeight$delegate;
    public final SingleArgParamOptional viewportWidth$delegate;
    public final SingleArgParam width$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RoundedCornerSubCommand.class, "height", "getHeight()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(RoundedCornerSubCommand.class, "width", "getWidth()I", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "pathData", "getPathData()Landroid/graphics/Path;", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "viewportHeight", "getViewportHeight()Ljava/lang/Float;", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "viewportWidth", "getViewportWidth()Ljava/lang/Float;", 0)};
    }

    public RoundedCornerSubCommand(String str) {
        super(str, null);
        ValueParser valueParser = Type.Int;
        this.height$delegate = required(param("height", null, "The height of a corner, in pixels.", valueParser));
        this.width$delegate = required(param("width", null, "The width of the corner, in pixels. Likely should be equal to the height.", valueParser));
        ValueParserKt$parseInt$1 valueParserKt$parseInt$1 = Type.String;
        RoundedCornerSubCommand$special$$inlined$map$1 roundedCornerSubCommand$special$$inlined$map$1 = new RoundedCornerSubCommand$special$$inlined$map$1();
        roundedCornerSubCommand$special$$inlined$map$1.$this_map = valueParserKt$parseInt$1;
        VarHandle.storeStoreFence();
        this.pathData$delegate = required(param("path-data", "d", "PathParser-compatible path string to be rendered as the corner drawable. This path should be a closed arc oriented as the top-left corner of the device", roundedCornerSubCommand$special$$inlined$map$1));
        ValueParser valueParser2 = Type.Float;
        this.viewportHeight$delegate = param("viewport-height", null, "The height of the viewport for the given path string. If null, the corner height will be used.", valueParser2);
        this.viewportWidth$delegate = param("viewport-width", null, "The width of the viewport for the given path string. If null, the corner width will be used.", valueParser2);
    }

    public final DebugRoundedCornerModel toRoundedCornerDebugModel() {
        float fIntValue;
        KProperty[] kPropertyArr = $$delegatedProperties;
        Path path = (Path) this.pathData$delegate.getValue(this, kPropertyArr[2]);
        KProperty kProperty = kPropertyArr[1];
        int iIntValue = ((Number) this.width$delegate.getValue(this, kProperty)).intValue();
        KProperty kProperty2 = kPropertyArr[0];
        int iIntValue2 = ((Number) this.height$delegate.getValue(this, kProperty2)).intValue();
        Float f = (Float) this.viewportWidth$delegate.getValue(this, kPropertyArr[4]);
        float fIntValue2 = 1.0f;
        if (f != null) {
            fIntValue = ((Number) r5.getValue(this, kPropertyArr[1])).intValue() / f.floatValue();
        } else {
            fIntValue = 1.0f;
        }
        Float f2 = (Float) this.viewportHeight$delegate.getValue(this, kPropertyArr[3]);
        if (f2 != null) {
            fIntValue2 = ((Number) r8.getValue(this, kPropertyArr[0])).intValue() / f2.floatValue();
        }
        DebugRoundedCornerModel debugRoundedCornerModel = new DebugRoundedCornerModel();
        debugRoundedCornerModel.path = path;
        debugRoundedCornerModel.width = iIntValue;
        debugRoundedCornerModel.height = iIntValue2;
        debugRoundedCornerModel.scaleX = fIntValue;
        debugRoundedCornerModel.scaleY = fIntValue2;
        VarHandle.storeStoreFence();
        return debugRoundedCornerModel;
    }

    public final String toString() {
        KProperty[] kPropertyArr = $$delegatedProperties;
        int iIntValue = ((Number) this.height$delegate.getValue(this, kPropertyArr[0])).intValue();
        int iIntValue2 = ((Number) this.width$delegate.getValue(this, kPropertyArr[1])).intValue();
        Path path = (Path) this.pathData$delegate.getValue(this, kPropertyArr[2]);
        Float f = (Float) this.viewportHeight$delegate.getValue(this, kPropertyArr[3]);
        Float f2 = (Float) this.viewportWidth$delegate.getValue(this, kPropertyArr[4]);
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(iIntValue, iIntValue2, "RoundedCornerSubCommand(height=", ", width=", ", pathData='");
        sbM.append(path);
        sbM.append("', viewportHeight=");
        sbM.append(f);
        sbM.append(", viewportWidth=");
        sbM.append(f2);
        sbM.append(")");
        return sbM.toString();
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
    }
}
