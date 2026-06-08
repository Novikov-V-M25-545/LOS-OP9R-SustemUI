package com.android.systemui.media.controls.ui.controller;

import android.graphics.drawable.Animatable2;
import android.widget.ImageButton;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.ui.animation.AnimationBindHandler;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda20 implements Function0 {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ MediaAction f$2;
    public /* synthetic */ AnimationBindHandler f$3;
    public /* synthetic */ MediaButton f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaControlPanel mediaControlPanel = this.f$0;
        ImageButton imageButton = this.f$1;
        MediaAction mediaAction = this.f$2;
        AnimationBindHandler animationBindHandler = this.f$3;
        MediaButton mediaButton = this.f$4;
        if (mediaAction != null) {
            Integer num = mediaAction.rebindId;
            Integer num2 = animationBindHandler.rebindId;
            if (num2 == null || num == null || !num2.equals(num)) {
                animationBindHandler.rebindId = num;
                Iterator it = animationBindHandler.registrations.iterator();
                while (it.hasNext()) {
                    ((Animatable2) it.next()).unregisterAnimationCallback(animationBindHandler);
                }
                animationBindHandler.registrations.clear();
                Object obj = mediaAction.icon;
                if (obj instanceof Animatable2) {
                    Animatable2 animatable2 = (Animatable2) obj;
                    animatable2.registerAnimationCallback(animationBindHandler);
                    animationBindHandler.registrations.add(animatable2);
                }
                Object obj2 = mediaAction.background;
                if (obj2 instanceof Animatable2) {
                    Animatable2 animatable22 = (Animatable2) obj2;
                    animatable22.registerAnimationCallback(animationBindHandler);
                    animationBindHandler.registrations.add(animatable22);
                }
                mediaControlPanel.bindButtonCommon(imageButton, mediaAction);
            }
        } else {
            Iterator it2 = animationBindHandler.registrations.iterator();
            while (it2.hasNext()) {
                ((Animatable2) it2.next()).unregisterAnimationCallback(animationBindHandler);
            }
            animationBindHandler.registrations.clear();
            imageButton.setImageDrawable(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setBackground(null);
        }
        mediaControlPanel.setSemanticButtonVisibleAndAlpha(imageButton.getId(), mediaAction, mediaButton);
        return Unit.INSTANCE;
    }
}
