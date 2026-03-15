package es.ulpgc.eite.da.hello_bye.bye;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import es.ulpgc.eite.da.hello_bye.R;

public class ByeActivity
        extends AppCompatActivity implements ByeContract.View {

    public static String TAG = "HelloBye.ByeActivity";

    private ByeContract.Presenter presenter;
    private Button sayByeButton, goHelloButton;
    private TextView byeMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bye);
        setTitle(R.string.bye_screen_title);

        initScreen();

        // do the setup
        ByeScreen.configure(this);

        // do some work
        if (savedInstanceState == null) {
            presenter.onCreateCalled();
        } else {
            presenter.onRecreateCalled();
        }
    }

    private void initScreen() {
        sayByeButton = findViewById(R.id.sayByeButton);
        goHelloButton = findViewById(R.id.goHelloButton);
        byeMessage = findViewById(R.id.byeMessage);

        sayByeButton.setText(R.string.say_bye_button_label);
        goHelloButton.setText(R.string.go_hello_button_label);

        sayByeButton.setOnClickListener(v -> presenter.sayByeButtonClicked());
        goHelloButton.setOnClickListener(v -> presenter.goHelloButtonClicked());
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.onResumeCalled();
    }

    @Override
    protected void onPause() {
        super.onPause();
        presenter.onPauseCalled();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.onDestroyCalled();
    }

    @Override
    public void navigateToHelloScreen() {
        finish();
    }

    @Override
    public void displayByeData(ByeViewModel viewModel) {
        Log.e(TAG, "displayByeData");
        byeMessage.setText(viewModel.byeMessage);
    }

    @Override
    public void injectPresenter(ByeContract.Presenter presenter) {
        this.presenter = presenter;
    }
}
