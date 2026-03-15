package es.ulpgc.eite.da.hello_bye.bye;

import java.lang.ref.WeakReference;

public interface ByeContract {

    interface View {
        void injectPresenter(Presenter presenter);

        void displayByeData(ByeViewModel viewModel);

        void navigateToHelloScreen();
    }

    interface Presenter {
        void injectView(WeakReference<View> view);

        void injectModel(Model model);

        void onResumeCalled();

        void sayByeButtonClicked();

        void goHelloButtonClicked();

        void onPauseCalled();

        void onRecreateCalled();

        void onCreateCalled();

        void onDestroyCalled();
    }

    interface Model {
        String getByeMessage();
    }
}