package androidx.compose.material3;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarKt$SearchBar$6 implements Function2 {
    public /* synthetic */ SearchBarColors $colors;
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ Function2 $leadingIcon;
    public /* synthetic */ Function1 $onActiveChange;
    public /* synthetic */ Function1 $onQueryChange;
    public /* synthetic */ Function1 $onSearch;
    public /* synthetic */ Function2 $placeholder;
    public /* synthetic */ String $query;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SearchBar.<anonymous> (SearchBar.kt:1969)");
            }
            SearchBarDefaults.INSTANCE.InputField(this.$query, this.$onQueryChange, this.$onSearch, this.$onActiveChange, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), this.$enabled, this.$placeholder, this.$leadingIcon, this.$colors.inputFieldColors, composer, 196608);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
