package com.android.systemui.statusbar.featurepods.media.domain.interactor;

import android.graphics.drawable.Icon;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl;
import com.android.systemui.statusbar.featurepods.media.shared.model.MediaControlChipModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaControlChipInteractor {
    public final StateFlowImpl _mediaControlChipModel;
    public final StateFlowImpl isEnabled;
    public final ReadonlyStateFlow mediaControlChipModel;
    public final SafeFlow mediaControlChipModelForScene;
    public final StateFlowImpl mediaControlChipModelLegacy;
    public final MediaRepositoryImpl mediaRepository;

    public MediaControlChipInteractor(CoroutineScope coroutineScope, MediaRepositoryImpl mediaRepositoryImpl) {
        this.mediaRepository = mediaRepositoryImpl;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isEnabled = stateFlowImplMutableStateFlow;
        MediaControlChipInteractor$$ExternalSyntheticLambda0 mediaControlChipInteractor$$ExternalSyntheticLambda0 = new MediaControlChipInteractor$$ExternalSyntheticLambda0();
        mediaControlChipInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaControlChipModelForScene = SnapshotStateKt.snapshotFlow(mediaControlChipInteractor$$ExternalSyntheticLambda0);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.mediaControlChipModelLegacy = stateFlowImplMutableStateFlow2;
        this._mediaControlChipModel = stateFlowImplMutableStateFlow2;
        this.mediaControlChipModel = FlowKt.stateIn(FlowKt.flowCombine(stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow, new MediaControlChipInteractor$mediaControlChipModel$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void updateMediaControlChipModelLegacy(MediaData mediaData) {
        Object obj = null;
        if (mediaData != null) {
            Icon icon = mediaData.appIcon;
            String str = mediaData.app;
            CharSequence charSequence = mediaData.song;
            MediaButton mediaButton = mediaData.semanticActions;
            MediaAction actionById = mediaButton != null ? mediaButton.getActionById(R.id.actionPlayPause) : null;
            MediaControlChipModel.Legacy legacy = new MediaControlChipModel.Legacy();
            legacy.appIcon = icon;
            legacy.appName = str;
            legacy.songName = charSequence;
            legacy.playOrPause = actionById;
            VarHandle.storeStoreFence();
            obj = legacy;
        }
        this.mediaControlChipModelLegacy.setValue(obj);
    }
}
