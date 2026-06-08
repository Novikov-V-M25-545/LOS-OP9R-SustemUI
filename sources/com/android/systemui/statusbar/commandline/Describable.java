package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface Describable {
    default void describe(IndentingPrintWriter indentingPrintWriter) {
        if (getShortName() != null) {
            indentingPrintWriter.print(getShortName() + ", ");
        }
        indentingPrintWriter.print(getLongName());
        indentingPrintWriter.println();
        if (getDescription() != null) {
            Describable$$ExternalSyntheticLambda0 describable$$ExternalSyntheticLambda0 = new Describable$$ExternalSyntheticLambda0();
            describable$$ExternalSyntheticLambda0.f$0 = indentingPrintWriter;
            describable$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            indentingPrintWriter.increaseIndent();
            describable$$ExternalSyntheticLambda0.invoke();
            indentingPrintWriter.decreaseIndent();
        }
    }

    String getDescription();

    String getLongName();

    String getShortName();

    default boolean matches(String str) {
        return Intrinsics.areEqual(getShortName(), str) || Intrinsics.areEqual(getLongName(), str);
    }
}
