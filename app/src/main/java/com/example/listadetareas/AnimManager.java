package com.example.listadetareas;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.content.Context;

public class AnimManager {

    public static void fadeIn(View view, Context context) {
        Animation anim = AnimationUtils.loadAnimation(context, R.anim.fade_in);
        view.setVisibility(View.VISIBLE);
        view.startAnimation(anim);
    }

    public static void fadeOut(View view, Context context) {
        Animation anim = AnimationUtils.loadAnimation(context, R.anim.fade_out);
        view.startAnimation(anim);

        anim.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(View.GONE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });
    }
}
