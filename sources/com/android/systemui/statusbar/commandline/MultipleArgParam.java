package com.android.systemui.statusbar.commandline;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultipleArgParam implements Param {
    public final String description;
    public final List inner = new ArrayList();
    public final String longName;
    public final String shortName;
    public final ValueParser valueParser;

    public MultipleArgParam(String str, String str2, String str3, ValueParser valueParser) {
        this.longName = str;
        this.shortName = str2;
        this.description = str3;
        this.valueParser = valueParser;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getShortName() {
        return this.shortName;
    }

    @Override // com.android.systemui.statusbar.commandline.Param
    public final void parseArgsFromIter(Iterator it) throws Throwable {
        if (!it.hasNext()) {
            throw new ArgParseError(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("no argument provided for ", this.shortName));
        }
        Object objMo2284parseValueIoAF18A = this.valueParser.mo2284parseValueIoAF18A((String) it.next());
        Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(objMo2284parseValueIoAF18A);
        if (thM2649exceptionOrNullimpl != null) {
            throw thM2649exceptionOrNullimpl;
        }
        this.inner.add(objMo2284parseValueIoAF18A);
    }
}
