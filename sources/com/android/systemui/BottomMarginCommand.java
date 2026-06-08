package com.android.systemui;

import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BottomMarginCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final Set ROTATION_DEGREES_OPTIONS;
    public static final Map ROTATION_DEGREES_TO_VALUE_MAPPING;
    public SingleArgParamOptional marginBottomDp$delegate;
    public SingleArgParamOptional rotationDegrees$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BottomMarginCommand.class, "rotationDegrees", "getRotationDegrees()Ljava/lang/Integer;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, new PropertyReference1Impl(BottomMarginCommand.class, "marginBottomDp", "getMarginBottomDp()Ljava/lang/Float;", 0)};
        Companion = new Companion();
        Map mapMapOf = MapsKt.mapOf(new Pair(0, 0), new Pair(90, 1), new Pair(180, 2), new Pair(270, 3));
        ROTATION_DEGREES_TO_VALUE_MAPPING = mapMapOf;
        ROTATION_DEGREES_OPTIONS = mapMapOf.keySet();
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public final void execute(PrintWriter printWriter) {
    }
}
