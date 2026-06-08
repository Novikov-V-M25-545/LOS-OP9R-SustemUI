package com.android.systemui.qs.panels.domain.startable;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.commandline.Command;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SetLargeTilesCommand implements Command {
    public IconTilesInteractor iconTilesInteractor;

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        Set set;
        if (list.isEmpty()) {
            set = EmptySet.INSTANCE;
        } else {
            List listSplit$default = StringsKt.split$default((CharSequence) list.get(0), new String[]{","}, 6);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(TileSpec.Companion.create((String) it.next()));
            }
            set = CollectionsKt.toSet(arrayList);
        }
        printWriter.println("Setting large specs: " + set);
        this.iconTilesInteractor.preferencesInteractor.setLargeTilesSpecs(set);
    }
}
