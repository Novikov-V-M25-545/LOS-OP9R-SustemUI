package com.android.systemui.decor;

import android.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.ArgParseError;
import com.android.systemui.statusbar.commandline.ValueParser;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenDecorCommand$special$$inlined$map$1 implements ValueParser {
    public /* synthetic */ ValueParser $this_map;

    @Override // com.android.systemui.statusbar.commandline.ValueParser
    /* JADX INFO: renamed from: parseValue-IoAF18A */
    public final Object mo2284parseValueIoAF18A(String str) {
        Integer numValueOf;
        Object objMo2284parseValueIoAF18A = this.$this_map.mo2284parseValueIoAF18A(str);
        if (objMo2284parseValueIoAF18A instanceof Result.Failure) {
            Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(objMo2284parseValueIoAF18A);
            thM2649exceptionOrNullimpl.getClass();
            return ResultKt.createFailure(thM2649exceptionOrNullimpl);
        }
        ResultKt.throwOnFailure(objMo2284parseValueIoAF18A);
        try {
            numValueOf = Integer.valueOf(Color.parseColor((String) objMo2284parseValueIoAF18A));
        } catch (Exception unused) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf : ResultKt.createFailure(new ArgParseError(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Failed to transform value ", str)));
    }
}
