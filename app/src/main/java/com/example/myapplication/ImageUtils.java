package com.example.myapplication;

import android.content.Context;

public class ImageUtils {


    public static final int[] IMAGE_RES_IDS = {
            R.drawable.img_0,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3,
            R.drawable.img_4,
            R.drawable.img_5,
            R.drawable.img_6,
            R.drawable.img_7,
            R.drawable.img_8,
            R.drawable.img_9,
            R.drawable.img_10,
            R.drawable.img_11,
            R.drawable.img_12,
            R.drawable.img_13,
            R.drawable.img_14
    };

    public static int getImageResId(int symbolId) {
        return IMAGE_RES_IDS[symbolId];
    }
}
