package com.example.triviagame;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;

public class InstructionsDialog extends AppCompatDialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_instructions);
        dialog.setCancelable(true);

        Button btnClose = dialog.findViewById(R.id.btnCloseInstructions);
        btnClose.setOnClickListener(v -> dialog.dismiss());

        return dialog;
    }
}
