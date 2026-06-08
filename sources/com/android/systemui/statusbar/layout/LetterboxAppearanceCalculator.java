package com.android.systemui.statusbar.layout;

import android.content.Context;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.util.List;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAppearanceCalculator implements Dumpable {
    public final int darkAppearanceIconColor;
    public Integer lastAppearance;
    public List lastAppearanceRegions;
    public LetterboxAppearance lastLetterboxAppearance;
    public List lastLetterboxes;
    public final LetterboxBackgroundProvider letterboxBackgroundProvider;
    public final int lightAppearanceIconColor;

    public LetterboxAppearanceCalculator(Context context, DumpManager dumpManager, LetterboxBackgroundProvider letterboxBackgroundProvider) {
        this.letterboxBackgroundProvider = letterboxBackgroundProvider;
        this.darkAppearanceIconColor = context.getColor(R.color.light_mode_icon_color_single_tone);
        this.lightAppearanceIconColor = context.getColor(R.color.dark_mode_icon_color_single_tone);
        dumpManager.getClass();
        dumpManager.registerCriticalDumpable(LetterboxAppearanceCalculator.class.getName(), this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Integer num = this.lastAppearance;
        String strFlagsToString = num != null ? ViewDebug.flagsToString(InsetsFlags.class, "appearance", num.intValue()) : null;
        printWriter.println(StringsKt__IndentKt.trimIndent("\n           lastAppearance: " + strFlagsToString + "\n           lastAppearanceRegion: " + this.lastAppearanceRegions + ",\n           lastLetterboxes: " + this.lastLetterboxes + ",\n           lastLetterboxAppearance: " + this.lastLetterboxAppearance + "\n       "));
    }
}
