package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModelFactoryProvider;
import com.android.systemui.qs.panels.ui.compose.BounceableInfo;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ TileViewModel f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ DetailsViewModel f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ CoroutineScope f$4;
    public /* synthetic */ BounceableInfo f$5;
    public /* synthetic */ TileHapticsViewModelFactoryProvider f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ Modifier f$8;
    public /* synthetic */ Function0 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        TileViewModel tileViewModel = this.f$1;
        boolean z = this.f$2;
        Function0 function0 = this.f$3;
        CoroutineScope coroutineScope = this.f$4;
        BounceableInfo bounceableInfo = this.f$5;
        TileHapticsViewModelFactoryProvider tileHapticsViewModelFactoryProvider = this.f$6;
        MutableInteractionSource mutableInteractionSource = this.f$7;
        Modifier modifier = this.f$8;
        Function0 function02 = this.f$9;
        Function1 function1 = this.f$10;
        DetailsViewModel detailsViewModel = this.f$11;
        boolean z2 = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        ((Integer) obj2).getClass();
        TileKt.Tile(contentScope, tileViewModel, z, function0, coroutineScope, bounceableInfo, tileHapticsViewModelFactoryProvider, mutableInteractionSource, modifier, function02, function1, detailsViewModel, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
