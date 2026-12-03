package com.example.projectsar2.controller.ar;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class ArLauncher {

    private ArLauncher() {
    }

    public static void openAR(Context context, String modelUrl) {
        if (modelUrl == null || modelUrl.trim().isEmpty()) {
            Toast.makeText(context, "3D модель жоқ", Toast.LENGTH_SHORT).show();
            return;
        }


        String arUrl = "https://arvr.google.com/scene-viewer/1.0"
                + "?file=" + Uri.encode(modelUrl)
                + "&mode=ar_only";

        Intent arIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(arUrl));

        if (arIntent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(arIntent);
        } else {
            String view3d = "https://arvr.google.com/scene-viewer/1.0"
                    + "?file=" + Uri.encode(modelUrl)
                    + "&mode=3d_only";

            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(view3d)));
        }
    }
}
