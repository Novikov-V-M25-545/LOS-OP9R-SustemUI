package com.android.systemui.communal.shared.model;

import com.android.compose.animation.scene.TransitionKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalTransitionKeys {
    public static final TransitionKey SimpleFade = new TransitionKey("SimpleFade");
    public static final TransitionKey ToEditMode = new TransitionKey("ToEditMode");
    public static final TransitionKey FromEditMode = new TransitionKey("FromEditMode");
    public static final TransitionKey Swipe = new TransitionKey("Swipe");
    public static final TransitionKey FromOccluded = new TransitionKey("FromOccluded");
    public static final TransitionKey SwipeInLandscape = new TransitionKey("SwipeInLandscape");
    public static final TransitionKey SwipeUp = new TransitionKey("SwipeUp");
    public static final TransitionKey FromAod = new TransitionKey("FromAod");
}
